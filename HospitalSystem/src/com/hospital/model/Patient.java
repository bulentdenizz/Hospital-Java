package com.hospital.model;

public class Patient {
    private String name;
    private int id;
    private boolean emergency;

    public Patient(int id, String name, boolean emergency) {
        this.id = id;
        this.name = name;
        this.emergency = emergency;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean isEmergency() {
        return emergency;
    }

    public void setEmergency(boolean emergency) {
        this.emergency = emergency;
    }

    @Override
    public String toString() {
        return String.format("[%d] %s%s", id, name, emergency ? " (Emergency)" : "");
    }
}
