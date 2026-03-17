package com.hospital.ds;

import com.hospital.model.Patient;

public class PatientMap {
    private int capacity;
    private int[] keys;
    private Patient[] values;

    public PatientMap(int capacity) {
        this.capacity = capacity;
        this.keys = new int[capacity];
        this.values = new Patient[capacity];
    }

    public void put(int id, Patient patient) {
        int index = hash(id);
        while (keys[index] != 0 && keys[index] != id) {
            index = (index + 1) % capacity;
        }
        keys[index] = id;
        values[index] = patient;
    }

    public Patient get(int id) {
        int index = hash(id);
        int start = index;
        while (keys[index] != 0) {
            if (keys[index] == id) return values[index];
            index = (index + 1) % capacity;
            if (index == start) break;
        }
        return null;
    }

    private int hash(int id) {
        return Math.abs(id) % capacity;
    }
}
