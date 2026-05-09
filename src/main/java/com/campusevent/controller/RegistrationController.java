package com.campusevent.controller;

import com.campusevent.model.Registration;
import com.campusevent.repository.RegistrationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/registrations")
@CrossOrigin(origins = "*") // Update for production
public class RegistrationController {

    @Autowired
    private RegistrationRepository registrationRepository;

    @PostMapping
    public ResponseEntity<Registration> createRegistration(@RequestBody Registration registration) {
        return ResponseEntity.ok(registrationRepository.save(registration));
    }

    @GetMapping
    public ResponseEntity<List<Map<String, Object>>> getAllRegistrations() {
        List<Registration> registrations = registrationRepository.findAll();
        return ResponseEntity.ok(convertToDtoList(registrations));
    }

    @GetMapping("/history")
    public ResponseEntity<List<Map<String, Object>>> getHistory(@RequestParam(required = false) String email, 
                                                                @RequestParam(required = false) String regNo) {
        List<Registration> registrations;
        if (email != null) {
            registrations = registrationRepository.findByEmail(email);
        } else if (regNo != null) {
            registrations = registrationRepository.findByRegNo(regNo);
        } else {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(convertToDtoList(registrations));
    }

    private List<Map<String, Object>> convertToDtoList(List<Registration> registrations) {
        List<Map<String, Object>> response = new ArrayList<>();
        for (Registration reg : registrations) {
            Map<String, Object> map = new HashMap<>();
            map.put("id", reg.getId());
            map.put("name", reg.getName());
            map.put("regNo", reg.getRegNo());
            map.put("email", reg.getEmail());
            map.put("phone", reg.getPhone());
            map.put("status", reg.getStatus());
            
            if (reg.getSubEvent() != null) {
                Map<String, Object> subEventMap = new HashMap<>();
                subEventMap.put("id", reg.getSubEvent().getId());
                subEventMap.put("title", reg.getSubEvent().getTitle());
                subEventMap.put("date", reg.getSubEvent().getDate());
                
                if (reg.getSubEvent().getEvent() != null) {
                    Map<String, Object> eventMap = new HashMap<>();
                    eventMap.put("id", reg.getSubEvent().getEvent().getId());
                    eventMap.put("category", reg.getSubEvent().getEvent().getCategory());
                    subEventMap.put("event", eventMap);
                }
                map.put("subEvent", subEventMap);
            }
            response.add(map);
        }
        return response;
    }
}
