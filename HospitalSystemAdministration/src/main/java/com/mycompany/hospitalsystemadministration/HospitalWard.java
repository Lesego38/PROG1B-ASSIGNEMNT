/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospitalsystemadministration;

/**
 *
 * @author Lesego Hanyane
 */
public class HospitalWard {

    public static final int ROWS = 4;
    public static final int COLS = 5;
    public static final int TOTAL_BEDS = ROWS * COLS;

    private String[][] beds;

    public HospitalWard() {

        beds = new String[ROWS][COLS];

        for (int row = 0; row < ROWS; row++) {

            for (int col = 0; col < COLS; col++) {
                beds[row][col] = null;
            }
        }
    }

    private int[] toRowCol(String bedNumber)
            throws InvalidBedException {

        if (bedNumber == null ||
                !bedNumber.matches("(?i)B\\d{2}")) {

            throw new InvalidBedException(
                    "Invalid bed number. Use B01 to B20."
            );
        }

        int number =
                Integer.parseInt(bedNumber.substring(1));

        if (number < 1 || number > TOTAL_BEDS) {

            throw new InvalidBedException(
                    "Bed number must be between B01 and B20."
            );
        }

        int row = (number - 1) / COLS;
        int col = (number - 1) % COLS;

        return new int[]{row, col};
    }

    private String toBedNumber(int row, int col) {

        int number = row * COLS + col + 1;

        return String.format("B%02d", number);
    }

    public void allocateBed(String bedNumber,
                            String patientId)
            throws InvalidBedException,
            BedNotAvailableException {

        int[] position = toRowCol(bedNumber);

        int row = position[0];
        int col = position[1];

        if (beds[row][col] != null) {

            throw new BedNotAvailableException(
                    "Bed " + bedNumber + " is already occupied."
            );
        }

        beds[row][col] = patientId;
    }

    public String allocateFirstAvailableBed(String patientId)
            throws BedNotAvailableException {

        for (int row = 0; row < ROWS; row++) {

            for (int col = 0; col < COLS; col++) {

                if (beds[row][col] == null) {

                    beds[row][col] = patientId;

                    return toBedNumber(row, col);
                }
            }
        }

        throw new BedNotAvailableException(
                "No beds are available."
        );
    }

    public void releaseBed(String bedNumber)
            throws InvalidBedException,
            BedNotAvailableException {

        int[] position = toRowCol(bedNumber);

        int row = position[0];
        int col = position[1];

        if (beds[row][col] == null) {

            throw new BedNotAvailableException(
                    "This bed is already empty."
            );
        }

        beds[row][col] = null;
    }

    public String getOccupant(String bedNumber)
            throws InvalidBedException {

        int[] position = toRowCol(bedNumber);

        return beds[position[0]][position[1]];
    }

    public int getAvailableBedCount() {

        int count = 0;

        for (int row = 0; row < ROWS; row++) {

            for (int col = 0; col < COLS; col++) {

                if (beds[row][col] == null) {
                    count++;
                }
            }
        }

        return count;
    }

    public int getOccupiedBedCount() {

        return TOTAL_BEDS - getAvailableBedCount();
    }

    public boolean isFull() {

        return getAvailableBedCount() == 0;
    }

    public double getOccupancyPercentage() {

        return (getOccupiedBedCount() * 100.0)
                / TOTAL_BEDS;
    }

    public void displayLayout() {

        System.out.println("\n--- Ward Layout ---");

        for (int row = 0; row < ROWS; row++) {

            for (int col = 0; col < COLS; col++) {

                String bedNumber =
                        toBedNumber(row, col);

                if (beds[row][col] == null) {
                    System.out.print(
                            "[" + bedNumber + "] "
                    );
                } else {
                    System.out.print(
                            "[" + bedNumber + "*] "
                    );
                }
            }

            System.out.println();
        }
    }

    public void displayAvailableBeds() {

        System.out.println("\n--- Available Beds ---");

        boolean available = false;

        for (int row = 0; row < ROWS; row++) {

            for (int col = 0; col < COLS; col++) {

                if (beds[row][col] == null) {

                    System.out.println(
                            toBedNumber(row, col)
                    );

                    available = true;
                }
            }
        }

        if (!available) {
            System.out.println("No beds available.");
        }
    }

    public void displayOccupiedBeds() {

        System.out.println("\n--- Occupied Beds ---");

        boolean occupied = false;

        for (int row = 0; row < ROWS; row++) {

            for (int col = 0; col < COLS; col++) {

                if (beds[row][col] != null) {

                    System.out.println(
                            toBedNumber(row, col)
                                    + " -> Patient ID: "
                                    + beds[row][col]
                    );

                    occupied = true;
                }
            }
        }

        if (!occupied) {
            System.out.println("No occupied beds.");
        }
    }

    public static class InvalidBedException
            extends Exception {

        public InvalidBedException(String message) {
            super(message);
        }
    }

    public static class BedNotAvailableException
            extends Exception {

        public BedNotAvailableException(String message) {
            super(message);
        }
    }
}