package com.quocanh.smart_house.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDateTime;


@Entity
public class LightUsage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id ;
    private LocalDateTime timestamp ;
    private String action ;


    public LightUsage() {}
    public LightUsage(LocalDateTime now, String action) {
        this.timestamp = now ;
        this.action = action ;
    }
    public LightUsage(long id, LocalDateTime timestamp, String action) {
        this.id = id;
        this.timestamp = timestamp;
        this.action = action;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }
}
