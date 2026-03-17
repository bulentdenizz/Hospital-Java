package com.hospital.ds;

import com.hospital.model.Patient;

public class PatientQueue {
    private Patient[] queue;
    private int front, rear, size, capacity;

    public PatientQueue(int capacity) {
        this.capacity = capacity;
        this.queue = new Patient[capacity];
        this.front = 0;
        this.rear = -1;
        this.size = 0;
    }

    public void enqueue(Patient patient) {
        if (size == capacity) return;
        rear = (rear + 1) % capacity;
        queue[rear] = patient;
        size++;
    }

    public Patient dequeue() {
        if (isEmpty()) return null;
        Patient patient = queue[front];
        front = (front + 1) % capacity;
        size--;
        return patient;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }
}
