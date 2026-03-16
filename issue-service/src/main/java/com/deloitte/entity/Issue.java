package com.deloitte.entity;

import java.time.LocalDate;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.TableGenerator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonProperty.Access;

@Entity
@Table(name = "tbl_issues")
public class Issue {

	@Id
    @TableGenerator(name = "issue_gen", initialValue = 40001, allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.TABLE, generator = "issue_gen")
    @Column(name = "id")
    private int id;

	 @Column(name = "assignee_id")
	    private Integer assigneeId;

	    
	    @Column(name = "created_by", nullable = false)
	    private Integer createdBy;

	    @Column(name = "created_on", nullable = false)
	    private LocalDate createdOn;

	    @Column(name = "last_updated_on")
	    private LocalDate lastUpdatedOn;

	    @Column(name = "priority", nullable = false)
	    @Enumerated(EnumType.STRING)
	    private Priority priority;

	    @Column(name = "status", nullable = false)
	    @Enumerated(EnumType.STRING)
	    private Status status;

	    @Column(name = "type")
	    @Enumerated(EnumType.STRING)
	    private Type type;

	    @Column(name = "project_id", nullable = false)
	    private Integer projectId;

	    @Column(name = "sprint")
	    private String sprint;

	    @Column(name = "story_points")
	    private Integer storyPoints;

	    @Column(name = "summary", nullable = false, length = 255)
	    private String summary;

	    @Column(name = "description", length = 255)
	    private String description;

	    @Column(name = "tags", length = 255)
	    private String tags;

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

		public LocalDate getCreatedOn() {
			return createdOn;
		}

		public void setCreatedOn(LocalDate createdOn) {
			this.createdOn = createdOn;
		}

		public LocalDate getLastUpdatedOn() {
			return lastUpdatedOn;
		}

		public void setLastUpdatedOn(LocalDate lastUpdatedOn) {
			this.lastUpdatedOn = lastUpdatedOn;
		}

		public Priority getPriority() {
			return priority;
		}

		public void setPriority(Priority priority) {
			this.priority = priority;
		}

		public Status getStatus() {
			return status;
		}

		public void setStatus(Status status) {
			this.status = status;
		}

		public Type getType() {
			return type;
		}

		public void setType(Type type) {
			this.type = type;
		}

		public Integer getProjectId() {
			return projectId;
		}

		public void setProjectId(Integer projectId) {
			this.projectId = projectId;
		}

		public String getSprint() {
			return sprint;
		}

		public void setSprint(String sprint) {
			this.sprint = sprint;
		}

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

		public String getTags() {
			return tags;
		}

		public void setTags(String tags) {
			this.tags = tags;
		}

	   
    
    
//    @PrePersist
//    void onCreate() {
//        LocalDate now = LocalDate.now();
//        this.createdOn = (this.createdOn == null) ? now : this.createdOn;
//        this.lastUpdated = (this.lastUpdated == null) ? now : this.lastUpdated;
//    }
//
//    @PreUpdate
//    void onUpdate() {
//        this.lastUpdated = LocalDate.now();
//    }
    
    
}
