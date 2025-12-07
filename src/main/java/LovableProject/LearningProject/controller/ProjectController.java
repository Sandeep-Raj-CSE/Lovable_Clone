package LovableProject.LearningProject.controller;


import LovableProject.LearningProject.dto.projects.ProjectRequest;
import LovableProject.LearningProject.dto.projects.ProjectResponse;
import LovableProject.LearningProject.dto.projects.ProjectSummaryResponse;
import LovableProject.LearningProject.service.ProjectServices;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor

@Controller
public class ProjectController {

    private final ProjectServices projectServices;


    @GetMapping
    public ResponseEntity<List<ProjectSummaryResponse>> getMyProjects(){
        Long userId = 1L;
        return ResponseEntity.ok(projectServices.getUserProject(userId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProjectResponse> getProjectById(@PathVariable Long id){
        Long userId = 1L;
        return ResponseEntity.ok(projectServices.getProjectById(id, userId));


    }



    @PostMapping
    public ResponseEntity<ProjectResponse> createProjects(@RequestBody ProjectRequest projectRequest){
        Long userId = 1L;
        return ResponseEntity.status(HttpStatus.CREATED).body(projectServices.createProjects(projectRequest,userId));

    }


    @PatchMapping("/{id}")
    public ResponseEntity<ProjectResponse> updateProjects(@PathVariable Long id, @RequestBody ProjectRequest projectRequest){

        Long userId = 1L;
        return ResponseEntity.ok(projectServices.updateProjects(id, projectRequest, userId));
    }


    @DeleteMapping("/{id}")

    public ResponseEntity<Void> deleteProject(@PathVariable Long id){
        Long userId = 1L;
        projectServices.softDelete(id, userId);
        return ResponseEntity.noContent().build();
    }

}
