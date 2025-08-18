package com.moe.campus_event_management.Controller;

import com.moe.campus_event_management.entity.Event;
import com.moe.campus_event_management.entity.Registration;
import com.moe.campus_event_management.entity.Users;
import com.moe.campus_event_management.repository.EventRepository;
import com.moe.campus_event_management.repository.RegistrationRepository;
import com.moe.campus_event_management.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/registrations")
public class RegistrationController {

    private final EventRepository eventRepository;
    private final RegistrationRepository registrationRepository;
    private final UserRepository userRepository;

    public RegistrationController (
          EventRepository eventRepository,
          RegistrationRepository registrationRepository,
          UserRepository userRepository
    ){
        this.eventRepository = eventRepository;
        this.userRepository = userRepository;
        this.registrationRepository = registrationRepository;
    }
    @GetMapping
    public List<Registration> getAllRegistration(){
        return registrationRepository.findAll();
    }
    @PostMapping
    public Registration postRegistration(@RequestParam Long userId, @RequestParam Long eventId){
        Users user = userRepository.findById(userId).orElseThrow();
        Event event = eventRepository.findById(eventId).orElseThrow();

        Registration registration = new Registration(user, event);

        return registrationRepository.save(registration);
    }
}
