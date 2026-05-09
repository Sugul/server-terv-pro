package com.campusevent.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "sub_events")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SubEvent {

    @Id
    private String id;
    
    private String title;
    
    private String date;
    
    @Column(columnDefinition = "TEXT")
    private String description;
    
    private String imageUrl;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "event_id")
    @com.fasterxml.jackson.annotation.JsonIgnoreProperties("subEvents")
    private Event event;
}
