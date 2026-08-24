/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospitalsystemadministration;

/**
 *
 * @author Lesego Hanyane
 */
public enum PatientCategory {

    INPATIENT,
    OUTPATIENT,
    EMERGENCY;

    public String getLabel() {
        switch (this) {
            case INPATIENT:
                return "Inpatient";

            case OUTPATIENT:
                return "Outpatient";

            case EMERGENCY:
                return "Emergency";

            default:
                return name();
        }
    }
}