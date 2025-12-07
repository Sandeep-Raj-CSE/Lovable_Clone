package LovableProject.LearningProject.dto.FileDTO;

import java.time.Instant;

public record FileNodes(
        String path,
        Instant ModifiedAt,
        Long size,
        String type
) {
}
