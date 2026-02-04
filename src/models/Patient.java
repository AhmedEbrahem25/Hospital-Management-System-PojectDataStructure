package models;

import utils.*;
import datastructures.*;

import java.sql.*;
import java.util.ArrayList;

public class Patient implements Comparable<Patient> {
    private int ssnId;                // Patient's Social Security Number (ssn_id)
    private String fullName;          // Full name of the patient
    private String address;           // Address of the patient
    private String phone;             // Contact number of the patient
    private String describeP;         // Description of the patient's condition
    private int age;
    private int pcp;                  // Primary Care Physician (linked to physicians)

    // Constructor
    public Patient(int ssnId, String fullName, String address, String phone, String describeP, int pcp, int age) {
        this.ssnId = ssnId;
        this.fullName = fullName;
        this.address = address;
        this.phone = phone;
        this.describeP = describeP;
        this.pcp = pcp;
        this.age = age;
    }

    public static BinarySearchTree retrieveSsnIdsFromDatabaseAndStoreInBst(Connection conn) {
        // Create a new Binary Search Tree (BST)
        BinarySearchTree bst = new BinarySearchTree();

        // Query to retrieve SSN IDs from the database
        String query = "SELECT ssn_id FROM patients";  // Assuming you have a table 'patients' with an 'ssn_id' column
        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(query)) {
            // Step 1: Retrieve SSN IDs and insert them into the BST
            while (rs.next()) {
                int ssnId = rs.getInt("ssn_id");
                // Step 2: Insert SSN ID into the BST
                bst.insert(ssnId);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return null;  // Return null in case of error
        }

        // Return the populated BST
        return bst;
    }

    public static boolean isSsnIdExist(BinarySearchTree bst, Patient patient) {
        // Search for the SSN ID in the BST
        return bst.search(patient.getSsnId());
    }

    // Method to add a new patient to the database and queue
    public static String addPatient(Connection conn, Patient patient, BinarySearchTree bst, ArrayList<Physician> physiciansList, Queue<Patient> patientQueue) {
        try {
            // Start transaction
            conn.setAutoCommit(false);

            // Check if the SSN ID exists in the BST
            if (isSsnIdExist(bst, patient)) {
                return "The ssn_id is already used.";
            }

            // Check if the physician_id (pcp) exists in the physicians list
            if (!isPhysicianExists(physiciansList, patient.getPcp())) {
                return "The specified physician_id (pcp) does not exist.";
            }

            // SQL query to insert the new patient
            String query = "INSERT INTO patients (ssn_id, full_name, address, phone, describe_p, pcp, age) VALUES (?, ?, ?, ?, ?, ?, ?)";
            try (PreparedStatement pstmt = conn.prepareStatement(query)) {
                pstmt.setInt(1, patient.getSsnId());
                pstmt.setString(2, patient.getFullName());
                pstmt.setString(3, patient.getAddress());
                pstmt.setString(4, patient.getPhone());
                pstmt.setString(5, patient.getDescribeP());
                pstmt.setInt(6, patient.getPcp());
                pstmt.setInt(7, patient.getAge());
                pstmt.executeUpdate();
            }
            patientQueue.reset();
            Queue<Patient>patientQueue1=Patient.getPatientsFromDB(conn);
           while (patientQueue1.getSize()!=0) {
                patientQueue.enqueue(patientQueue1.dequeue());
            }
            // Insert the new SSN ID into the BST
            bst.insert(patient.getSsnId());

            // Commit the transaction
            conn.commit();

            return "Patient " + patient.getFullName() + " added to the database and queue.";
        } catch (SQLException e) {
            e.printStackTrace();

            try {
                // Rollback the transaction in case of an error
                conn.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }

            return "Error occurred while adding patient.";
        } finally {
            try {
                // Restore the default auto-commit mode
                conn.setAutoCommit(true);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    // Method to update a patient's phone number in the database and Queue
    public static String updatePatientPhone(Connection conn, int ssnId, String newPhone, Queue<Patient> patientQueue) {
        try {
            // Start transaction
            conn.setAutoCommit(false);

            // Check if the patient exists in the queue
            Patient patientToUpdate = getPatient(patientQueue, ssnId);
            if (patientToUpdate == null) {
                return "Patient with SSN ID " + ssnId + " does not exist.";
            }

            // SQL query to update the phone number in the database
            String query = "UPDATE patients SET phone = ? WHERE ssn_id = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(query)) {
                pstmt.setString(1, newPhone);
                pstmt.setInt(2, ssnId);
                int rowsAffected = pstmt.executeUpdate();

                if (rowsAffected > 0) {
                    // Update the phone number in the patient object
                    patientToUpdate.setPhone(newPhone);

                    // Add the updated patient back to the queue
                    patientQueue.reset(patientQueue);
                    Queue<Patient> updatedPatientsQueue = getPatientsFromDB(conn);  // Fetch updated patients from DB

                    // Replace the old queue with the new one
                    patientQueue = updatedPatientsQueue;
                    conn.commit(); // Commit the transaction if successful

                    return "Phone number updated successfully for patient with SSN ID " + ssnId + ".";
                } else {
                    return "No patient found with SSN ID " + ssnId + " in the database.";
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();

            try {
                // Rollback the transaction in case of an error
                conn.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }

            return "Error occurred while updating phone number.";
        } finally {
            try {
                // Restore the default auto-commit mode
                conn.setAutoCommit(true);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }


    public static Patient getPatient(Queue<Patient> patientsQueue, int ssnId) {
        // Check if the queue is empty first
        if (patientsQueue.isEmpty()) {
            return null; // Return null if the queue is empty
        }

        // Start from the front of the queue
        NodeQueue.Node<Patient> current = patientsQueue.getFront();

        // Iterate through the queue using a while loop
        while (current != null) {
            if (current.data.getSsnId() == ssnId) {
                return current.data; // Return the patient if SSN ID matches
            }
            current = current.next; // Move to the next node in the queue
        }

        return null; // Return null if no patient is found
    }









    // Method to delete a patient from the database and queue
    public static String deletePatient(Connection conn, Queue<Patient> patientsQueue, int ssnId) {
        // Search for the patient in the queue
        Patient patientToDelete = getPatient(patientsQueue, ssnId);

        if (patientToDelete == null) {
            return "Patient not found in the queue."; // Patient not found
        }

        // SQL query to delete the patient from the database
        String deleteQuery = "DELETE FROM patients WHERE ssn_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(deleteQuery)) {
            pstmt.setInt(1, ssnId);
            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                // If the deletion was successful, remove the patient from the queue
                patientsQueue.remove(patientToDelete);
                return "Patient with ssn_id " + ssnId + " deleted from both database and queue.";
            } else {
                return "Patient not found in the database.";
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return "Error occurred while deleting patient.";
        }
    }

    // Method to get all patients from the database and store in queue
    public static Queue<Patient> getPatientsFromDB(Connection conn) {
        Queue<Patient> patientsQueue = new Queue<>();
        String query = "SELECT ssn_id, full_name, address, phone, describe_p, pcp, age FROM patients";

        try (PreparedStatement pstmt = conn.prepareStatement(query);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                int ssnId = rs.getInt("ssn_id");
                String fullName = rs.getString("full_name");
                String address = rs.getString("address");
                String phone = rs.getString("phone");
                String describeP = rs.getString("describe_p");
                int pcp = rs.getInt("pcp");
                int age = rs.getInt("age");

                // Create a new Patient object from the result set
                Patient patient = new Patient(ssnId, fullName, address, phone, describeP, pcp, age);
                patientsQueue.enqueue(patient); // Add the patient to the queue
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return patientsQueue;
    }

    // Compare based on priority (for example, age)

    public int compareTo(Patient other) {
        return Integer.compare(this.age, other.age); // Lower age means higher priority
    }


    // Helper function to check if a physician exists in the list by physician_id
    public static boolean isPhysicianExists(ArrayList<Physician> physiciansList, int pcp) {
        for (Physician physician : physiciansList) {
            if (physician.getPhysicians_id() == pcp) {
                return true; // Physician exists
            }
        }
        return false; // Physician does not exist
    }

    // Getters and Setters
    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getSsnId() {
        return ssnId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getAddress() {
        return address;
    }

    public String getPhone() {
        return phone;
    }

    public String getDescribeP() {
        return describeP;
    }

    public int getPcp() {
        return pcp;
    }

    public void setSsnId(int ssnId) {
        this.ssnId = ssnId;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setDescribeP(String describeP) {
        this.describeP = describeP;
    }

    public void setPcp(int pcp) {
        this.pcp = pcp;
    }

    @Override
    public String toString() {
        return "Patient [SSN: " + ssnId + ", Name: " + fullName + ", Address: " + address + ", Phone: " + phone + ", Condition: " + describeP + ", PCP: " + pcp + "]";
    }
}
