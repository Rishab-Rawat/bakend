package com.taskflow.controller;
import com.taskflow.dto.ApiDtos.*;import com.taskflow.entity.*;import com.taskflow.service.*;import jakarta.validation.Valid;import org.springframework.web.bind.annotation.*;import java.util.*;
@RestController @RequestMapping("/api/teams") public class TeamController {
 private final TeamService service;private final CurrentUserService current;public TeamController(TeamService s,CurrentUserService c){service=s;current=c;}
 @PostMapping public Map<String,Object> create(@Valid @RequestBody TeamRequest r){Team t=service.create(r.name(),r.description(),current.get());return Map.of("id",t.getId(),"name",t.getName(),"description",t.getDescription()==null?"":t.getDescription());}
 @GetMapping("/{id}/members") public List<Map<String,Object>> members(@PathVariable Long id){return service.list(id,current.get()).stream().map(m->Map.<String,Object>of("userId",m.getUser().getId(),"name",m.getUser().getName(),"email",m.getUser().getEmail(),"role",m.getMemberRole())).toList();}
 @PostMapping("/{id}/invitations") public Map<String,String> invite(@PathVariable Long id,@Valid @RequestBody InviteRequest r){service.invite(id,r.email(),current.get());return Map.of("message","User added to team");}
}
