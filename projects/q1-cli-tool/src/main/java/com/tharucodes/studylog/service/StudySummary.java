package com.tharucodes.studylog.service;

/**
 * Aggregated counts reported by the stats command.
 */
public record StudySummary(
        int totalLogged,
        long independentlySolved,
        long attempted,
        long reSolvedAfterWeek,
        long interviewReady,
        long dueForReview
) {
}
