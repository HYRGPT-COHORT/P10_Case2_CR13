package com.deloitte.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.deloitte.dto.Issue;
import com.deloitte.dto.ProjectResponseBody;
import com.deloitte.entity.Project;
import com.deloitte.repository.ProjectRepository;
import com.deloitte.service.ProjectService;

@RestController
@RequestMapping("/api/projects")
public class ProjectServiceController {
	
    private static final Logger logger = LoggerFactory.getLogger(ProjectServiceController.class);

	
	
	@Autowired
	ProjectService projectService;
	

	
//	 create project endpoint
	@PostMapping("${endpoint.project.create}")
	 public ResponseEntity<ProjectResponseBody> createProject(@RequestBody Project project) {
        Project created = projectService.createProject(project);

        ProjectResponseBody rb = new ProjectResponseBody();
        if (created != null) {
            logger.info("Project created successfully with ID: {}", created.getId());
            rb.setProject(created);
            rb.setMessage("Project created successfully");
            return ResponseEntity.status(HttpStatus.CREATED).body(rb);
        }
        logger.error("Failed to create project: {}", project.getProjectName());
        rb.setMessage("Unable to create project");
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(rb);
    }
	
//	get all projects endpoint 
	 @GetMapping("${endpoint.project.viewall}")
	public ResponseEntity<ProjectResponseBody> viewAllProjects() {
		 logger.info("Fetching all projects");
        List<Project> projects = projectService.getAllProjects();

        ProjectResponseBody rb = new ProjectResponseBody();
        rb.setProjects(projects);

        if (projects == null || projects.isEmpty()) {
        	 logger.warn("No projects found in the system");
            rb.setMessage("No projects found");
            return ResponseEntity.status(HttpStatus.OK).body(rb);
        }

        rb.setMessage("Projects fetched successfully");
        return ResponseEntity.ok(rb);
    }

	
//	update project endpoint
	 @PutMapping("${endpoint.project.update}")
	 public ResponseEntity<Project> updateProject(@PathVariable int projectId, @RequestBody Project project) {
		 logger.info("Request to update Project ID: {}", projectId);
		Project updated = projectService.updateProject(projectId, project);

		if(updated!=null) {
			 logger.info("Project ID: {} updated successfully", projectId);
			return ResponseEntity.status(HttpStatus.OK).body(updated);
		}else {
			 logger.warn("Update failed: Project ID: {} not found or invalid data", projectId);
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
		}
	}
	
//	get project by Id
	 @GetMapping("${endpoint.project.getbyid}")
	public ResponseEntity<Project> getProjectDeatilsById(@PathVariable int projectId){
		 logger.info("Fetching details for Project ID: {}", projectId);
		 Project project = projectService.getProjectById(projectId);
	        if (project != null) {
	            return ResponseEntity.ok(project);
	        }
	        logger.warn("Project ID: {} not found", projectId);
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		
	}
	
	 // get project by projectOwnerId
	@GetMapping("${endpoint.project.getbyowner}")
	public ResponseEntity<List<Project>> getProjectsByProjectOwnerId(@PathVariable int ownerId) {
		 logger.info("Fetching projects for Owner ID: {}", ownerId);
		List<Project> projects = projectService.findByProjectOwnerId(ownerId);
        if (projects == null || projects.isEmpty()) {
        	logger.warn("No projects found for Owner ID: {}", ownerId);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(projects);
	}
	
	// delete project endpoint
	 @DeleteMapping("${endpoint.project.delete}")
	public ResponseEntity<ProjectResponseBody> deleteProject(@PathVariable int projectId) {
		 logger.info("Request to delete Project ID: {}", projectId);
        boolean deleted = projectService.deleteProject(projectId);

        ProjectResponseBody rb = new ProjectResponseBody();
        if (deleted) {
        	 logger.info("Project ID: {} deleted successfully", projectId);
            rb.setMessage("Project deleted successfully");
            return ResponseEntity.status(HttpStatus.OK).body(rb);
        }
        logger.error("Delete failed: Project ID: {} not found", projectId);
        rb.setMessage("Project Id is not found or no project is there");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(rb);
    }
//	get issues by project Id (internal service communication)
	 @GetMapping("${endpoint.project.getissues}")
	public ResponseEntity<List<Issue>> getIssuesByProjectId(@PathVariable int projectId){
		 logger.info("Fetching issues for Project ID: {}", projectId);
		List<Issue> issues = projectService.getIssuesByProjectId(projectId);
		if(issues!=null) {
            logger.info("Found {} issues for Project ID: {}", issues.size(), projectId);
			return ResponseEntity.ok(issues);
		}
		logger.warn("No issues found or project not found for ID: {}", projectId);
		return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
	}
	
	
}
