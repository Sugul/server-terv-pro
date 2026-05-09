package com.campusevent.service;

import com.campusevent.model.Event;
import com.campusevent.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EventService {

    @Autowired
    private EventRepository eventRepository;

    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    public Optional<Event> getEventById(String id) {
        return eventRepository.findById(id);
    }
    
    public Event createEvent(Event event) {
        if (event.getSubEvents() != null) {
            event.getSubEvents().forEach(subEvent -> subEvent.setEvent(event));
        }
        return eventRepository.save(event);
    }
}
