/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospitalsystemadministration;

/**
 *
 * @author Lesego Hanyane
 */
public class Inpatient extends Patient {

    private String wardNumber;
    private String bedNumber;

    public Inpatient(String patientId,
                     String firstName,
                     String lastName,
                     int age,
                     String gender,
                     String medicalCondition,
                     String wardNumber) {

        super(patientId,
                firstName,
                lastName,
                age,
                gender,
                medicalCondition,
                PatientCategory.INPATIENT);

        this.wardNumber = wardNumber;
        this.bedNumber = null;
    }

    public String getWardNumber() {
        return wardNumber;
    }

    public void setWardNumber(String wardNumber) {
        this.wardNumber = wardNumber;
    }

    public String getBedNumber() {
        return bedNumber;
    }

    public void setBedNumber(String bedNumber) {
        this.bedNumber = bedNumber;
    }

    public boolean hasBedAllocated() {
        return bedNumber != null;
    }

    @Override
    public void displayDetails() {
        System.out.println(toString());
    }

    @Override
    public String toString() {

        String bed;

        if (bedNumber == null) {
            bed = "Not allocated";
        } else {
            bed = bedNumber;
        }

        return baseDetails()
                + "\nWard Number: " + wardNumber
                + "\nBed Number: " + bed;
    }
}