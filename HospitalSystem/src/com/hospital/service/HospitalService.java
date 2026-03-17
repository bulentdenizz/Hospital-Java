package com.hospital.service;

import com.hospital.ds.PatientLinkedList;
import com.hospital.ds.PatientMap;
import com.hospital.ds.PatientQueue;
import com.hospital.ds.PatientStack;
import com.hospital.model.Patient;

public class HospitalService {
    private PatientLinkedList masterList;
    private PatientStack emergencyStack;
    private PatientQueue normalQueue;
    private PatientMap searchMap;

    public HospitalService(int capacity) {
        this.masterList = new PatientLinkedList();
        this.emergencyStack = new PatientStack(capacity);
        this.normalQueue = new PatientQueue(capacity);
        this.searchMap = new PatientMap(capacity * 2);
    }

    public void registerPatient(int id, String name, boolean isEmergency) {
        Patient patient = new Patient(id, name, isEmergency);
        masterList.add(patient);
        searchMap.put(id, patient);
        
        if (isEmergency) {
            emergencyStack.push(patient);
        } else {
            normalQueue.enqueue(patient);
        }
    }

    public Patient searchPatient(int id) {
        return searchMap.get(id);
    }

    public Patient processEmergency() {
        return emergencyStack.pop();
    }

    public Patient processNormal() {
        return normalQueue.dequeue();
    }

    public PatientLinkedList getMasterList() {
        return masterList;
    }

    public boolean hasEmergencyPatients() {
        return !emergencyStack.isEmpty();
    }

    public boolean hasNormalPatients() {
        return !normalQueue.isEmpty();
    }
}
