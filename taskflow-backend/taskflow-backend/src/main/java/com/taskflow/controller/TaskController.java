package com.taskflow.controller;
import com.taskflow.dto.ApiDtos.*;import com.taskflow.entity.*;import com.taskflow.service.*;import jakarta.validation.Valid;import org.springframework.web.bind.annotation.*;import java.util.*;
@RestController @RequestMapping("/api/tasks") public class TaskController {
 private final TaskService service;private final CurrentUserService current;public TaskController(TaskService s,CurrentUserService c){service=s;current=c;}
 private Map<String,Object> view(Task t){Map<String,Object> m=new LinkedHashMap<>();m.put("id",t.getId());m.put("title",t.getTitle());m.put("description",t.getDescription());m.put("dueDate",t.getDueDate());m.put("status",t.getStatus());m.put("creator",Map.of("id",t.getCreator().getId(),"name",t.getCreator().getName()));m.put("assignee",t.getAssignee()==null?null:Map.of("id",t.getAssignee().getId(),"name",t.getAssignee().getName(),"email",t.getAssignee().getEmail()));m.put("team",t.getTeam()==null?null:Map.of("id",t.getTeam().getId(),"name",t.getTeam().getName()));m.put("createdAt",t.getCreatedAt());m.put("updatedAt",t.getUpdatedAt());return m;}
 @PostMapping public Map<String,Object> create(@Valid @RequestBody TaskRequest r){return view(service.create(r.title(),r.description(),r.dueDate(),r.assigneeId(),r.teamId(),current.get()));}
 @GetMapping public List<Map<String,Object>> list(@RequestParam(required=false) TaskStatus status,@RequestParam(required=false) String q,@RequestParam(required=false) Long teamId,@RequestParam(defaultValue="false") boolean assignedToMe,@RequestParam(defaultValue="createdAt") String sort){return service.search(current.get(),status,q,teamId,assignedToMe,sort).stream().map(this::view).toList();}
 @GetMapping("/{id}") public Map<String,Object> get(@PathVariable Long id){return view(service.get(id,current.get()));}
 @PutMapping("/{id}") public Map<String,Object> update(@PathVariable Long id,@Valid @RequestBody TaskRequest r){return view(service.update(id,r.title(),r.description(),r.dueDate(),r.assigneeId(),r.teamId(),current.get()));}
 @PatchMapping("/{id}/status") public Map<String,Object> status(@PathVariable Long id,@Valid @RequestBody StatusRequest r){return view(service.status(id,r.status(),current.get()));}
 @DeleteMapping("/{id}") public Map<String,String> delete(@PathVariable Long id){service.delete(id,current.get());return Map.of("message","Task deleted");}
}
