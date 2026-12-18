
package com.vedantee.developers_logbok.project.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ProjectRequestDTO(

        @NotBlank(message = "Title is required")
        @Size(max = 150)
        String title,

        String description,

        String techStack,

        String githubUrl,

        String status
) {
}
