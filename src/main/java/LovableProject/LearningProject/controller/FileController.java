package LovableProject.LearningProject.controller;


import LovableProject.LearningProject.dto.FileDTO.FileContentResponse;
import LovableProject.LearningProject.dto.FileDTO.FileNodes;
import LovableProject.LearningProject.dto.FileDTO.FileTreeResponse;
import LovableProject.LearningProject.service.FileServices;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/projects/{projectId}/files")
public class FileController {
    private final FileServices fileServices;


    @GetMapping
    public ResponseEntity<List<FileNodes>> getFileTree(@PathVariable
                                                       Long projectId){
        Long userId = 1l;
        return ResponseEntity.ok(fileServices.getFileNodes(projectId,userId));
    }


    @GetMapping("/{*path}")
    public ResponseEntity<FileContentResponse> getFile(
            @PathVariable Long projectId,
            @PathVariable String path
    ){
        Long userId = 1L;
        return ResponseEntity.ok(fileServices.getFileContent(projectId,path,userId));
    }

}
