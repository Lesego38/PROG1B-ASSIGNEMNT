/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospitalsystemadministration;

/**
 *
 * @author Lesego Hanyane
 */
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class PatientManager {

    private List<Patient> patients;
    private HospitalWard ward;

    public PatientManager(HospitalWard ward) {

        patients = new ArrayList<>();
        this.ward = ward;
    }

    // Register patient

    public void registerPatient(Patient patient)
            throws DuplicatePatientIdException {

        if (findPatientIndex(patient.getPatientId()) != -1) {

            throw new DuplicatePatientIdException(
                    "Patient ID already exists."
            );
        }

        patients.add(patient);
    }

    // Search patient

    public Patient searchPatient(String patientId)
            throws PatientNotFoundException {

        int index = findPatientIndex(patientId);

        if (index == -1) {

            throw new PatientNotFoundException(
                    "Patient not found."
            );
        }

        return patients.get(index);
    }

    // Update patient

    public void updatePatientDetails(
            String patientId,
            String firstName,
            String lastName,
            int age,
            String gender,
            String medicalCondition)
            throws PatientNotFoundException {

        Patient patient = searchPatient(patientId);

        patient.setFirstName(firstName);
        patient.setLastName(lastName);
        patient.setAge(age);
        patient.setGender(gender);
        patient.setMedicalCondition(medicalCondition);
    }

    // Delete patient

    public void deletePatient(String patientId)
            throws PatientNotFoundException {

        Patient patient = searchPatient(patientId);

        if (patient instanceof Inpatient) {

            Inpatient inpatient =
                    (Inpatient) patient;

            if (inpatient.hasBedAllocated()) {

                try {

                    ward.releaseBed(
                            inpatient.getBedNumber()
                    );

                } catch (Exception e) {
                    // Continue deleting patient
                }
            }
        }

        patients.remove(patient);
    }

    // Display all patients

    public void displayAllPatients() {

        System.out.println(
                "\n--- All Registered Patients ---"
        );

        if (patients.isEmpty()) {

            System.out.println(
                    "No patients registered."
            );

            return;
        }

        for (Patient patient : patients) {

            System.out.println(
                    "--------------------------"
            );

            patient.displayDetails();
        }
    }

    private int findPatientIndex(String patientId) {

        for (int i = 0;
             i < patients.size();
             i++) {

            if (patients.get(i)
                    .getPatientId()
                    .equalsIgnoreCase(patientId)) {

                return i;
            }
        }

        return -1;
    }

    public List<Patient> getPatients() {
        return patients;
    }

    // Allocate bed

    public String allocateBed(String patientId)
            throws PatientNotFoundException,
            HospitalWard.BedNotAvailableException {

        Patient patient =
                searchPatient(patientId);

        if (!(patient instanceof Inpatient)) {

            throw new IllegalArgumentException(
                    "Only inpatients can receive a bed."
            );
        }

        Inpatient inpatient =
                (Inpatient) patient;

        if (inpatient.hasBedAllocated()) {

            throw new HospitalWard
                    .BedNotAvailableException(
                    "Patient already has a bed."
            );
        }

        String bedNumber =
                ward.allocateFirstAvailableBed(
                        patientId
                );

        inpatient.setBedNumber(bedNumber);

        return bedNumber;
    }

    // Release bed

    public void releaseBed(String patientId)
            throws PatientNotFoundException,
            HospitalWard.InvalidBedException,
            HospitalWard.BedNotAvailableException {

        Patient patient =
                searchPatient(patientId);

        if (!(patient instanceof Inpatient)) {

            throw new IllegalArgumentException(
                    "Only inpatients can have beds."
            );
        }

        Inpatient inpatient =
                (Inpatient) patient;

        if (!inpatient.hasBedAllocated()) {

            throw new HospitalWard
                    .BedNotAvailableException(
                    "Patient does not have a bed."
            );
        }

        ward.releaseBed(
                inpatient.getBedNumber()
        );

        inpatient.setBedNumber(null);
    }

    // Reports

    public void printPatientReport() {
        displayAllPatients();
    }

    public void printBedOccupancyReport() {

        System.out.println(
                "\n--- Bed Occupancy Report ---"
        );

        System.out.println(
                "Registered patients: "
                        + patients.size()
        );

        System.out.println(
                "Occupied beds: "
                        + ward.getOccupiedBedCount()
                        + " / "
                        + HospitalWard.TOTAL_BEDS
        );

        System.out.println(
                "Available beds: "
                        + ward.getAvailableBedCount()
        );

        System.out.printf(
                "Occupancy: %.1f%%%n",
                ward.getOccupancyPercentage()
        );
    }

    // Sort by surname

    public void sortAndDisplayBySurname() {

        List<Patient> sorted =
                new ArrayList<>(patients);

        sorted.sort(
                Comparator.comparing(
                        Patient::getLastName,
                        String.CASE_INSENSITIVE_ORDER
                )
        );

        System.out.println(
                "\n--- Patients Sorted by Surname ---"
        );

        for (Patient patient : sorted) {

            System.out.println(
                    patient.getLastName()
                            + ", "
                            + patient.getFirstName()
                            + " ("
                            + patient.getPatientId()
                            + ")"
            );
        }
    }

    // Sort by patient ID

    public void sortAndDisplayById() {

        List<Patient> sorted =
                new ArrayList<>(patients);

        sorted.sort(
                Comparator.comparing(
                        Patient::getPatientId,
                        String.CASE_INSENSITIVE_ORDER
                )
        );

        System.out.println(
                "\n--- Patients Sorted by ID ---"
        );

        for (Patient patient : sorted) {

            System.out.println(
                    patient.getPatientId()
                            + " - "
                            + patient.getFirstName()
                            + " "
                            + patient.getLastName()
            );
        }
    }

    // Exceptions

    public static class DuplicatePatientIdException
            extends Exception {

        public DuplicatePatientIdException(
                String message) {

            super(message);
        }
    }

    public static class PatientNotFoundException
            extends Exception {

        public PatientNotFoundException(
                String message) {

            super(message);
        }
    }
}