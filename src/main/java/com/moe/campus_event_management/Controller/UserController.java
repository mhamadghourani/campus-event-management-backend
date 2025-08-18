package com.moe.campus_event_management.Controller;

import com.moe.campus_event_management.entity.Users;
import com.moe.campus_event_management.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @GetMapping
    public List<Users> getAllUsers(){
        return userRepository.findAll();
    }
    @GetMapping("/{id}")
    public Optional<Users> getUserById(@PathVariable Long id) {
        return userRepository.findById(id);
    }
    @PostMapping
    public Users createUser(@RequestBody Users user){
        return userRepository.save(user);
    }

}
