package models;

import utils.*;

import java.sql.*;
import java.util.ArrayList;

public class Appointment {
    private int appointmentId;          // Identifier for the appointment
    private int patient;                // Reference to the patient (ssn_id)
    private int prepNurseId;            // Reference to the preparing nurse (nurse_id)
    private int physicianId;            // Reference to the physician (physician_id)
    private Timestamp startDtTime;      // Start date and time of the appointment
    private Timestamp endDtTime;        // End date and time of the appointment
    private int examinationRoom;        // Reference to the examination room (room_number)

    // Constructor
    public Appointment(int appointmentId, int patient, int prepNurseId, int physicianId,
                       Timestamp startDtTime, Timestamp endDtTime, int examinationRoom) {
        this.appointmentId = appointmentId;
        this.patient = patient;
        this.prepNurseId = prepNurseId;
        this.physicianId = physicianId;
        this.startDtTime = startDtTime;
        this.endDtTime = endDtTime;
        this.examinationRoom = examinationRoom;
    }
    public Appointment( int patient, int prepNurseId, int physicianId, Timestamp startDtTime, Timestamp endDtTime, int examinationRoom) {
        this.patient = patient;
        this.prepNurseId = prepNurseId;
        this.physicianId = physicianId;
        this.startDtTime = startDtTime;
        this.endDtTime = endDtTime;
        this.examinationRoom = examinationRoom;
    }

    public static boolean isAppointmentExist(Connection conn, int physicianId, Timestamp startDate, Timestamp endDate) {
        String query = "SELECT appointment_id FROM appointments WHERE physician_id = ? AND start_dt_time = ? AND end_dt_time = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, physicianId);
            pstmt.setTimestamp(2, startDate);
            pstmt.setTimestamp(3, endDate);
            ResultSet rs = pstmt.executeQuery();
            return rs.next(); // If a matching record exists, return true
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean isPatientAppointmentExist(Connection conn, int patientId, Timestamp startDate, Timestamp endDate) {
        String query = "SELECT appointment_id FROM appointments WHERE patient = ? AND start_dt_time = ? AND end_dt_time = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, patientId);
            pstmt.setTimestamp(2, startDate);
            pstmt.setTimestamp(3, endDate);
            ResultSet rs = pstmt.executeQuery();
            return rs.next(); // If a matching record exists, return true
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Method to schedule an appointment with check for existing appointment
    public static String scheduleAppointment(Connection conn, Appointment appointment, ArrayList<Room> roomsList, ArrayList<Nurse> nursesList, ArrayList<Physician> physiciansList,ArrayList<Appointment> appointments) {
        // Check room existence
        boolean roomExists = false;
        for (Room room : roomsList) {
            if (room.getRoomNumber() == appointment.getExaminationRoom()) {
                roomExists = true;
                break;
            }
        }
        if (!roomExists) {
            return "The examination room does not exist.";
        }

        // Check nurse existence
        boolean nurseExists = false;
        for (Nurse nurse : nursesList) {
            if (nurse.getNurseId() == appointment.getPrepNurseId()) {
                nurseExists = true;
                break;
            }
        }
        if (!nurseExists) {
            return "The nurse does not exist.";
        }

        // Check physician existence
        boolean physicianExists = false;
        for (Physician physician : physiciansList) {
            if (physician.getPhysicians_id() == appointment.getPhysicianId()) {
                physicianExists = true;
                break;
            }
        }
        if (!physicianExists) {
            return "The physician does not exist.";
        }

        // Check for existing appointment for the physician
        if (isAppointmentExist(conn, appointment.getPhysicianId(), appointment.getStartDtTime(), appointment.getEndDtTime())) {
            return "The appointment already exists for the given physician at this time.";
        }

        // Check for existing appointment for the patient
        if (isPatientAppointmentExist(conn, appointment.getPatient(), appointment.getStartDtTime(), appointment.getEndDtTime())) {
            return "The patient already has an appointment at this time.";
        }

        // If all checks are correct, insert the appointment into the database
        String query = "INSERT INTO appointments (patient, prepnurse_id, physician_id, start_dt_time, end_dt_time, examinationroom) " +
                "VALUES ( ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, appointment.getPatient());
            pstmt.setInt(2, appointment.getPrepNurseId());
            pstmt.setInt(3, appointment.getPhysicianId());
            pstmt.setTimestamp(4, appointment.getStartDtTime());
            pstmt.setTimestamp(5, appointment.getEndDtTime());
            pstmt.setInt(6, appointment.getExaminationRoom());
            pstmt.executeUpdate();
            appointments.clear();
            appointments.addAll(getAppointmentsFromDB(conn));
            return "Appointment scheduled successfully for patient " + appointment.getPatient() + ".";
        } catch (SQLException e) {
            e.printStackTrace();
            return "Error occurred while scheduling appointment.";
        }
    }

    // Method to cancel an existing appointment
    public static String cancelAppointment(Connection conn, int appointmentId) {
        String query = "DELETE FROM appointments WHERE appointment_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, appointmentId);
            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                return "Appointment with ID " + appointmentId + " canceled successfully.";
            } else {
                return "Appointment not found in the database.";
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return "Error occurred while canceling appointment.";
        }
    }

    // Method to reschedule an appointment
    public static String rescheduleAppointment(Connection conn, int appointmentId, Timestamp newStartDtTime, Timestamp newEndDtTime) {
        String query = "UPDATE appointments SET start_dt_time = ?, end_dt_time = ? WHERE appointment_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setTimestamp(1, newStartDtTime);
            pstmt.setTimestamp(2, newEndDtTime);
            pstmt.setInt(3, appointmentId);
            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                return "Appointment with ID " + appointmentId + " rescheduled successfully.";
            } else {
                return "Appointment not found in the database.";
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return "Error occurred while rescheduling appointment.";
        }
    }

    // Method to get all appointments from the database
    public static ArrayList<Appointment> getAppointmentsFromDB(Connection conn) {
        ArrayList<Appointment> appointments = new ArrayList<>();
        String query = "SELECT appointment_id, patient, prepnurse_id, physician_id, start_dt_time, end_dt_time, examinationroom FROM appointments";

        try (PreparedStatement pstmt = conn.prepareStatement(query);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                int appointmentId = rs.getInt("appointment_id");
                int patient = rs.getInt("patient");
                int prepNurseId = rs.getInt("prepnurse_id");
                int physicianId = rs.getInt("physician_id");
                Timestamp startDtTime = rs.getTimestamp("start_dt_time");
                Timestamp endDtTime = rs.getTimestamp("end_dt_time");
                int examinationRoom = rs.getInt("examinationroom");

                // Create a new Appointment object from the result set
                Appointment appointment = new Appointment(appointmentId, patient, prepNurseId, physicianId, startDtTime, endDtTime, examinationRoom);
                appointments.add(appointment); // Add the appointment to the list
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return appointments;
    }

    // Getters and Setters
    public int getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(int appointmentId) {
        this.appointmentId = appointmentId;
    }

    public int getPatient() {
        return patient;
    }

    public void setPatient(int patient) {
        this.patient = patient;
    }

    public int getPrepNurseId() {
        return prepNurseId;
    }

    public void setPrepNurseId(int prepNurseId) {
        this.prepNurseId = prepNurseId;
    }

    public int getPhysicianId() {
        return physicianId;
    }

    public void setPhysicianId(int physicianId) {
        this.physicianId = physicianId;
    }

    public Timestamp getStartDtTime() {
        return startDtTime;
    }

    public void setStartDtTime(Timestamp startDtTime) {
        this.startDtTime = startDtTime;
    }

    public Timestamp getEndDtTime() {
        return endDtTime;
    }

    public void setEndDtTime(Timestamp endDtTime) {
        this.endDtTime = endDtTime;
    }

    public int getExaminationRoom() {
        return examinationRoom;
    }

    public void setExaminationRoom(int examinationRoom) {
        this.examinationRoom = examinationRoom;
    }
    public void display(ArrayList<Appointment> appointments) {
        System.out.println("Appointments:");
        for (Appointment appointment : appointments) {
            System.out.println(appointment);
        }
    }

    @Override
    public String toString() {
        return "Appointment [ID: " + appointmentId + ", Patient: " + patient + ", Nurse: " + prepNurseId +
                ", Physician: " + physicianId + ", Start: " + startDtTime + ", End: " + endDtTime +
                ", Room: " + examinationRoom + "]";
    }

    /*  public static void main(String[] args) {
        try (Connection conn = ConnectionSQL.getConnection()) {
            // Assume you have lists of rooms, nurses, and physicians
            ArrayList<Room> roomsList = Room.getRoomsFromDB(conn); // Fetch rooms from the database
            ArrayList<Nurse> nursesList = Nurse.getNursesFromDB(conn); // Fetch nurses from the database
            ArrayList<Physician> physiciansList = Physician.getPhysiciansFromDB(conn); // Fetch physicians from the database

            // Example of scheduling an appointment
            Appointment appointment = new Appointment(1, 101, 201, 301,
                    Timestamp.valueOf("2024-12-05 10:00:00"),
                    Timestamp.valueOf("2024-12-05 11:00:00"), 505);
            String result = Appointment.scheduleAppointment(conn, appointment, roomsList, nursesList, physiciansList);
            System.out.println(result);  // Will print success or error message
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }*/
}
