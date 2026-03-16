package com.deloitte.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.deloitte.IssueServiceApplication;
import com.deloitte.dto.UpdateIssueDto;
import com.deloitte.entity.Issue;
import com.deloitte.exception.IssueIdDoesNotExistsException;
import com.deloitte.exception.IssueWithAssigneeIdDoesNotExistsException;
import com.deloitte.exception.IssueWithProjectIdDoesNotExistsException;
import com.deloitte.exception.IssueWithProjectOwnerIdDoesNotExistsException;
import com.deloitte.repository.IssueRepository;


@Service
public class IssueServiceImpl implements IssueService {


	@Autowired
	IssueRepository issueRepository;

	@Override
	public Issue createIssue(Issue issue) {
		return issueRepository.save(issue);
	}

	@Override
	public List<Issue> getAllIssues() {
		return issueRepository.findAll();
	}

	@Override
	public Issue getIssueById(int id) {
		if(!issueRepository.existsById(id)) {
			throw new IssueIdDoesNotExistsException("Issue Id does not exists");
		}
		return issueRepository.findById(id).orElse(null);
	}
	

	@Override
	public Issue updateIssue(int id, UpdateIssueDto updateIssueDto) {
		
		Issue existingIssue = issueRepository.findById(id).orElse(null);
		
		existingIssue.setProjectId(updateIssueDto.getProjectId());
		existingIssue.setSummary(updateIssueDto.getSummary());
		existingIssue.setDescription(updateIssueDto.getDescription());
		existingIssue.setPriority(updateIssueDto.getPriority());
		existingIssue.setStatus(updateIssueDto.getStatus());
		existingIssue.setType(updateIssueDto.getType());
		existingIssue.setAssigneeId(updateIssueDto.getAssignee());
		existingIssue.setCreatedBy(updateIssueDto.getCreatedBy());
		existingIssue.setCreatedOn(updateIssueDto.getCreatedOn());
		existingIssue.setLastUpdatedOn(updateIssueDto.getLastUpdated());
		existingIssue.setSprint(updateIssueDto.getSprint());
		existingIssue.setStoryPoints(updateIssueDto.getStoryPoint());
		existingIssue.setTags(updateIssueDto.getTags());
		
		return issueRepository.save(existingIssue);
	}

	@Override
	public List<Issue> getIssueByProjectId(int projectId) {
		return issueRepository.findByProjectId(projectId);
	}

	@Override
	public List<Issue> getIssueByOwnerId(int createdBy) {
		return issueRepository.findByCreatedBy(createdBy);
	}

	@Override
	public List<Issue> getIssueByAssigneeId(int assigneeId) {
		return issueRepository.findByAssigneeId(assigneeId);
	}



}
