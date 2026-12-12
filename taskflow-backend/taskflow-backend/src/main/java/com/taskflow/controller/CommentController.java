package com.taskflow.controller;
import com.taskflow.dto.ApiDtos.CommentRequest;import com.taskflow.entity.*;import com.taskflow.repository.CommentRepository;import com.taskflow.service.*;import jakarta.validation.Valid;import org.springframework.web.bind.annotation.*;import java.util.*;
@RestController @RequestMapping("/api/tasks/{taskId}/comments") public class CommentController {
 private final CommentRepository comments;private final TaskService tasks;private final CurrentUserService current;public CommentController(CommentRepository c,TaskService t,CurrentUserService u){comments=c;tasks=t;current=u;}
 @GetMapping public List<Map<String,Object>> list(@PathVariable Long taskId){tasks.get(taskId,current.get());return comments.findByTaskIdOrderByCreatedAtAsc(taskId).stream().map(this::view).toList();}
 @PostMapping public Map<String,Object> add(@PathVariable Long taskId,@Valid @RequestBody CommentRequest r){TaskComment c=new TaskComment();c.setTask(tasks.get(taskId,current.get()));c.setAuthor(current.get());c.setContent(r.content());return view(comments.save(c));}
 private Map<String,Object> view(TaskComment c){return Map.of("id",c.getId(),"content",c.getContent(),"author",c.getAuthor().getName(),"createdAt",c.getCreatedAt());}
}
