package com.deloitte.service;

import java.util.List;

import com.deloitte.dto.UpdateIssueDto;
import com.deloitte.entity.Issue;

public interface IssueService {
	Issue createIssue(Issue issue);
	List<Issue> getAllIssues();
	Issue getIssueById(int id);
	Issue updateIssue(int id , UpdateIssueDto  updateIssueDto);
	List<Issue> getIssueByProjectId(int projectId);
	List<Issue> getIssueByOwnerId(int createdBy);
	List<Issue> getIssueByAssigneeId(int assigneeId);
	
}
