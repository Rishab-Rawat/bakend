package com.taskflow.entity;
import jakarta.persistence.*; import java.time.LocalDateTime;
@Entity @Table(name="teams")
public class Team {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,length=120) private String name;
 @Column(length=500) private String description;
 @ManyToOne(optional=false) private AppUser owner;
 private LocalDateTime createdAt=LocalDateTime.now();
 public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;} public String getDescription(){return description;} public void setDescription(String v){description=v;} public AppUser getOwner(){return owner;} public void setOwner(AppUser v){owner=v;} public LocalDateTime getCreatedAt(){return createdAt;}
}
