package models;

import datastructures.*;
import utils.*;

import java.sql.*;
import java.util.ArrayList;

public class Nurse {
    private int nurseId;             // Nurse's ID
    private String fullName;         // Full name of the nurse
    private String phone;            // Contact number
    private boolean registered;      // Whether the nurse is registered
    private String ssnId;               // Nurse's Social Security Number (ssn_id)

    // Constructor
    public Nurse(int nurseId, String fullName, String phone, boolean registered, String ssnId) {
        this.nurseId = nurseId;
        this.fullName = fullName;
        this.phone = phone;
        this.registered = registered;
        this.ssnId = ssnId;
    }
    public Nurse( String fullName, String phone, boolean registered, String ssnId) {
        this.fullName = fullName;
        this.phone = phone;
        this.registered = registered;
        this.ssnId = ssnId;
    }
    // Method to retrieve nurse details by nurse_id
    public static Nurse getNurse(ArrayList<Nurse> nursesList, int nurseId) {
        for (Nurse nurse : nursesList) {
            if (nurse.getNurseId() == nurseId) {
                return nurse; // Return the nurse if found
            }
        }
        return null; // Not found
    }
    // Method to check if a nurse's ssnId exists in the list
    public static boolean isSsnIdExist(ArrayList<Nurse> nursesList, String ssnId) {
        for (Nurse nurse1 : nursesList) {
            if (nurse1.getSsnId().equals(ssnId)) {
                return true; // ssnId exists in the list
            }
        }
        return false; // ssnId does not exist
    }
    // Method to add a new nurse to the database
    public static String addNurse(Connection conn, Nurse nurse, ArrayList<Nurse> nursesList) {
        // Check if the ssn_id is already used
        if (isSsnIdExist(nursesList, nurse.getSsnId())) {
            return "The ssn_id is already used.";
        }

        String resultMessage;

        try {
            // SQL query to insert a new nurse
            String query = "INSERT INTO nurses (full_name, phone, registered, ssn_id) VALUES (?, ?, ?, ?)";
            try (PreparedStatement pstmt = conn.prepareStatement(query)) {
                pstmt.setString(1, nurse.getFullName());
                pstmt.setString(2, nurse.getPhone());
                pstmt.setBoolean(3, nurse.isRegistered());
                pstmt.setString(4, nurse.getSsnId());
                pstmt.executeUpdate();
            }

            nursesList.clear();
            nursesList.addAll(Nurse.getNursesFromDB(conn));

            resultMessage = "Nurse " + nurse.getFullName() + " added to the database.";
        } catch (SQLException e) {
            e.printStackTrace();
            resultMessage = "Error occurred while adding nurse.";
        }

        return resultMessage;
    }





    // Method to delete a nurse from the database
    public static String deleteNurse(Connection conn, ArrayList<Nurse> nursesList, int nurseId) {
        // Search for the nurse in the list
        Nurse nurseToDelete = getNurse(nursesList, nurseId);

        if (nurseToDelete == null) {
            return "Nurse not found in the list."; // Nurse not found
        }

        // SQL query to delete the nurse from the database
        String deleteQuery = "DELETE FROM nurses WHERE nurse_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(deleteQuery)) {
            pstmt.setInt(1, nurseId);
            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                // If the deletion was successful, remove the nurse from the list
                nursesList.remove(nurseToDelete);
                return "Nurse with nurse_id " + nurseId + " deleted from both database and list.";
            } else {
                return "Nurse not found in the database.";
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return "Error occurred while deleting nurse.";
        }
    }

    // Method to get all nurses from the database
    public static ArrayList<Nurse> getNursesFromDB(Connection conn) {
        ArrayList<Nurse> nurses = new ArrayList<>();
        String query = "SELECT nurse_id, full_name, phone, registered, ssn_id FROM nurses";

        try (PreparedStatement pstmt = conn.prepareStatement(query);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                int nurseId = rs.getInt("nurse_id");
                String fullName = rs.getString("full_name");
                String phone = rs.getString("phone");
                boolean registered = rs.getBoolean("registered");
                String ssnId = rs.getString("ssn_id");

                // Create a new Nurse object from the result set
                Nurse nurse = new Nurse(nurseId, fullName, phone, registered, ssnId);
                nurses.add(nurse); // Add the nurse to the list
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return nurses;
    }


    // Getters and Setters
    public int getNurseId() {
        return nurseId;
    }

    public void setNurseId(int nurseId) {
        this.nurseId = nurseId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public boolean isRegistered() {
        return registered;
    }

    public void setRegistered(boolean registered) {
        this.registered = registered;
    }

    public String getSsnId() {
        return ssnId;
    }

    public void setSsnId(String ssnId) {
        this.ssnId = ssnId;
    }


    @Override
    public String toString() {
        return "Nurse [ID: " + nurseId + ", Name: " + fullName + ", Phone: " + phone + ", Registered: " + registered + ", SSN: " + ssnId + "]";
    }
}
