package models;

import datastructures.*;
import utils.*;

import java.sql.*;
import java.util.ArrayList;

public class Medication {
    private int code;           // Identifier for the medication (e.g., code or ID)
    private String name;        // Name of the medication
    private String brand;       // Brand of the medication
    private String description; // Description of the medication

    // Constructor
    public Medication(int code, String name, String brand, String description) {
        this.code = code;
        this.name = name;
        this.brand = brand;
        this.description = description;
    }

    // Getters and Setters
    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    // Method to check if the medication already exists by code
    public static boolean isMedicationExist(Connection conn, int code) {
        String query = "SELECT code FROM medications WHERE code = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, code);
            ResultSet rs = pstmt.executeQuery();
            return rs.next(); // If a matching record exists, return true
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Method to add a new medication to the database with check for existing medication
    public static String addMedication(Connection conn, Medication medication, ArrayList<Medication> medicationsList) {
        // تحقق من وجود الدواء في قاعدة البيانات
        if (isMedicationExist(conn, medication.getCode())) {
            return "The medication with code " + medication.getCode() + " already exists.";
        }

        // SQL query to insert the new medication
        String query = "INSERT INTO medications (code, name, brand, description) VALUES (?, ?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, medication.getCode());
            pstmt.setString(2, medication.getName());
            pstmt.setString(3, medication.getBrand());
            pstmt.setString(4, medication.getDescription());
            pstmt.executeUpdate();

            // Add the medication to the list after successful database insertion
            medicationsList.add(medication);

            return "Medication " + medication.getName() + " added to the database.";
        } catch (SQLException e) {
            e.printStackTrace();
            return "Error occurred while adding medication.";
        }
    }


    // Method to retrieve medication details by code
    public static Medication getMedication(ArrayList<Medication> medicationsList, int code) {
        for (Medication medication : medicationsList) {
            if (medication.getCode() == code) {
                return medication; // Return the medication if found
            }
        }
        return null; // Not found
    }

    // Method to delete a medication from the database
    public static String deleteMedication(Connection conn, ArrayList<Medication> medicationsList, int code) {
        // Search for the medication in the list
        Medication medicationToDelete = getMedication(medicationsList, code);

        if (medicationToDelete == null) {
            return "Medication not found in the list."; // Medication not found
        }

        // SQL query to delete the medication from the database
        String deleteQuery = "DELETE FROM medications WHERE code = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(deleteQuery)) {
            pstmt.setInt(1, code);
            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                // If the deletion was successful, remove the medication from the list
                medicationsList.remove(medicationToDelete);
                return "Medication with code " + code + " deleted from both database and list.";
            } else {
                return "Medication not found in the database.";
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return "Error occurred while deleting medication.";
        }
    }

    // Method to get all medications from the database
    public static ArrayList<Medication> getMedicationsFromDB(Connection conn) {
        ArrayList<Medication> medications = new ArrayList<>();
        String query = "SELECT code, name, brand, description FROM medication";

        try (PreparedStatement pstmt = conn.prepareStatement(query);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                int code = rs.getInt("code");
                String name = rs.getString("name");
                String brand = rs.getString("brand");
                String description = rs.getString("description");

                // Create a new Medication object from the result set
                Medication medication = new Medication(code, name, brand, description);
                medications.add(medication); // Add the medication to the list
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return medications;
    }

    @Override
    public String toString() {
        return "Medication [Code: " + code + ", Name: " + name + ", Brand: " + brand + ", Description: " + description + "]";

    }
}
