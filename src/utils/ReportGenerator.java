package utils;

import models.*;

import java.util.ArrayList;
import java.util.List;
import java.sql.*;

public class ReportGenerator {
    // Attributes
    private String reportType;
    private String data;

    // Constructor
    public ReportGenerator(String reportType, String data) {
        this.reportType = reportType;
        this.data = data;
    }

    // Method to generate a patient report
    public static String generatePatientReport(Connection conn) {
        StringBuilder reportData = new StringBuilder();
        reportData.append("=== PATIENT REPORT ===\n");
        reportData.append("Generated on: ").append(new Timestamp(System.currentTimeMillis())).append("\n\n");

        try {
            // Get total patient count
            String countQuery = "SELECT COUNT(*) as total FROM patients";
            try (PreparedStatement pstmt = conn.prepareStatement(countQuery);
                 ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    reportData.append("Total Patients: ").append(rs.getInt("total")).append("\n\n");
                }
            }

            // Get patient details
            String query = "SELECT ssn_id, full_name, address, phone, describe_p, age FROM patients";
            try (PreparedStatement pstmt = conn.prepareStatement(query);
                 ResultSet rs = pstmt.executeQuery()) {
                reportData.append("Patient Details:\n");
                reportData.append("-".repeat(80)).append("\n");
                while (rs.next()) {
                    reportData.append("SSN: ").append(rs.getInt("ssn_id"))
                            .append(", Name: ").append(rs.getString("full_name"))
                            .append(", Age: ").append(rs.getInt("age"))
                            .append(", Phone: ").append(rs.getString("phone"))
                            .append("\n");
                }
            }

            // Save report to database
            String insertQuery = "INSERT INTO Reports (report_type, data) VALUES (?, ?)";
            try (PreparedStatement pstmt = conn.prepareStatement(insertQuery)) {
                pstmt.setString(1, "Patient Report");
                pstmt.setString(2, reportData.toString());
                pstmt.executeUpdate();
            }

            return reportData.toString();
        } catch (SQLException e) {
            e.printStackTrace();
            return "Error occurred while generating patient report.";
        }
    }

    // Method to generate an appointment report
    public static String generateAppointmentReport(Connection conn) {
        StringBuilder reportData = new StringBuilder();
        reportData.append("=== APPOINTMENT REPORT ===\n");
        reportData.append("Generated on: ").append(new Timestamp(System.currentTimeMillis())).append("\n\n");

        try {
            // Get total appointment count
            String countQuery = "SELECT COUNT(*) as total FROM appointments";
            try (PreparedStatement pstmt = conn.prepareStatement(countQuery);
                 ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    reportData.append("Total Appointments: ").append(rs.getInt("total")).append("\n\n");
                }
            }

            // Get appointment details
            String query = "SELECT a.appointment_id, a.patient, a.start_dt_time, a.end_dt_time, a.examinationroom, " +
                    "p.full_name as patient_name FROM appointments a " +
                    "LEFT JOIN patients p ON a.patient = p.ssn_id " +
                    "ORDER BY a.start_dt_time";
            try (PreparedStatement pstmt = conn.prepareStatement(query);
                 ResultSet rs = pstmt.executeQuery()) {
                reportData.append("Appointment Details:\n");
                reportData.append("-".repeat(80)).append("\n");
                while (rs.next()) {
                    reportData.append("ID: ").append(rs.getInt("appointment_id"))
                            .append(", Patient: ").append(rs.getString("patient_name"))
                            .append(", Start: ").append(rs.getTimestamp("start_dt_time"))
                            .append(", End: ").append(rs.getTimestamp("end_dt_time"))
                            .append(", Room: ").append(rs.getInt("examinationroom"))
                            .append("\n");
                }
            }

            // Save report to database
            String insertQuery = "INSERT INTO Reports (report_type, data) VALUES (?, ?)";
            try (PreparedStatement pstmt = conn.prepareStatement(insertQuery)) {
                pstmt.setString(1, "Appointment Report");
                pstmt.setString(2, reportData.toString());
                pstmt.executeUpdate();
            }

            return reportData.toString();
        } catch (SQLException e) {
            e.printStackTrace();
            return "Error occurred while generating appointment report.";
        }
    }

    // Method to generate a revenue report
    public static String generateRevenueReport(Connection conn) {
        StringBuilder reportData = new StringBuilder();
        reportData.append("=== REVENUE REPORT ===\n");
        reportData.append("Generated on: ").append(new Timestamp(System.currentTimeMillis())).append("\n\n");

        try {
            // Get total revenue
            String totalQuery = "SELECT SUM(billing_amount) as total_revenue, COUNT(*) as total_bills FROM Billing";
            try (PreparedStatement pstmt = conn.prepareStatement(totalQuery);
                 ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    reportData.append("Total Revenue: $").append(String.format("%.2f", rs.getDouble("total_revenue"))).append("\n");
                    reportData.append("Total Bills: ").append(rs.getInt("total_bills")).append("\n\n");
                }
            }

            // Get billing details
            String query = "SELECT b.billing_id, b.patient_id, b.billing_amount, b.last_payment_date, " +
                    "p.full_name as patient_name FROM Billing b " +
                    "LEFT JOIN patients p ON b.patient_id = p.ssn_id " +
                    "ORDER BY b.billing_id";
            try (PreparedStatement pstmt = conn.prepareStatement(query);
                 ResultSet rs = pstmt.executeQuery()) {
                reportData.append("Billing Details:\n");
                reportData.append("-".repeat(80)).append("\n");
                while (rs.next()) {
                    reportData.append("Bill ID: ").append(rs.getInt("billing_id"))
                            .append(", Patient: ").append(rs.getString("patient_name"))
                            .append(", Amount: $").append(String.format("%.2f", rs.getDouble("billing_amount")))
                            .append(", Last Payment: ").append(rs.getDate("last_payment_date"))
                            .append("\n");
                }
            }

            // Save report to database
            String insertQuery = "INSERT INTO Reports (report_type, data) VALUES (?, ?)";
            try (PreparedStatement pstmt = conn.prepareStatement(insertQuery)) {
                pstmt.setString(1, "Revenue Report");
                pstmt.setString(2, reportData.toString());
                pstmt.executeUpdate();
            }

            return reportData.toString();
        } catch (SQLException e) {
            e.printStackTrace();
            return "Error occurred while generating revenue report.";
        }
    }

    public static List<String> sortData(List<String> data) {
            return mergeSort(data, 0, data.size() - 1);
    }

    // Merge Sort algorithm
    private static List<String> mergeSort(List<String> data, int left, int right) {
        if (left >= right) {
            return data;
        }

        int mid = left + (right - left) / 2;
        mergeSort(data, left, mid);
        mergeSort(data, mid + 1, right);
        return merge(data, left, mid, right);
    }

    // Merge function to combine sorted halves
    private static List<String> merge(List<String> data, int left, int mid, int right) {
        List<String> sortedList = new ArrayList<>();
        int i = left, j = mid + 1;

        while (i <= mid && j <= right) {
            if (data.get(i).compareTo(data.get(j)) <= 0) {
                sortedList.add(data.get(i++));
            } else {
                sortedList.add(data.get(j++));
            }
        }

        while (i <= mid) {
            sortedList.add(data.get(i++));
        }

        while (j <= right) {
            sortedList.add(data.get(j++));
        }

        for (i = left, j = 0; i <= right; i++, j++) {
            data.set(i, sortedList.get(j));
        }

        return data;
    }

    // Getters and Setters
    public String getReportType() {
        return reportType;
    }

    public void setReportType(String reportType) {
        this.reportType = reportType;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }
}


