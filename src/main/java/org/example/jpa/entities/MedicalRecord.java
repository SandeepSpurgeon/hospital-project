package org.example.jpa.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "medical_record")
public class MedicalRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id")
    private Long id;

    @Column(name = "diagnosis")
    private String diagnosis;

    @OneToOne(mappedBy = "medicalRecord")
    private Patient patient;


    public MedicalRecord() {
    }

    public MedicalRecord(String diagnosis) {
        this.diagnosis = diagnosis;
    }


    public Long getId() {
        return id;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }


    @Override
    public String toString() {
        return "MedicalRecord{" +
                "id=" + id +
                ", diagnosis='" + diagnosis + '\'' +
                '}';
    }
}
