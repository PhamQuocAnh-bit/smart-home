package com.quocanh.smart_house.model;


import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;

@Entity
public class DoorState {
    @Id
    private Long id = 1L;
    @Enumerated(EnumType.STRING)
    private Mode mode = Mode.Lock;

    private int failCount = 0 ;

    public enum Mode {Lock , Unlock}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getFailCount() {
        return failCount;
    }

    public void setFailCount(int failCount) {
        this.failCount = failCount;
    }

    public Mode getMode() {
        return mode;
    }

    public void setMode(Mode mode) {
        this.mode = mode;
    }
}
