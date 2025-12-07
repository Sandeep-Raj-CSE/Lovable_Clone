package LovableProject.LearningProject.dto.projects;

import LovableProject.LearningProject.dto.AuthDTO.userProfileResponse;

import java.time.Instant;

public record ProjectResponse(
        Long id,
        String name,
        Instant createdAt,
        Instant updatedAt,
        userProfileResponse owner
) {
}
