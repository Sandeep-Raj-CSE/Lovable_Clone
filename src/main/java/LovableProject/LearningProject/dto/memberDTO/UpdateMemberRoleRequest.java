package LovableProject.LearningProject.dto.memberDTO;

import LovableProject.LearningProject.Enum.ProjectRole;

public record UpdateMemberRoleRequest(
        ProjectRole role
) {
}
