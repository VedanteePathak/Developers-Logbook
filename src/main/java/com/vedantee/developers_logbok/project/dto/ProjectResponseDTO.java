
package com.vedantee.developers_logbok.project.dto;

import java.time.LocalDateTime;

public record ProjectResponseDTO(
        Long id,
        String title,
        String description,
        String techStack,
        String githubUrl,
        String status,
        LocalDateTime createdAt
) {
}
