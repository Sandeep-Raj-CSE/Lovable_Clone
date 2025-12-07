package LovableProject.LearningProject.service;

import LovableProject.LearningProject.dto.FileDTO.FileContentResponse;
import LovableProject.LearningProject.dto.FileDTO.FileNodes;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public interface FileServices {
     List<FileNodes> getFileNodes(Long projectId, Long userId);

    FileContentResponse getFileContent(Long projectId, String path, Long userId);
}
