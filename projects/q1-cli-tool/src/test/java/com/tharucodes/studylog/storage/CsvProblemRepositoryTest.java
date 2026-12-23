package com.tharucodes.studylog.storage;

import com.tharucodes.studylog.exception.StorageException;
import com.tharucodes.studylog.model.Difficulty;
import com.tharucodes.studylog.model.ProblemEntry;
import com.tharucodes.studylog.model.ProblemStatus;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CsvProblemRepositoryTest {

    @TempDir
    Path tempDir;

    @Test
    void returnsEmptyListWhenFileDoesNotExist() {
        CsvProblemRepository repo = new CsvProblemRepository(tempDir.resolve("missing.csv"));
        assertTrue(repo.findAll().isEmpty());
    }

    @Test
    void saveAndLoadPreservesQuotesCommasAndNullReviewDates() {
        Path csv = tempDir.resolve("data").resolve("studylog.csv");
        CsvProblemRepository repo = new CsvProblemRepository(csv);

        List<ProblemEntry> input = List.of(
                new ProblemEntry(
                        1,
                        "Two Sum",
                        "arrays-and-hashing",
                        Difficulty.EASY,
                        ProblemStatus.SOLVED_INDEPENDENTLY,
                        LocalDate.of(2027, 1, 5),
                        LocalDate.of(2027, 1, 12),
                        "Used HashMap, checked \"duplicate\" edge case"
                ),
                new ProblemEntry(
                        2,
                        "Valid Anagram",
                        "arrays-and-hashing",
                        Difficulty.EASY,
                        ProblemStatus.INTERVIEW_READY,
                        LocalDate.of(2027, 1, 6),
                        null,
                        "int[26] frequency count"
                )
        );

        repo.saveAll(input);
        List<ProblemEntry> loaded = repo.findAll();

        assertEquals(2, loaded.size());
        assertEquals("Used HashMap, checked \"duplicate\" edge case", loaded.get(0).notes());
        assertNull(loaded.get(1).nextReviewDate());
        assertEquals(ProblemStatus.INTERVIEW_READY, loaded.get(1).status());
    }

    @Test
    void throwsStorageExceptionOnCorruptedCsvRow() throws IOException {
        Path csv = tempDir.resolve("bad.csv");
        Files.writeString(csv, "id,title,topic,difficulty,status,last_practiced,next_review_date,notes\n1,broken\n");
        CsvProblemRepository repo = new CsvProblemRepository(csv);

        assertThrows(StorageException.class, repo::findAll);
    }
}
