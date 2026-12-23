package com.tharucodes.studylog.service;

import com.tharucodes.studylog.exception.InvalidInputException;
import com.tharucodes.studylog.model.ProblemEntry;
import com.tharucodes.studylog.model.ProblemStatus;
import com.tharucodes.studylog.storage.CsvProblemRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class StudyLogServiceTest {

    @TempDir
    Path tempDir;

    private StudyLogService service;
    private LocalDate today;

    @BeforeEach
    void setUp() {
        today = LocalDate.of(2027, 1, 10);
        Clock fixedClock = Clock.fixed(Instant.parse("2027-01-10T09:00:00Z"), ZoneOffset.UTC);
        CsvProblemRepository repo = new CsvProblemRepository(tempDir.resolve("studylog.csv"));
        service = new StudyLogService(repo, fixedClock);
    }

    @Test
    void addProblemSchedulesReviewAccordingToStatusAndBlocksDuplicates() {
        ProblemEntry attempted = service.addProblem(
                "3Sum", "two-pointers", "Medium", "attempted", "Sort + 2 pointers");
        ProblemEntry solved = service.addProblem(
                "Two Sum", "arrays-and-hashing", "Easy", "solved", "HashMap");

        assertEquals(today.plusDays(1), attempted.nextReviewDate());
        assertEquals(today.plusDays(7), solved.nextReviewDate());

        assertThrows(InvalidInputException.class, () ->
                service.addProblem("3sum", "two-pointers", "Medium", "attempted", ""));
    }

    @Test
    void promoteUpdatesStatusAndClearsReviewWhenInterviewReady() {
        ProblemEntry entry = service.addProblem("Binary Search", "binary-search", "Easy", "attempted", "");

        ProblemEntry reSolved = service.updateStatus(entry.id(), "resolved");
        assertEquals(ProblemStatus.RE_SOLVED, reSolved.status());
        assertEquals(today.plusDays(14), reSolved.nextReviewDate());

        ProblemEntry ready = service.updateStatus(entry.id(), "ready");
        assertEquals(ProblemStatus.INTERVIEW_READY, ready.status());
        assertNull(ready.nextReviewDate());
    }

    @Test
    void updateStatusThrowsForUnknownId() {
        assertThrows(InvalidInputException.class, () -> service.updateStatus(99, "solved"));
    }

    @Test
    void listDueForReviewAndSummaryReflectFourStageCounts() {
        service.addProblem("Two Sum", "arrays-and-hashing", "Easy", "solved", "");
        service.addProblem("3Sum", "two-pointers", "Medium", "attempted", "");
        ProblemEntry ready = service.addProblem("Valid Anagram", "arrays-and-hashing", "Easy", "ready", "");

        List<ProblemEntry> dueOnNextDay = service.listDueForReview(today.plusDays(1));
        assertEquals(1, dueOnNextDay.size());
        assertEquals("3Sum", dueOnNextDay.get(0).title());

        StudySummary summary = service.getSummary();
        assertEquals(3, summary.totalLogged());
        assertEquals(2, summary.independentlySolved());
        assertEquals(1, summary.attempted());
        assertEquals(1, summary.interviewReady());
        assertEquals(0, summary.dueForReview());
        assertEquals(ProblemStatus.INTERVIEW_READY, ready.status());
    }
}
