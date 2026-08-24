/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.hospitalsystemadministration;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class HospitalSystemTest {

    private HospitalWard ward;
    private PatientManager manager;

    @BeforeEach
    public void setUp() {

        ward = new HospitalWard();
        manager = new PatientManager(ward);
    }

    // Test registering a patient

    @Test
    public void testRegisterPatient() throws Exception {

        Patient patient = new Patient(
                "P001",
                "John",
                "Doe",
                45,
                "Male",
                "Flu",
                PatientCategory.OUTPATIENT
        );

        manager.registerPatient(patient);

        assertEquals(
                1,
                manager.getPatients().size()
        );

        Patient foundPatient =
                manager.searchPatient("P001");

        assertEquals(
                "P001",
                foundPatient.getPatientId()
        );
    }

    // Test duplicate patient ID

    @Test
    public void testDuplicatePatientId() throws Exception {

        Patient patient1 = new Patient(
                "P001",
                "John",
                "Doe",
                45,
                "Male",
                "Flu",
                PatientCategory.OUTPATIENT
        );

        manager.registerPatient(patient1);

        Patient patient2 = new Patient(
                "P001",
                "Jane",
                "Smith",
                30,
                "Female",
                "Cold",
                PatientCategory.EMERGENCY
        );

        assertThrows(
                PatientManager.DuplicatePatientIdException.class,
                () -> manager.registerPatient(patient2)
        );

        assertEquals(
                1,
                manager.getPatients().size()
        );
    }

    // Test searching for a patient

    @Test
    public void testSearchPatient() throws Exception {

        Patient patient = new Patient(
                "P001",
                "John",
                "Doe",
                45,
                "Male",
                "Flu",
                PatientCategory.OUTPATIENT
        );

        manager.registerPatient(patient);

        Patient foundPatient =
                manager.searchPatient("P001");

        assertEquals(
                "Doe",
                foundPatient.getLastName()
        );
    }

    // Test searching for a patient that does not exist

    @Test
    public void testPatientNotFound() {

        assertThrows(
                PatientManager.PatientNotFoundException.class,
                () -> manager.searchPatient("P999")
        );
    }

    // Test updating patient details

    @Test
    public void testUpdatePatient() throws Exception {

        Patient patient = new Patient(
                "P001",
                "John",
                "Doe",
                45,
                "Male",
                "Flu",
                PatientCategory.OUTPATIENT
        );

        manager.registerPatient(patient);

        manager.updatePatientDetails(
                "P001",
                "Johnny",
                "Doe",
                46,
                "Male",
                "Recovering"
        );

        Patient updatedPatient =
                manager.searchPatient("P001");

        assertEquals(
                "Johnny",
                updatedPatient.getFirstName()
        );

        assertEquals(
                46,
                updatedPatient.getAge()
        );

        assertEquals(
                "Recovering",
                updatedPatient.getMedicalCondition()
        );
    }

    // Test deleting a patient

    @Test
    public void testDeletePatient() throws Exception {

        Patient patient = new Patient(
                "P001",
                "John",
                "Doe",
                45,
                "Male",
                "Flu",
                PatientCategory.OUTPATIENT
        );

        manager.registerPatient(patient);

        manager.deletePatient("P001");

        assertEquals(
                0,
                manager.getPatients().size()
        );

        assertThrows(
                PatientManager.PatientNotFoundException.class,
                () -> manager.searchPatient("P001")
        );
    }

    // Test allocating a bed to an inpatient

    @Test
    public void testAllocateBed() throws Exception {

        Inpatient patient = new Inpatient(
                "P001",
                "John",
                "Doe",
                45,
                "Male",
                "Flu",
                "Ward 1"
        );

        manager.registerPatient(patient);

        String bed =
                manager.allocateBed("P001");

        assertNotNull(bed);

        Inpatient inpatient =
                (Inpatient) manager.searchPatient("P001");

        assertEquals(
                bed,
                inpatient.getBedNumber()
        );

        assertEquals(
                19,
                ward.getAvailableBedCount()
        );
    }

    // Test releasing a bed

    @Test
    public void testReleaseBed() throws Exception {

        Inpatient patient = new Inpatient(
                "P001",
                "John",
                "Doe",
                45,
                "Male",
                "Flu",
                "Ward 1"
        );

        manager.registerPatient(patient);

        manager.allocateBed("P001");

        manager.releaseBed("P001");

        Inpatient inpatient =
                (Inpatient) manager.searchPatient("P001");

        assertFalse(
                inpatient.hasBedAllocated()
        );

        assertEquals(
                20,
                ward.getAvailableBedCount()
        );
    }

    // Test preventing allocation of an occupied bed

    @Test
    public void testOccupiedBed() throws Exception {

        ward.allocateBed(
                "B01",
                "P001"
        );

        assertThrows(
                HospitalWard.BedNotAvailableException.class,
                () -> ward.allocateBed(
                        "B01",
                        "P002"
                )
        );
    }

    // Test when all beds are occupied

    @Test
    public void testWardIsFull() throws Exception {

        for (int i = 1; i <= 20; i++) {

            ward.allocateFirstAvailableBed(
                    "P" + i
            );
        }

        assertTrue(
                ward.isFull()
        );

        assertThrows(
                HospitalWard.BedNotAvailableException.class,
                () -> ward.allocateFirstAvailableBed("P21")
        );
    }

    // Test sorting patients by surname

    @Test
    public void testSortBySurname() throws Exception {

        manager.registerPatient(
                new Patient(
                        "P003",
                        "Zack",
                        "Zulu",
                        20,
                        "Male",
                        "None",
                        PatientCategory.OUTPATIENT
                )
        );

        manager.registerPatient(
                new Patient(
                        "P001",
                        "Amy",
                        "Adams",
                        22,
                        "Female",
                        "None",
                        PatientCategory.OUTPATIENT
                )
        );

        manager.registerPatient(
                new Patient(
                        "P002",
                        "Mike",
                        "Mango",
                        25,
                        "Male",
                        "None",
                        PatientCategory.EMERGENCY
                )
        );

        List<Patient> patients =
                new ArrayList<>(
                        manager.getPatients()
                );

        patients.sort(
                Comparator.comparing(
                        Patient::getLastName
                )
        );

        assertEquals(
                "Adams",
                patients.get(0).getLastName()
        );

        assertEquals(
                "Zulu",
                patients.get(2).getLastName()
        );
    }

    // Test sorting patients by Patient ID

    @Test
    public void testSortByPatientId() throws Exception {

        manager.registerPatient(
                new Patient(
                        "P003",
                        "Zack",
                        "Zulu",
                        20,
                        "Male",
                        "None",
                        PatientCategory.OUTPATIENT
                )
        );

        manager.registerPatient(
                new Patient(
                        "P001",
                        "Amy",
                        "Adams",
                        22,
                        "Female",
                        "None",
                        PatientCategory.OUTPATIENT
                )
        );

        manager.registerPatient(
                new Patient(
                        "P002",
                        "Mike",
                        "Mango",
                        25,
                        "Male",
                        "None",
                        PatientCategory.EMERGENCY
                )
        );

        List<Patient> patients =
                new ArrayList<>(
                        manager.getPatients()
                );

        patients.sort(
                Comparator.comparing(
                        Patient::getPatientId
                )
        );

        assertEquals(
                "P001",
                patients.get(0).getPatientId()
        );

        assertEquals(
                "P003",
                patients.get(2).getPatientId()
        );
    }
}