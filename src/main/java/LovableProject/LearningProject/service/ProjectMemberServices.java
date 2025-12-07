package LovableProject.LearningProject.service;

import LovableProject.LearningProject.Entity.ProjectMember;
import LovableProject.LearningProject.dto.memberDTO.InviteMemberRequest;
import LovableProject.LearningProject.dto.memberDTO.MemberResponse;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ProjectMemberServices {
     List<ProjectMember> getProjectMembers(Long projectId, Long userId);
     MemberResponse inviteMember(Long projectId, InviteMemberRequest request, Long userId);

    MemberResponse updateMemberRole(Long projectId, Long memberId, InviteMemberRequest request, Long userId);

    MemberResponse deleteProjectMember(Long projectId, Long memberId, Long userId);
}
