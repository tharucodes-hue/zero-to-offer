package com.tharucodes.studylog.storage;

import com.tharucodes.studylog.exception.InvalidInputException;
import com.tharucodes.studylog.exception.StorageException;
import com.tharucodes.studylog.model.Difficulty;
import com.tharucodes.studylog.model.ProblemEntry;
import com.tharucodes.studylog.model.ProblemStatus;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

/**
 * CSV-backed repository storing one problem per line with RFC-4180 quote escaping.
 */
public class CsvProblemRepository implements ProblemRepository {

    private static final String HEADER =
            "id,title,topic,difficulty,status,last_practiced,next_review_date,notes";

    private final Path filePath;

    public CsvProblemRepository(Path filePath) {
        this.filePath = filePath;
    }

    @Override
    public List<ProblemEntry> findAll() {
        if (!Files.exists(filePath)) {
            return new ArrayList<>();
        }
        try {
            List<String> lines = Files.readAllLines(filePath, StandardCharsets.UTF_8);
            List<ProblemEntry> entries = new ArrayList<>();
            for (int i = 0; i < lines.size(); i++) {
                String line = lines.get(i);
                if (line.isBlank()) {
                    continue;
                }
                if (i == 0 && line.equalsIgnoreCase(HEADER)) {
                    continue;
                }
                entries.add(parseRow(line, i + 1));
            }
            return entries;
        } catch (IOException ex) {
            throw new StorageException("Failed to read study log file: " + filePath, ex);
        }
    }

    @Override
    public void saveAll(List<ProblemEntry> entries) {
        try {
            Path parent = filePath.getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }
            List<String> lines = new ArrayList<>(entries.size() + 1);
            lines.add(HEADER);
            for (ProblemEntry entry : entries) {
                lines.add(formatRow(entry));
            }
            Files.write(filePath, lines, StandardCharsets.UTF_8);
        } catch (IOException ex) {
            throw new StorageException("Failed to write study log file: " + filePath, ex);
        }
    }

    private ProblemEntry parseRow(String line, int lineNumber) {
        List<String> cols = splitCsvLine(line, lineNumber);
        if (cols.size() != 8) {
            throw new StorageException(
                    "Corrupted CSV at line " + lineNumber + ": expected 8 columns, found " + cols.size());
        }
        try {
            int id = Integer.parseInt(cols.get(0).trim());
            String title = cols.get(1);
            String topic = cols.get(2);
            Difficulty difficulty = Difficulty.parse(cols.get(3));
            ProblemStatus status = ProblemStatus.parse(cols.get(4));
            LocalDate lastPracticed = LocalDate.parse(cols.get(5).trim());
            LocalDate nextReview = cols.get(6).isBlank() ? null : LocalDate.parse(cols.get(6).trim());
            String notes = cols.get(7);
            return new ProblemEntry(id, title, topic, difficulty, status, lastPracticed, nextReview, notes);
        } catch (InvalidInputException | IllegalArgumentException | DateTimeParseException ex) {
            throw new StorageException("Invalid data in CSV at line " + lineNumber + ": " + ex.getMessage(), ex);
        }
    }

    private static String formatRow(ProblemEntry entry) {
        String nextReview = entry.nextReviewDate() == null ? "" : entry.nextReviewDate().toString();
        return String.join(",",
                String.valueOf(entry.id()),
                escape(entry.title()),
                escape(entry.topic()),
                escape(entry.difficulty().label()),
                escape(entry.status().label()),
                entry.lastPracticed().toString(),
                nextReview,
                escape(entry.notes()));
    }

    private static String escape(String value) {
        if (value == null) {
            return "";
        }
        if (value.contains(",") || value.contains("\"")) {
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }
        return value;
    }

    private static List<String> splitCsvLine(String line, int lineNumber) {
        List<String> fields = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean inQuotes = false;

        for (int i = 0; i < line.length(); i++) {
            char ch = line.charAt(i);
            if (inQuotes) {
                if (ch == '"') {
                    if (i + 1 < line.length() && line.charAt(i + 1) == '"') {
                        current.append('"');
                        i++;
                    } else {
                        inQuotes = false;
                    }
                } else {
                    current.append(ch);
                }
            } else if (ch == '"') {
                inQuotes = true;
            } else if (ch == ',') {
                fields.add(current.toString());
                current.setLength(0);
            } else {
                current.append(ch);
            }
        }

        if (inQuotes) {
            throw new StorageException("Corrupted CSV at line " + lineNumber + ": unclosed quote");
        }
        fields.add(current.toString());
        return fields;
    }
}
