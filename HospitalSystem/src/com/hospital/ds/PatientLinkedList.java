package com.hospital.ds;

import com.hospital.model.Patient;

public class PatientLinkedList {
    private PatientNode head;

    public void add(Patient patient) {
        PatientNode newNode = new PatientNode(patient);
        if (head == null) {
            head = newNode;
        } else {
            PatientNode temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
    }

    public void remove(int id) {
        if (head == null) return;

        if (head.patient.getId() == id) {
            head = head.next;
            return;
        }

        PatientNode current = head;
        while (current.next != null && current.next.patient.getId() != id) {
            current = current.next;
        }

        if (current.next != null) {
            current.next = current.next.next;
        }
    }

    public PatientNode getHead() {
        return head;
    }

    public boolean isEmpty() {
        return head == null;
    }
}
