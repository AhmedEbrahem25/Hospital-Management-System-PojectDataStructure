package models;

import datastructures.*;
import utils.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Billing {
    // Attributes
    private int billingId;
    private int patientId;
    private double billingAmount;
    private List<String> paymentHistory;
    private Date lastPaymentDate;

    // Constructor
    public Billing(int billingId, int patientId, double billingAmount, Date lastPaymentDate) {
        this.billingId = billingId;
        this.patientId = patientId;
        this.billingAmount = billingAmount;
        this.paymentHistory = new ArrayList<>();
        this.lastPaymentDate = lastPaymentDate;
    }

    // Method to fetch data from database and store in ArrayList
    public static ArrayList<Billing> getBillingFromDB(Connection conn) {
        ArrayList<Billing> billingList = new ArrayList<>();

        String query = "SELECT billing_id, patient_id, billing_amount, last_payment_date FROM Billing";

        try (
                PreparedStatement pstmt = conn.prepareStatement(query);
                ResultSet rs = pstmt.executeQuery()
        ) {
            while (rs.next()) {
                int billingId = rs.getInt("billing_id");
                int patientId = rs.getInt("patient_id");
                double billingAmount = rs.getDouble("billing_amount");
                Date lastPaymentDate = rs.getDate("last_payment_date");

                Billing billing = new Billing(billingId, patientId, billingAmount, lastPaymentDate);
                billingList.add(billing);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return billingList;
    }

    // Method to retrieve payment history from the database
    public static String getPaymentHistory(Connection conn, int billingId) {
        String query = "SELECT payment_details FROM payment_history WHERE billing_id = ?";
        StringBuilder paymentHistory = new StringBuilder();

        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, billingId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    paymentHistory.append(rs.getString("payment_details")).append("\n");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return paymentHistory.toString();
    }

    // Method to generate a bill
    public static String generateBill(Connection conn, double amount, Patient patient) {
        String resultMessage;

        try {
            // SQL query to insert a new billing record
            String query = "INSERT INTO Billing (patient_id, billing_amount, last_payment_date) VALUES (?, ?, ?)";
            try (PreparedStatement pstmt = conn.prepareStatement(query)) {
                pstmt.setInt(1, patient.getSsnId());
                pstmt.setDouble(2, amount);
                pstmt.setDate(3, new Date(System.currentTimeMillis())); // Current date for last payment date

                int rowsAffected = pstmt.executeUpdate();

                if (rowsAffected > 0) {
                    resultMessage = "Bill generated successfully for patient " + patient.getFullName() + ".";
                } else {
                    resultMessage = "Failed to generate bill for patient " + patient.getFullName() + ".";
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            resultMessage = "Error occurred while generating bill.";
        }

        return resultMessage;
    }

    // Method to add a payment to a billing record
    public static String addPayment(Connection conn, int billingId, double paymentAmount) {
        String resultMessage;

        try {
            // SQL query to update the payment history of a billing record
            String query = "UPDATE Billing SET payment_history = CONCAT(payment_history, ?, ', '), last_payment_date = ? WHERE billing_id = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(query)) {
                pstmt.setDouble(1, paymentAmount);
                pstmt.setDate(2, new Date(System.currentTimeMillis())); // Current date as last payment date
                pstmt.setInt(3, billingId);

                int rowsAffected = pstmt.executeUpdate();

                if (rowsAffected > 0) {
                    resultMessage = "Payment added successfully for billing ID " + billingId + ".";
                } else {
                    resultMessage = "Failed to add payment for billing ID " + billingId + ".";
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            resultMessage = "Error occurred while adding payment.";
        }

        return resultMessage;
    }

    // Method to get the payment status of a billing record
    public static String getPaymentStatus(Connection conn, int billingId) {
        String paymentStatus = "No payment history found.";

        try {
            // SQL query to retrieve payment history and last payment date for a specific billing record
            String query = "SELECT payment_history, last_payment_date FROM Billing WHERE billing_id = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(query)) {
                pstmt.setInt(1, billingId);

                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        String history = rs.getString("payment_history");
                        Date lastPaymentDate = rs.getDate("last_payment_date");

                        // Format the payment status message
                        paymentStatus = "Payment History: " + history;
                        if (lastPaymentDate != null) {
                            paymentStatus += ", Last Payment Date: " + lastPaymentDate.toString();
                        } else {
                            paymentStatus += ", No recent payments.";
                        }
                    } else {
                        paymentStatus = "No billing record found with ID " + billingId + ".";
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            paymentStatus = "Error occurred while retrieving payment status.";
        }

        return paymentStatus;
    }
    public static void displayall( ArrayList<Billing> billingList){
        System.out.println("Billings:");
        for (Billing billing : billingList) {
            System.out.println(billing);
        }

    }


    // Getters and Setters
    public int getBillingId() {
        return billingId;
    }

    public void setBillingId(int billingId) {
        this.billingId = billingId;
    }

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public double getBillingAmount() {
        return billingAmount;
    }

    public void setBillingAmount(double billingAmount) {
        this.billingAmount = billingAmount;
    }

    public List<String> getPaymentHistory() {
        return paymentHistory;
    }

    public void setPaymentHistory(List<String> paymentHistory) {
        this.paymentHistory = paymentHistory;
    }

    public Date getLastPaymentDate() {
        return lastPaymentDate;
    }

    public void setLastPaymentDate(Date lastPaymentDate) {
        this.lastPaymentDate = lastPaymentDate;
    }

    @Override
    public String toString() {
        return "Billing [ID: " + billingId + ", Patient ID: " + patientId +
               ", Amount: " + billingAmount + ", Last Payment Date: " + lastPaymentDate + "]";
    }
}
