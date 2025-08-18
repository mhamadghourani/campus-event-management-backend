package com.moe.campus_event_management.Controller;

import com.moe.campus_event_management.entity.Role;
import com.moe.campus_event_management.entity.Users;
import com.moe.campus_event_management.repository.UserRepository;
import com.moe.campus_event_management.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/signup")
    public String signup(@RequestBody Users user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        if(user.getRole() == null) user.setRole(Role.ROLE_STUDENT); // default role
        userRepository.save(user);
        return "User registered!";
    }

    @PostMapping("/login")
    public String login(@RequestBody Users request){
        Optional<Users> userOptional = userRepository.findByUsername(request.getUsername());
        if(userOptional.isEmpty()) return "User not found!";
        Users user = userOptional.get();

        if(!passwordEncoder.matches(request.getPassword(), user.getPassword())){
            return "Wrong password!";
        }

        return JwtUtil.generateToken(user.getUsername(), user.getRole());
    }
}


