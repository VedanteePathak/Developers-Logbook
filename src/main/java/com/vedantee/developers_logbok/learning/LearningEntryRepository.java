
package com.vedantee.developers_logbok.learning;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LearningEntryRepository
        extends JpaRepository<LearningEntry, Long> {

    List<LearningEntry> findByProjectId(Long projectId);
}
