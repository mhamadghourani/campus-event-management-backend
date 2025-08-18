package com.moe.campus_event_management.Controller;

import com.moe.campus_event_management.entity.Event;
import com.moe.campus_event_management.entity.Role;
import com.moe.campus_event_management.repository.EventRepository;
import com.moe.campus_event_management.security.JwtUtil;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/events")
public class EventController {
    private final EventRepository eventRepository;

    public EventController(EventRepository eventRepository){
        this.eventRepository = eventRepository;
    }

    @GetMapping
    public List<Event> getAllEvents(){
        return eventRepository.findAll();
    }
    @GetMapping("/{id}")
    public Optional<Event> getEvent(@PathVariable Long id){
        return eventRepository.findById(id);
    }
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PostMapping("/create")
    public String createEvent(@RequestHeader("Authorization") String token, @RequestBody Event event) {
        token = token.replace("Bearer ", "");
        Role role = JwtUtil.extractRole(token);

        if (role != Role.ROLE_ADMIN) {
            return "Only ADMIN can create events!";
        }
        eventRepository.save(event);
        return "Event created: " + event.getTitle();
    }
}
