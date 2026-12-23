package com.tharucodes.studylog.model;

import java.time.LocalDate;

/**
 * Immutable study record for a tracked DSA problem.
 */
public record ProblemEntry(
        int id,
        String title,
        String topic,
        Difficulty difficulty,
        ProblemStatus status,
        LocalDate lastPracticed,
        LocalDate nextReviewDate,
        String notes
) {

    public ProblemEntry withStatus(ProblemStatus newStatus, LocalDate practicedOn, LocalDate nextReview) {
        return new ProblemEntry(id, title, topic, difficulty, newStatus, practicedOn, nextReview, notes);
    }
}
