package com.deloitte.service;

import java.util.List;

import org.springframework.web.bind.annotation.PathVariable;

import com.deloitte.dto.Issue;
import com.deloitte.entity.Project;

public interface ProjectService {
	Project createProject(Project project);
	List<Project> getAllProjects();
	Project getProjectById(int id);
	List<Project> findByProjectOwnerId(int projectOwnerId);
    Project updateProject(int projectId, Project project);

	 boolean deleteProject(int projectId);
	 List<Issue> getIssuesByProjectId(@PathVariable int projectId);
//	Project void deleteProject(int id);  here delete serivce 
}
