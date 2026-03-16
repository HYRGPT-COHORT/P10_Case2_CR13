package com.deloitte.entity;

import java.time.LocalDate;
import java.util.Date;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.TableGenerator;

@Entity
@Table(name = "tbl_projects")
public class Project {

	 @Id
	 @TableGenerator(name = "project_gen", initialValue = 20001, allocationSize = 1)
	 @GeneratedValue(strategy = GenerationType.TABLE, generator = "project_gen")
	 @Column(name = "id")
	 @Schema(accessMode = Schema.AccessMode.READ_ONLY, example = "1")
	 private int id;
	 
	 @Column(name = "project_name", nullable = false, length = 255)
	 private String projectName;
	 
	 @Column(name = "project_owner_Id", nullable = false)
	 @Schema(example = "100")
	 private int projectOwnerId;

	 @Column(name = "start_date", nullable = false)
	 private LocalDate startDate;

	 @Column(name = "end_date")
	 private LocalDate endDate;

		public int getId() {
			return id;
		}

		public void setId(int id) {
			this.id = id;
		}

		public int getProjectOwner() {
			return projectOwnerId;
		}

		public void setProjectOwner(int projectOwner) {
			this.projectOwnerId = projectOwner;
		}

		public String getProjectName() {
			return projectName;
		}

		public void setProjectName(String projectName) {
			this.projectName = projectName;
		}

		public LocalDate getStartDate() {
			return startDate;
		}

		public void setStartDate(LocalDate startDate) {
			this.startDate = startDate;
		}

		public LocalDate getEndDate() {
			return endDate;
		}

		public void setEndDate(LocalDate endDate) {
			this.endDate = endDate;
		}
	    
	    
}
