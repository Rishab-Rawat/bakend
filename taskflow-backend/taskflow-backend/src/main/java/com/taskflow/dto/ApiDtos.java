package com.taskflow.dto;
import jakarta.validation.constraints.*; import java.time.LocalDate;
public class ApiDtos {
 public record RegisterRequest(@NotBlank @Size(max=100) String name,@Email @NotBlank String email,@NotBlank @Size(min=8,max=72) String password){}
 public record LoginRequest(@Email @NotBlank String email,@NotBlank String password){}
 public record ProfileUpdate(@NotBlank @Size(max=100) String name){}
 public record AuthResponse(String token,UserResponse user){}
 public record UserResponse(Long id,String name,String email,String role){}
 public record TaskRequest(@NotBlank @Size(max=180) String title,@Size(max=5000) String description,LocalDate dueDate,Long assigneeId,Long teamId){}
 public record StatusRequest(@NotNull com.taskflow.entity.TaskStatus status){}
 public record TeamRequest(@NotBlank @Size(max=120) String name,@Size(max=500) String description){}
 public record InviteRequest(@Email @NotBlank String email){}
 public record CommentRequest(@NotBlank @Size(max=3000) String content){}
}
