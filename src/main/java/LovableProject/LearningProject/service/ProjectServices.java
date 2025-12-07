package LovableProject.LearningProject.service;

import LovableProject.LearningProject.dto.projects.ProjectRequest;
import LovableProject.LearningProject.dto.projects.ProjectResponse;
import LovableProject.LearningProject.dto.projects.ProjectSummaryResponse;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ProjectServices {
     List<ProjectSummaryResponse> getUserProject(Long userId);

     ProjectResponse getProjectById(Long id, Long userId);
     ProjectResponse createProjects(ProjectRequest projectRequest, Long userId);
     ProjectResponse updateProjects(Long id, ProjectRequest projectRequest, Long userId);

    void softDelete(Long id, Long userId);
}
