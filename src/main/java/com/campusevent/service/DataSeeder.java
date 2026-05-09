package com.campusevent.service;

import com.campusevent.model.Event;
import com.campusevent.model.SubEvent;
import com.campusevent.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private EventRepository eventRepository;

    @Override
    public void run(String... args) throws Exception {
        if (eventRepository.count() == 0) {
            Event pongal = new Event("pongal2026", "Pongal 2026", "Cultural", "JAN 14, 2026", "/pongal_photo.png", "The harvest festival is in full swing at the Main Quad. Join us for traditional games, music, and the ceremonial boiling of Pongal rice.", null);
            Event techsymposium = new Event("techsymposium", "National Tech Symposium", "Academic", "FEB 20, 2026", "/seminar_photo.png", "Annual technology symposium featuring paper presentations, project expos, and guest lectures from industry experts.", null);
            Event reactworkshop = new Event("reactworkshop", "React Native Workshop", "Workshops", "MAR 05, 2026", "/workshop_photo.png", "A hands-on workshop covering the fundamentals of building cross-platform mobile apps with React Native.", null);

            SubEvent p1 = new SubEvent("p1", "Traditional Folk Dance", "Jan 14, 10:00 AM", "Participate in the inter-department folk dance competition.", "/cultural_fest_photo.png", pongal);
            SubEvent p2 = new SubEvent("p2", "Rangoli Contest", "Jan 14, 08:00 AM", "Showcase your creativity in the grand Rangoli making contest.", "/meetup_photo.png", pongal);
            pongal.setSubEvents(Arrays.asList(p1, p2));

            SubEvent ts1 = new SubEvent("ts1", "Paper Presentation", "Feb 20, 10:00 AM", "Present your research papers to industry experts.", "/seminar_photo.png", techsymposium);
            SubEvent ts2 = new SubEvent("ts2", "Project Expo", "Feb 20, 01:00 PM", "Showcase your innovative projects to the campus.", "/workshop_photo.png", techsymposium);
            techsymposium.setSubEvents(Arrays.asList(ts1, ts2));

            SubEvent rw1 = new SubEvent("rw1", "UI Fundamentals", "Mar 05, 09:00 AM", "Learn to build responsive and beautiful layouts.", "/hackathon_photo.png", reactworkshop);
            SubEvent rw2 = new SubEvent("rw2", "State Management", "Mar 05, 02:00 PM", "Master Redux and Context API for large apps.", "/workshop_photo.png", reactworkshop);
            reactworkshop.setSubEvents(Arrays.asList(rw1, rw2));

            eventRepository.saveAll(Arrays.asList(pongal, techsymposium, reactworkshop));
            System.out.println("Seeded database with initial events!");
        }
    }
}
