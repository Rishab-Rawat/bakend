package com.taskflow.entity;
import jakarta.persistence.*; import java.time.*;
@Entity @Table(name="tasks")
public class Task {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,length=180) private String title;
 @Column(length=5000) private String description;
 private LocalDate dueDate;
 @Enumerated(EnumType.STRING) @Column(nullable=false,length=20) private TaskStatus status=TaskStatus.OPEN;
 @ManyToOne(optional=false) private AppUser creator;
 @ManyToOne private AppUser assignee;
 @ManyToOne private Team team;
 private LocalDateTime createdAt=LocalDateTime.now(); private LocalDateTime updatedAt=LocalDateTime.now();
 @PreUpdate void update(){updatedAt=LocalDateTime.now();}
 public Long getId(){return id;} public String getTitle(){return title;} public void setTitle(String v){title=v;} public String getDescription(){return description;} public void setDescription(String v){description=v;} public LocalDate getDueDate(){return dueDate;} public void setDueDate(LocalDate v){dueDate=v;} public TaskStatus getStatus(){return status;} public void setStatus(TaskStatus v){status=v;} public AppUser getCreator(){return creator;} public void setCreator(AppUser v){creator=v;} public AppUser getAssignee(){return assignee;} public void setAssignee(AppUser v){assignee=v;} public Team getTeam(){return team;} public void setTeam(Team v){team=v;} public LocalDateTime getCreatedAt(){return createdAt;} public LocalDateTime getUpdatedAt(){return updatedAt;}
}
