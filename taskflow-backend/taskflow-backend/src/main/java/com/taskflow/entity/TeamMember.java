package com.taskflow.entity;
import jakarta.persistence.*; import java.time.LocalDateTime;
@Entity @Table(name="team_members",uniqueConstraints=@UniqueConstraint(columnNames={"team_id","user_id"}))
public class TeamMember {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private Team team; @ManyToOne(optional=false) private AppUser user;
 @Column(nullable=false,length=20) private String memberRole="MEMBER"; private LocalDateTime joinedAt=LocalDateTime.now();
 public Long getId(){return id;} public Team getTeam(){return team;} public void setTeam(Team v){team=v;} public AppUser getUser(){return user;} public void setUser(AppUser v){user=v;} public String getMemberRole(){return memberRole;} public void setMemberRole(String v){memberRole=v;}
}
