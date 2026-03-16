package com.deloitte.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deloitte.dto.UpdateIssueDto;
import com.deloitte.entity.Issue;
import com.deloitte.service.IssueService;

@RestController
@RequestMapping("/api/issues")
public class IssueServiceController {

	@Autowired
	IssueService issueService;
	
    private static final Logger logger = LoggerFactory.getLogger(IssueServiceController.class);

//	create issue endpoint
	@PostMapping("${endpoint.issue.create}")
	public ResponseEntity<Issue> createIssue(Issue issue){
		Issue issue1 = issueService.createIssue(issue);
		if(issue1!=null) {
			logger.info("Issue created successfully with ID: {}", issue1.getId());
			return ResponseEntity.status(HttpStatus.CREATED).body(issue1);
		}else {
			logger.error("Failed to create issue: Service returned null");
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}
	
//	get all issues endpoint
	@GetMapping("${endpoint.issue.getall}")

	public List<Issue> getAllIssues() {
		logger.info("Fetching all issues from the system");
		return issueService.getAllIssues();
	}
	
//	get issue by id 
	@GetMapping("${endpoint.issue.getbyid}")
	public ResponseEntity<Issue> getIssueById(@PathVariable int issueId){
		 logger.info("Fetching details for Issue ID: {}", issueId);
		Issue issue =issueService.getIssueById(issueId);
		if(issue!=null) {
			return ResponseEntity.ok(issue);
		}else {
			 logger.warn("Issue with ID: {} not found", issueId);
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
	}
	
//	update issue endpoint
	@PutMapping("${endpoint.issue.update}")
	public ResponseEntity<Issue>updateIssue(@PathVariable int issueId , @RequestBody UpdateIssueDto updateIssueDto){
		 logger.info("Updating Issue ID: {}", issueId);
		Issue issue = issueService.updateIssue(issueId, updateIssueDto);
		if(issue!=null)
		{
			 logger.info("Issue ID: {} updated successfully", issueId);
			return ResponseEntity.status(HttpStatus.OK).body(issue);
		}else {
			logger.error("Update failed: Issue ID: {} not found", issueId);
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		
	}
	
//	get issue by projectId endpoint
    @GetMapping("${endpoint.issue.getbyproject}")
	public ResponseEntity<List<Issue>> getIssuesByProjectId(@PathVariable int projectId){
    	logger.info("Fetching issues for Project ID: {}", projectId);
		List<Issue> issues = issueService.getIssueByProjectId(projectId);
		if(issues == null || issues.isEmpty()) {
			logger.warn("No issues found for Project ID: {}", projectId);
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
        return ResponseEntity.ok(issues);
	}
	
//	get issue by ownerId endpoint
    @GetMapping("${endpoint.issue.getbyowner}")
	public ResponseEntity<List<Issue>> getIssuesByOwnerId(@PathVariable int ownerId){
    	logger.info("Fetching issues created by Owner ID: {}", ownerId);
		List<Issue> issues = issueService.getIssueByOwnerId(ownerId);
		if(issues == null || issues.isEmpty()) {
			logger.warn("No issues found for Owner ID: {}", ownerId);
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		return ResponseEntity.ok(issues);
	}
	
//	get issue by assigneeId endpoint
    @GetMapping("${endpoint.issue.getbyassignee}")
	public ResponseEntity<List<Issue>> getIssuesByAssigneeId(@PathVariable int assigneeId){
    	 logger.info("Fetching issues assigned to User ID: {}", assigneeId);
		List<Issue> issues = issueService.getIssueByAssigneeId(assigneeId);
		if(issues == null || issues.isEmpty()) {
			logger.warn("No issues found for Assignee ID: {}", assigneeId);
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		return ResponseEntity.ok(issues);
	}
}
