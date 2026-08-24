/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.hospitalsystemadministration;

/**
 *
 * @author Lesego Hanyane
 */
import java.util.Scanner;

public class HospitalSystemAdministration {

    private static Scanner scanner =
            new Scanner(System.in);

    private static HospitalWard ward =
            new HospitalWard();

    private static PatientManager manager =
            new PatientManager(ward);

    public static void main(String[] args) {

        System.out.println(
                "======================================"
        );

        System.out.println(
                "MEDICARE HOSPITAL PATIENT ADMISSION SYSTEM"
        );

        System.out.println(
                "======================================"
        );

        boolean running = true;

        while (running) {

            printMainMenu();

            int choice =
                    readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    patientManagementMenu();
                    break;

                case 2:
                    bedManagementMenu();
                    break;

                case 3:
                    reportsMenu();
                    break;

                case 0:
                    running = false;
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println(
                            "Invalid choice."
                    );
            }
        }

        scanner.close();
    }

    private static void printMainMenu() {

        System.out.println("\n--- MAIN MENU ---");

        System.out.println(
                "1. Patient Management"
        );

        System.out.println(
                "2. Bed Management"
        );

        System.out.println(
                "3. Reports"
        );

        System.out.println("0. Exit");
    }

    // PATIENT MANAGEMENT

    private static void patientManagementMenu() {

        boolean back = false;

        while (!back) {

            System.out.println(
                    "\n--- PATIENT MANAGEMENT ---"
            );

            System.out.println(
                    "1. Register New Patient"
            );

            System.out.println(
                    "2. Search Patient"
            );

            System.out.println(
                    "3. Update Patient"
            );

            System.out.println(
                    "4. Delete Patient"
            );

            System.out.println(
                    "5. Display All Patients"
            );

            System.out.println(
                    "0. Back"
            );

            int choice =
                    readInt("Enter choice: ");

            switch (choice) {

                case 1:
                    registerPatient();
                    break;

                case 2:
                    searchPatient();
                    break;

                case 3:
                    updatePatient();
                    break;

                case 4:
                    deletePatient();
                    break;

                case 5:
                    manager.displayAllPatients();
                    break;

                case 0:
                    back = true;
                    break;

                default:
                    System.out.println(
                            "Invalid choice."
                    );
            }
        }
    }

    private static void registerPatient() {

        try {

            System.out.print("Patient ID: ");
            String id =
                    scanner.nextLine().trim();

            System.out.print("First Name: ");
            String firstName =
                    scanner.nextLine().trim();

            System.out.print("Last Name: ");
            String lastName =
                    scanner.nextLine().trim();

            int age =
                    readInt("Age: ");

            System.out.print("Gender: ");
            String gender =
                    scanner.nextLine().trim();

            System.out.print(
                    "Medical Condition: "
            );

            String condition =
                    scanner.nextLine().trim();

            PatientCategory category =
                    readCategory();

            Patient patient;

            if (category ==
                    PatientCategory.INPATIENT) {

                patient =
                        new Inpatient(
                                id,
                                firstName,
                                lastName,
                                age,
                                gender,
                                condition,
                                "Ward 1"
                        );

            } else {

                patient =
                        new Patient(
                                id,
                                firstName,
                                lastName,
                                age,
                                gender,
                                condition,
                                category
                        );
            }

            manager.registerPatient(patient);

            System.out.println(
                    "Patient registered successfully."
            );

        } catch (
                PatientManager
                        .DuplicatePatientIdException e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }

    private static void searchPatient() {

        System.out.print(
                "Enter Patient ID: "
        );

        String id =
                scanner.nextLine().trim();

        try {

            Patient patient =
                    manager.searchPatient(id);

            System.out.println(
                    "\n--- PATIENT FOUND ---"
            );

            patient.displayDetails();

        } catch (
                PatientManager
                        .PatientNotFoundException e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }

    private static void updatePatient() {

        System.out.print(
                "Enter Patient ID: "
        );

        String id =
                scanner.nextLine().trim();

        try {

            Patient patient =
                    manager.searchPatient(id);

            System.out.print(
                    "New First Name: "
            );

            String firstName =
                    scanner.nextLine().trim();

            System.out.print(
                    "New Last Name: "
            );

            String lastName =
                    scanner.nextLine().trim();

            int age =
                    readInt("New Age: ");

            System.out.print(
                    "New Gender: "
            );

            String gender =
                    scanner.nextLine().trim();

            System.out.print(
                    "New Medical Condition: "
            );

            String condition =
                    scanner.nextLine().trim();

            manager.updatePatientDetails(
                    id,
                    firstName,
                    lastName,
                    age,
                    gender,
                    condition
            );

            System.out.println(
                    "Patient updated successfully."
            );

        } catch (
                PatientManager
                        .PatientNotFoundException e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }

    private static void deletePatient() {

        System.out.print(
                "Enter Patient ID: "
        );

        String id =
                scanner.nextLine().trim();

        try {

            manager.deletePatient(id);

            System.out.println(
                    "Patient deleted successfully."
            );

        } catch (
                PatientManager
                        .PatientNotFoundException e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }

    private static PatientCategory readCategory() {

        while (true) {

            System.out.println(
                    "1. Inpatient"
            );

            System.out.println(
                    "2. Outpatient"
            );

            System.out.println(
                    "3. Emergency"
            );

            int choice =
                    readInt("Choose category: ");

            switch (choice) {

                case 1:
                    return PatientCategory.INPATIENT;

                case 2:
                    return PatientCategory.OUTPATIENT;

                case 3:
                    return PatientCategory.EMERGENCY;

                default:
                    System.out.println(
                            "Invalid choice."
                    );
            }
        }
    }

    // BED MANAGEMENT

    private static void bedManagementMenu() {

        boolean back = false;

        while (!back) {

            System.out.println(
                    "\n--- BED MANAGEMENT ---"
            );

            System.out.println(
                    "1. Allocate Bed"
            );

            System.out.println(
                    "2. Release Bed"
            );

            System.out.println(
                    "3. Display Ward Layout"
            );

            System.out.println(
                    "4. Display Available Beds"
            );

            System.out.println(
                    "5. Display Occupied Beds"
            );

            System.out.println(
                    "0. Back"
            );

            int choice =
                    readInt("Enter choice: ");

            switch (choice) {

                case 1:
                    allocateBed();
                    break;

                case 2:
                    releaseBed();
                    break;

                case 3:
                    ward.displayLayout();
                    break;

                case 4:
                    ward.displayAvailableBeds();
                    break;

                case 5:
                    ward.displayOccupiedBeds();
                    break;

                case 0:
                    back = true;
                    break;

                default:
                    System.out.println(
                            "Invalid choice."
                    );
            }
        }
    }

    private static void allocateBed() {

        System.out.print(
                "Enter Patient ID: "
        );

        String id =
                scanner.nextLine().trim();

        try {

            String bed =
                    manager.allocateBed(id);

            System.out.println(
                    "Bed " + bed
                            + " allocated successfully."
            );

        } catch (Exception e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }

    private static void releaseBed() {

        System.out.print(
                "Enter Patient ID: "
        );

        String id =
                scanner.nextLine().trim();

        try {

            manager.releaseBed(id);

            System.out.println(
                    "Bed released successfully."
            );

        } catch (Exception e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }

    // REPORTS

    private static void reportsMenu() {

        boolean back = false;

        while (!back) {

            System.out.println(
                    "\n--- REPORTS ---"
            );

            System.out.println(
                    "1. Patient Report"
            );

            System.out.println(
                    "2. Bed Occupancy Report"
            );

            System.out.println(
                    "3. Sort by Surname"
            );

            System.out.println(
                    "4. Sort by Patient ID"
            );

            System.out.println(
                    "0. Back"
            );

            int choice =
                    readInt("Enter choice: ");

            switch (choice) {

                case 1:
                    manager.printPatientReport();
                    break;

                case 2:
                    manager.printBedOccupancyReport();
                    break;

                case 3:
                    manager.sortAndDisplayBySurname();
                    break;

                case 4:
                    manager.sortAndDisplayById();
                    break;

                case 0:
                    back = true;
                    break;

                default:
                    System.out.println(
                            "Invalid choice."
                    );
            }
        }
    }

    // INPUT METHOD

    private static int readInt(String message) {

        while (true) {

            try {

                System.out.print(message);

                String input =
                        scanner.nextLine().trim();

                return Integer.parseInt(input);

            } catch (NumberFormatException e) {

                System.out.println(
                        "Please enter a valid number."
                );
            }
        }
    }
}