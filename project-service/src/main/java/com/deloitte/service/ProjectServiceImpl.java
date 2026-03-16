package com.deloitte.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deloitte.client.IssueFeign;
import com.deloitte.dto.Issue;
import com.deloitte.entity.Project;
import com.deloitte.exception.ProjectIdDoesNotExistsExecption;
import com.deloitte.exception.ProjectOwnerDoesNotExistsException;
import com.deloitte.repository.ProjectRepository;

@Service
public class ProjectServiceImpl implements ProjectService {

	@Autowired
	ProjectRepository projectRepository;
	
	@Autowired
	IssueFeign issueFeign;
	
	@Override
	public Project createProject(Project project) {
		return projectRepository.save(project);
	}

	@Override
	public List<Project> getAllProjects() {
		return projectRepository.findAll();
	}

	@Override
	public Project getProjectById(int id) {
		if (!projectRepository.existsById(id)) {
            throw new ProjectIdDoesNotExistsExecption("Project Id does not exists");
        }
		return projectRepository.findById(id);
	}

	@Override
	public List<Project> findByProjectOwnerId(int projectOwnerId) {
		return projectRepository.findByProjectOwnerId(projectOwnerId);
	}

	

	@Override
	public boolean deleteProject(int projectId) {
	        projectRepository.deleteById(projectId);
	        return true;
	}

	@Override
	public Project updateProject(int projectId, Project project) {
        project.setId(projectId);
        return projectRepository.save(project);
	}

	@Override
	public List<Issue> getIssuesByProjectId(int projectId) {
		return issueFeign.getIssuesByProjectId(projectId);
	}
	

}
