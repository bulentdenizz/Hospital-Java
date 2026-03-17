package com.hospital.ds;

import com.hospital.model.Patient;

public class PatientStack {
    private Patient[] stack;
    private int top;
    private int capacity;

    public PatientStack(int capacity) {
        this.capacity = capacity;
        this.stack = new Patient[capacity];
        this.top = -1;
    }

    public void push(Patient patient) {
        if (top == capacity - 1) return;
        stack[++top] = patient;
    }

    public Patient pop() {
        if (isEmpty()) return null;
        return stack[top--];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public int size() {
        return top + 1;
    }
}
