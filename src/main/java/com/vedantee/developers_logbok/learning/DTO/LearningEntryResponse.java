
package com.vedantee.developers_logbok.learning.DTO;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record LearningEntryResponse(

        Long id,

        String title,

        String topic,

        String learned,

        String difficulties,

        String nextSteps,

        LocalDate learningDate,

        LocalDateTime createdAt,

        Long projectId,

        String projectTitle

) {}
