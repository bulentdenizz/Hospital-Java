package com.hospital.ds;

import com.hospital.model.Patient;

public class PatientNode {
    public Patient patient;
    public PatientNode next;

    public PatientNode(Patient patient) {
        this.patient = patient;
        this.next = null;
    }
}
