package com.taskflow.service;
import com.taskflow.entity.*; import com.taskflow.exception.NotFoundException; import com.taskflow.repository.*; import org.springframework.stereotype.Service; import java.util.*;
@Service public class TeamService {
 private final TeamRepository teams;private final TeamMemberRepository members;private final UserRepository users;
 public TeamService(TeamRepository t,TeamMemberRepository m,UserRepository u){teams=t;members=m;users=u;}
 public Team create(String name,String desc,AppUser owner){Team t=new Team();t.setName(name);t.setDescription(desc);t.setOwner(owner);t=teams.save(t);add(t,owner,"OWNER");return t;}
 public Team get(Long id){return teams.findById(id).orElseThrow(()->new NotFoundException("Team not found"));}
 public void requireMember(Long teamId,Long userId){if(!members.existsByTeamIdAndUserId(teamId,userId))throw new IllegalArgumentException("You must be a team member to access this team");}
 public TeamMember add(Team t,AppUser u,String role){if(members.existsByTeamIdAndUserId(t.getId(),u.getId()))throw new IllegalArgumentException("User is already a team member");TeamMember m=new TeamMember();m.setTeam(t);m.setUser(u);m.setMemberRole(role);return members.save(m);}
 public List<TeamMember> list(Long teamId,AppUser actor){requireMember(teamId,actor.getId());return members.findByTeamId(teamId);}
 public void invite(Long teamId,String email,AppUser actor){Team t=get(teamId);if(!t.getOwner().getId().equals(actor.getId()))throw new IllegalArgumentException("Only the team owner can invite members");AppUser invitee=users.findByEmail(email.toLowerCase()).orElseThrow(()->new NotFoundException("No registered user with that email"));add(t,invitee,"MEMBER");}
}
