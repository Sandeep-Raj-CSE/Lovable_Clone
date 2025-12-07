package LovableProject.LearningProject.dto.memberDTO;

import LovableProject.LearningProject.Enum.ProjectRole;

public record InviteMemberRequest(
        String email,
        ProjectRole role

) {
}
