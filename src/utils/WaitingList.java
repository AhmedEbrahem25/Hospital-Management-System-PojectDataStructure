package utils;

import models.*;
import datastructures.*;

import java.sql.*;

public class WaitingList implements Comparable<WaitingList> {
    private Patient patient;
    private long addedToQueueTimestamp; // Use a timestamp to track when the patient was added

    public WaitingList(Patient patient, long addedToQueueTimestamp) {
        this.patient = patient;
        this.addedToQueueTimestamp = addedToQueueTimestamp;
    }

    // Add a patient to the waiting list
    public static String addPatient(Connection conn, Patient patient, PriorityQueue<WaitingList> waitingListPriorityQueue) {
        long timestampMillis = System.currentTimeMillis();
        Timestamp sqlTimestamp = new Timestamp(timestampMillis);

        waitingListPriorityQueue.add(new WaitingList(patient, timestampMillis));

        // SQL query to insert a new patient into the WaitingList table
        String query = "INSERT INTO WaitingList (PatientID, PriorityLevel, AddedToQueue) VALUES (?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, patient.getSsnId());
            pstmt.setInt(2, (int) timestampMillis/1000); // Use timestamp as priority level
            pstmt.setTimestamp(3, sqlTimestamp);
            pstmt.executeUpdate();
            return "Successfully added patient: " + patient.getFullName() + " to the waiting list.";
        } catch (SQLException e) {
            e.printStackTrace();
            return "Error adding patient: " + patient.getFullName() + " to the waiting list. Please try again later.";
        }
    }

    // Remove and return the next patient with the highest priority (longest wait time)
    public Patient removeNextPatient(Connection conn, PriorityQueue<WaitingList> waitingListPriorityQueue) {
        WaitingList nextWaitingList = waitingListPriorityQueue.poll(); // Retrieve and remove the patient with the longest wait time
        Patient nextPatient = nextWaitingList.patient;

        // SQL query to remove a patient from the WaitingList table
        String query = "DELETE FROM WaitingList WHERE PatientID = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, nextPatient.getSsnId());
            pstmt.executeUpdate();
            System.out.println("Removed patient: " + nextPatient.getFullName() + " from the waiting list.");
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return nextPatient;
    }

    // Retrieve patients waiting list from the database
    public static PriorityQueue<WaitingList> getPatientsWaitingListFromDB(Connection conn, Queue<Patient> patientsQueue) {
        PriorityQueue<WaitingList> waitingListPriorityQueue = new PriorityQueue<>();
        String query = "SELECT * FROM WaitingList INNER JOIN Patients ON WaitingList.PatientID = Patients.ssn_id";

        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                int ssnId = rs.getInt("ssn_id");
                Patient patient = Patient.getPatient(patientsQueue, ssnId);
                Timestamp addedToQueueTimestamp = rs.getTimestamp("AddedToQueue");
                long timestampMillis = (addedToQueueTimestamp != null) ? addedToQueueTimestamp.getTime() : System.currentTimeMillis();
                WaitingList waitingList = new WaitingList(patient, timestampMillis);

                waitingListPriorityQueue.add(waitingList);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return waitingListPriorityQueue;
    }

    // Delete a patient from the waiting list
    public static boolean deletePatient(Connection conn, int ssnId, PriorityQueue<WaitingList> waitingListPriorityQueue) {
        boolean found = false;
        int index = 0;
        int size = waitingListPriorityQueue.size();

        while (index < size) {
            WaitingList wl = waitingListPriorityQueue.peek(); // Peek at the front without removing
            if (wl != null && wl.patient.getSsnId() == ssnId) {
                waitingListPriorityQueue.remove(index); // Remove the patient directly from the queue


                // SQL query to remove a patient from the WaitingList table
                String query = "DELETE FROM WaitingList WHERE PatientID = ?";
                try (PreparedStatement pstmt = conn.prepareStatement(query)) {
                    pstmt.setInt(1, ssnId);
                    pstmt.executeUpdate();
                    System.out.println("Deleted patient: " + wl.patient.getFullName());
                    found = true;
                    break;
                } catch (SQLException e) {
                    e.printStackTrace();
                }
                break;
            }
            index++;
            size = waitingListPriorityQueue.size(); // Update size after removal
        }
        return found;
    }


    @Override
    public String toString() {
        return "WaitingList{" +
                "patient=" + patient +
                ", addedToQueueTimestamp=" + addedToQueueTimestamp +
                '}';
    }

    public static String display(PriorityQueue<WaitingList> waitingListPriorityQueue) {
        StringBuilder sb = new StringBuilder();
        sb.append("Current Waiting List:\n");

        // Iterate over the PriorityQueue and collect the details
        PriorityQueue<WaitingList> copy = waitingListPriorityQueue; // Create a copy to iterate over
        while (!copy.isEmpty()) {
            WaitingList wl = copy.poll(); // Get and remove the highest priority WaitingList
            sb.append("Patient ID: ").append(wl.patient.getSsnId())
                    .append(", Name: ").append(wl.patient.getFullName())
                    .append(", Priority Level: ").append(wl.addedToQueueTimestamp) // Use the timestamp for priority level
                    .append("\n");
        }

        return sb.toString();
    }

    @Override
    public int compareTo(WaitingList o) {
        return Long.compare(this.addedToQueueTimestamp, o.addedToQueueTimestamp);
    }
}
