package com.taskflow.entity;
import jakarta.persistence.*; import java.time.LocalDateTime;
@Entity @Table(name="task_attachments")
public class TaskAttachment {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private Task task; @ManyToOne(optional=false) private AppUser uploadedBy;
 @Column(nullable=false) private String originalName; @Column(nullable=false,unique=true) private String storedName;
 private String contentType; private long size; private LocalDateTime uploadedAt=LocalDateTime.now();
 public Long getId(){return id;} public Task getTask(){return task;} public void setTask(Task v){task=v;} public AppUser getUploadedBy(){return uploadedBy;} public void setUploadedBy(AppUser v){uploadedBy=v;} public String getOriginalName(){return originalName;} public void setOriginalName(String v){originalName=v;} public String getStoredName(){return storedName;} public void setStoredName(String v){storedName=v;} public String getContentType(){return contentType;} public void setContentType(String v){contentType=v;} public long getSize(){return size;} public void setSize(long v){size=v;} public LocalDateTime getUploadedAt(){return uploadedAt;}
}
