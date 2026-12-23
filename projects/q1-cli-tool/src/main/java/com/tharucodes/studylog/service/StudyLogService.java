package com.tharucodes.studylog.service;

import com.tharucodes.studylog.exception.InvalidInputException;
import com.tharucodes.studylog.model.Difficulty;
import com.tharucodes.studylog.model.ProblemEntry;
import com.tharucodes.studylog.model.ProblemStatus;
import com.tharucodes.studylog.storage.ProblemRepository;
import com.tharucodes.studylog.validation.InputValidator;

import java.time.Clock;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Core application service managing problem logging, validation, and 7-day spaced repetition.
 */
public class StudyLogService {

    public static final int REVIEW_INTERVAL_DAYS = 7;

    private final ProblemRepository repository;
    private final Clock clock;

    public StudyLogService(ProblemRepository repository) {
        this(repository, Clock.systemDefaultZone());
    }

    public StudyLogService(ProblemRepository repository, Clock clock) {
        this.repository = repository;
        this.clock = clock;
    }

    public ProblemEntry addProblem(
            String rawTitle,
            String rawTopic,
            String rawDifficulty,
            String rawStatus,
            String rawNotes
    ) {
        String title = InputValidator.requireNonBlank(rawTitle, "Title");
        String topic = InputValidator.requireNonBlank(rawTopic, "Topic");
        Difficulty difficulty = Difficulty.parse(rawDifficulty);
        ProblemStatus status = (rawStatus == null || rawStatus.isBlank())
                ? ProblemStatus.ATTEMPTED
                : ProblemStatus.parse(rawStatus);
        String notes = InputValidator.sanitizeNotes(rawNotes);

        List<ProblemEntry> entries = new ArrayList<>(repository.findAll());
        boolean duplicateExists = entries.stream()
                .anyMatch(e -> e.title().equalsIgnoreCase(title) && e.topic().equalsIgnoreCase(topic));
        if (duplicateExists) {
            throw new InvalidInputException(
                    "Problem '" + title + "' already exists under topic '" + topic + "'.");
        }

        int nextId = entries.stream().mapToInt(ProblemEntry::id).max().orElse(0) + 1;
        LocalDate today = LocalDate.now(clock);
        LocalDate nextReview = computeNextReview(status, today);

        ProblemEntry created = new ProblemEntry(
                nextId, title, topic, difficulty, status, today, nextReview, notes);
        entries.add(created);
        repository.saveAll(entries);
        return created;
    }

    public ProblemEntry updateStatus(int id, String rawStatus) {
        ProblemStatus newStatus = ProblemStatus.parse(rawStatus);
        List<ProblemEntry> entries = new ArrayList<>(repository.findAll());

        for (int i = 0; i < entries.size(); i++) {
            ProblemEntry current = entries.get(i);
            if (current.id() == id) {
                LocalDate today = LocalDate.now(clock);
                ProblemEntry updated = current.withStatus(
                        newStatus, today, computeNextReview(newStatus, today));
                entries.set(i, updated);
                repository.saveAll(entries);
                return updated;
            }
        }

        throw new InvalidInputException("No problem found with ID " + id + ".");
    }

    public List<ProblemEntry> listProblems(String topicFilter, ProblemStatus statusFilter) {
        return repository.findAll().stream()
                .filter(e -> topicFilter == null || topicFilter.isBlank()
                        || e.topic().equalsIgnoreCase(topicFilter.trim()))
                .filter(e -> statusFilter == null || e.status() == statusFilter)
                .sorted(Comparator.comparingInt(ProblemEntry::id))
                .toList();
    }

    public List<ProblemEntry> listDueForReview(LocalDate asOfDate) {
        LocalDate targetDate = asOfDate == null ? LocalDate.now(clock) : asOfDate;
        return repository.findAll().stream()
                .filter(e -> e.nextReviewDate() != null && !e.nextReviewDate().isAfter(targetDate))
                .sorted(Comparator.comparing(ProblemEntry::nextReviewDate).thenComparingInt(ProblemEntry::id))
                .toList();
    }

    public StudySummary getSummary() {
        List<ProblemEntry> all = repository.findAll();
        long solvedCount = all.stream().filter(e -> e.status().countsAsSolved()).count();
        long attemptedCount = all.stream().filter(e -> e.status() == ProblemStatus.ATTEMPTED).count();
        long reSolvedCount = all.stream().filter(e -> e.status() == ProblemStatus.RE_SOLVED).count();
        long interviewReadyCount = all.stream().filter(e -> e.status() == ProblemStatus.INTERVIEW_READY).count();
        long dueTodayCount = listDueForReview(LocalDate.now(clock)).size();
        return new StudySummary(
                all.size(), solvedCount, attemptedCount, reSolvedCount, interviewReadyCount, dueTodayCount);
    }

    private static LocalDate computeNextReview(ProblemStatus status, LocalDate practicedOn) {
        return switch (status) {
            case ATTEMPTED -> practicedOn.plusDays(1);
            case SOLVED_INDEPENDENTLY -> practicedOn.plusDays(REVIEW_INTERVAL_DAYS);
            case RE_SOLVED -> practicedOn.plusDays(REVIEW_INTERVAL_DAYS * 2L);
            case INTERVIEW_READY -> null;
        };
    }
}
