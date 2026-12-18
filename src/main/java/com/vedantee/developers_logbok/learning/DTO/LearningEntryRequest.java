
package com.vedantee.developers_logbok.learning.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record LearningEntryRequest(

        @NotBlank(message = "Title is required")
        @Size(max = 150)
        String title,

        @Size(max = 100)
        String topic,

        String learned,

        String difficulties,

        String nextSteps,

        LocalDate learningDate,

        @NotNull(message = "Project ID is required")
        Long projectId

) {}
