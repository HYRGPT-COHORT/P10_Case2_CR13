	package com.deloitte.entity;
	
	import jakarta.persistence.Column;
	import jakarta.persistence.Entity;
	import jakarta.persistence.GeneratedValue;
	import jakarta.persistence.GenerationType;
	import jakarta.persistence.Id;
	import jakarta.persistence.Table;
	import jakarta.persistence.TableGenerator;
	
	@Entity
	@Table(name = "tbl_users")
	public class User {
		
		 @Id
		 @TableGenerator(name = "user_gen", initialValue = 10001, allocationSize = 1)
		 @GeneratedValue(strategy = GenerationType.TABLE, generator = "user_gen")
		 
		 @Column(name = "user_id")
		 private int userId;
		 
		 @Column(name = "name", nullable = false, length = 255)
		 private String name;
		 
		 @Column(name = "email", nullable = false,  length = 255)
		 private String email;
	
		 @Column(name = "password", nullable = false, length = 255)
		 private String password;
		 
		 @Column(name = "role", nullable = false)
		 private String role;   // 0 - Assignee , 1 - ProjectOwner
	
		 @Column(name = "profile", length = 255)
		 private String profile;
		    
		  
		    
	
			public int getUserId() {
				return userId;
			}
	
			public void setUserId(int userId) {
				this.userId = userId;
			}
	
			public String getRole() {
				return role;
			}
	
			public void setRole(String role) {
				this.role = role;
			}
	
			public String getEmail() {
				return email;
			}
	
			public void setEmail(String email) {
				this.email = email;
			}
	
			public String getName() {
				return name;
			}
	
			public void setName(String name) {
				this.name = name;
			}
	
			public String getPassword() {
				return password;
			}
	
			public void setPassword(String password) {
				this.password = password;
			}
	
			public String getProfile() {
				return profile;
			}
	
			public void setProfile(String profile) {
				this.profile = profile;
			}
	
		    
			
		    
		 
	}
