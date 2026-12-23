package com.tharucodes.studylog.storage;

import com.tharucodes.studylog.model.ProblemEntry;

import java.util.List;

/**
 * Persistence contract for loading and saving study log records.
 */
public interface ProblemRepository {

    List<ProblemEntry> findAll();

    void saveAll(List<ProblemEntry> entries);
}
