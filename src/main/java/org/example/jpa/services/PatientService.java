package org.example.jpa.services;

import jakarta.transaction.TransactionScoped;
import org.example.jpa.controllers.PatientController;
import org.example.jpa.entities.*;
import org.example.jpa.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.logging.Logger;

@Service
public class PatientService {

    private final PatientRepository patientRepository;
    private final MedicalRecordRepository medicalRecordRepository;
    private final DoctorRepository doctorRepository;
    private final PrescriptionRepository prescriptionRepository;
    private final MedicineRepository  medicineRepository;

    private final Logger logger = Logger.getLogger(PatientService.class.getName());

    @Autowired
    public PatientService(PatientRepository patientRepository, MedicalRecordRepository medicalRecordRepository, DoctorRepository doctorRepository, PrescriptionRepository prescriptionRepository, MedicineRepository medicineRepository) {
        this.patientRepository = patientRepository;
        this.medicalRecordRepository = medicalRecordRepository;
        this.doctorRepository = doctorRepository;
        this.prescriptionRepository = prescriptionRepository;
        this.medicineRepository = medicineRepository;
    }

    @Transactional
    public void patientAndMedicalRecord() {
        logger.info("Inside: patientAndMedicalRecord");
        var patient = new Patient("John");
        var patient1 = new Patient("Alice");

        var medicalRecord = new MedicalRecord("Flu");
        var medicalRecord1 = new MedicalRecord("Asthma");

        patient.setMedicalRecord(medicalRecord);
        patient1.setMedicalRecord(medicalRecord1);

        this.medicalRecordRepository.saveAll(List.of(medicalRecord, medicalRecord1));
        this.patientRepository.saveAll(List.of(patient, patient1));
    }

    @Transactional(readOnly = true)
    public void fetchPatientAndMedicalRecord() {
        logger.info("Inside: fetchPatientAndMedicalRecord");
        var patient = this.patientRepository.findById(1L).get();
        System.out.println("Patient: " + patient);
        System.out.println("Medical Record: " + patient.getMedicalRecord());

        var medicalRecord = this.medicalRecordRepository.findById(1L).get();
        System.out.println("Medical Record: " + medicalRecord);
        System.out.println("Patient: " + medicalRecord.getPatient());
    }

    @Transactional
    public void patientAndDoctor() {
        logger.info("Inside: patientAndDoctor");

        var doctor = new Doctor("Alex");
        var doctor1 = new Doctor("Alyne");

        this.doctorRepository.saveAll(List.of(doctor, doctor1));
        Patient patient = this.patientRepository.findById(1L).get();
        patient.setDoctor(doctor);
        Patient patient1 = this.patientRepository.findById(2L).get();
        patient1.setDoctor(doctor1);

        Patient patient2 = new Patient("Joe");
        patient2.setDoctor(doctor);
        this.patientRepository.save(patient2);
//        this.patientRepository.saveAll(List.of(patient, patient1, patient2));
    }

    @Transactional(readOnly = true)
    public void fetchPatientAndDoctor() {
        logger.info("Inside: fetchPatientAndDoctor");

        Patient patient = this.patientRepository.findById(1L).get();
        System.out.println("Patient: " + patient);
        System.out.println("Doctor: " + patient.getDoctor());
//        System.out.println("Medical Record: " + patient.getMedicalRecord());

        Doctor doctor = this.doctorRepository.findById(1L).get();
        System.out.println("Doctor: " + doctor);
        System.out.println("Patients: " + doctor.getPatients());
    }

    @Transactional
    public void patientAndPrescription() {
        logger.info("Inside: patientAndPrescription");

        Prescription  prescription = new Prescription("Flu Prescription");
        Prescription prescription1 = new Prescription("Pain Relief Prescription");

        this.prescriptionRepository.saveAll(List.of(prescription, prescription1));
        Patient patient = this.patientRepository.findById(1L).get();
        patient.setPrescription(prescription);

        Patient patient1 = this.patientRepository.findById(2L).get();
        patient1.setPrescription(prescription1);

        this.patientRepository.saveAll(List.of(patient, patient1));
    }

    @Transactional(readOnly = true)
    public void fetchPatientAndPrescription() {
        logger.info("Inside: fetchPatientAndPrescription");

        Patient patient = this.patientRepository.findById(1L).get();
        System.out.println("Patient: " + patient);
        System.out.println("Prescription: " + patient.getPrescription());

        Prescription prescription = this.prescriptionRepository.findById(1L).get();
        System.out.println("Prescription: " + prescription);
        System.out.println("Patient: " + prescription.getPatient());
    }

    @Transactional
    public void prescriptionAndMedicine() {
        logger.info("Inside: PrescriptionAndMedicine");
        var para = new Medicine("Paracetamol");
        var ibu = new Medicine("Ibuprofen");
        var amox = new Medicine("Amoxillyn");

        this.medicineRepository.saveAll(List.of(para, ibu, amox));

        Prescription prescription = this.prescriptionRepository.findById(1L).get();
        prescription.setMedicine(List.of(para, amox));

        Prescription prescription1 = this.prescriptionRepository.findById(2L).get();
        prescription1.setMedicine(List.of(para, ibu));

        this.prescriptionRepository.saveAll(List.of(prescription, prescription1));
    }

    @Transactional(readOnly = true)
    public void fetchPrescriptionAndMedicine() {
        logger.info("Inside: fetchPatientAndMedicine");

        Prescription prescription = this.prescriptionRepository.findById(1L).get();
        System.out.println("Prescription: " + prescription);
        System.out.println("Medicine: " + prescription.getMedicine());

        Medicine medicine = this.medicineRepository.findById(1L).get();
        System.out.println("Medicine: " + medicine);
        System.out.println("Prescription: " + medicine.getPrescriptions());
    }

    @Transactional(readOnly = true)
    public void fetchPatientAllDetails() {
        logger.info("Inside: fetchPatientAllDetails");
        Patient patient = this.patientRepository.findById(1L).get();

        System.out.println("Patient: " + patient);
        System.out.println("Doctor: " + patient.getDoctor());
        System.out.println("Prescription: " + patient.getPrescription());
        System.out.println("Medicines: " + patient.getPrescription().getMedicine());

    }
}
