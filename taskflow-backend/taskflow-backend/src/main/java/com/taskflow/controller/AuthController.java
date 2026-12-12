package com.taskflow.controller;
import com.taskflow.dto.ApiDtos.*; import com.taskflow.entity.*; import com.taskflow.repository.UserRepository; import com.taskflow.security.JwtService; import com.taskflow.service.CurrentUserService; import jakarta.validation.Valid; import org.springframework.http.*; import org.springframework.security.authentication.*; import org.springframework.security.crypto.password.PasswordEncoder; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/auth")
public class AuthController {
 private final UserRepository users; private final PasswordEncoder encoder; private final AuthenticationManager auth; private final JwtService jwt; private final CurrentUserService current;
 public AuthController(UserRepository u,PasswordEncoder e,AuthenticationManager a,JwtService j,CurrentUserService c){users=u;encoder=e;auth=a;jwt=j;current=c;}
 private UserResponse view(AppUser u){return new UserResponse(u.getId(),u.getName(),u.getEmail(),u.getRole().name());}
 @PostMapping("/register") public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest r){if(users.existsByEmail(r.email().toLowerCase()))throw new IllegalArgumentException("Email is already registered");AppUser u=new AppUser();u.setName(r.name());u.setEmail(r.email().toLowerCase());u.setPassword(encoder.encode(r.password()));users.save(u);return ResponseEntity.status(201).body(new AuthResponse(jwt.generate(u.getEmail()),view(u)));}
 @PostMapping("/login") public AuthResponse login(@Valid @RequestBody LoginRequest r){auth.authenticate(new UsernamePasswordAuthenticationToken(r.email().toLowerCase(),r.password()));AppUser u=users.findByEmail(r.email().toLowerCase()).orElseThrow();return new AuthResponse(jwt.generate(u.getEmail()),view(u));}
 @GetMapping("/me") public UserResponse me(){return view(current.get());}
 @PutMapping("/me") public UserResponse update(@Valid @RequestBody ProfileUpdate r){AppUser u=current.get();u.setName(r.name());return view(users.save(u));}
 @PostMapping("/logout") public ResponseEntity<?> logout(){return ResponseEntity.ok(java.util.Map.of("message","Logged out. Discard the bearer token on the client."));}
}
