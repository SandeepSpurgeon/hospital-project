package org.example.jpa.entities;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "prescription")
public class Prescription {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id")
    private Long id;

    @Column(name = "notes")
    private String notes;

    @OneToOne(mappedBy = "prescription")
    private Patient patient;

    @ManyToMany
    @JoinTable(name = "prescription_medicine", joinColumns = @JoinColumn(name = "prescription_id"),
                inverseJoinColumns = @JoinColumn(name = "medicine_id"))
    private List<Medicine> medicines;


    public Prescription() {
    }

    public Prescription(String notes) {
        this.notes = notes;
    }


    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public Long getId() {
        return id;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public List<Medicine> getMedicine() {
        return medicines;
    }

    public void setMedicine(List<Medicine> medicines) {
        if(this.medicines == null) {
            this.medicines = new ArrayList<>();
        }

        for(Medicine medicine: medicines) {
            medicine.setPrescriptions(List.of(this));
        }
        this.medicines.addAll(medicines);
    }


    @Override
    public String toString() {
        return "Prescription{" +
                "id=" + id +
                ", notes='" + notes + '\'' +
                '}';
    }
}
