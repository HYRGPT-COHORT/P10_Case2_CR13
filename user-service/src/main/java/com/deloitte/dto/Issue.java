package com.deloitte.dto;

public class Issue {
	private int id;
	private Integer assigneeId;
	private Integer createdBy;
	private Integer storyPoints;
	private String summary;
	private String description;
	public Integer getStoryPoints() {
		return storyPoints;
	}
	public void setStoryPoints(Integer storyPoints) {
		this.storyPoints = storyPoints;
	}
	public String getSummary() {
		return summary;
	}
	public void setSummary(String summary) {
		this.summary = summary;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public Integer getAssigneeId() {
		return assigneeId;
	}
	public void setAssigneeId(Integer assigneeId) {
		this.assigneeId = assigneeId;
	}
	public Integer getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(Integer createdBy) {
		this.createdBy = createdBy;
	}
	
	
}
