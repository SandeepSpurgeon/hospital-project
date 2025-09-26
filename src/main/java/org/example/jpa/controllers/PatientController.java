package org.example.jpa.controllers;

import org.example.jpa.services.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.logging.Logger;

@RestController
public class PatientController {

    private final PatientService patientService;
    private final Logger logger = Logger.getLogger(PatientController.class.getName());

    @Autowired
    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @GetMapping("/home")
    public void home() {
        logger.info("Inside: home");
        this.patientService.patientAndMedicalRecord();
        this.patientService.fetchPatientAndMedicalRecord();
        this.patientService.patientAndDoctor();
        this.patientService.fetchPatientAndDoctor();
        this.patientService.patientAndPrescription();
        this.patientService.fetchPatientAndPrescription();
        this.patientService.prescriptionAndMedicine();
        this.patientService.fetchPrescriptionAndMedicine();
        this.patientService.fetchPatientAllDetails();
    }
}
