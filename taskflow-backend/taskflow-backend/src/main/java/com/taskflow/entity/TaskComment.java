package com.taskflow.entity;
import jakarta.persistence.*; import java.time.LocalDateTime;
@Entity @Table(name="task_comments")
public class TaskComment {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private Task task; @ManyToOne(optional=false) private AppUser author;
 @Column(nullable=false,length=3000) private String content; private LocalDateTime createdAt=LocalDateTime.now();
 public Long getId(){return id;} public Task getTask(){return task;} public void setTask(Task v){task=v;} public AppUser getAuthor(){return author;} public void setAuthor(AppUser v){author=v;} public String getContent(){return content;} public void setContent(String v){content=v;} public LocalDateTime getCreatedAt(){return createdAt;}
}
