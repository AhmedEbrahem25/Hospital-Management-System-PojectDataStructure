package utils;

import models.*;
import datastructures.*;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Scanner;

public class Mian2 {
    public static void main(String[] args) throws SQLException {
        Connection conn = ConnectionSQL.getConnection();
        // Create lists to hold nurses, patients, and physicians

        ArrayList<Nurse> nursesList = Nurse.getNursesFromDB(conn);
        ArrayList<Physician> physiciansList = Physician.getPhysiciansFromDB(conn);
        Queue<Patient> patientQueue = Patient.getPatientsFromDB(conn);
        ArrayList<Room> roomsList = Room.getRoomsFromDB(conn);
        ArrayList<Appointment> appointmentsList = Appointment.getAppointmentsFromDB(conn);
        PriorityQueue<WaitingList> waitingListPriorityQueue = WaitingList.getPatientsWaitingListFromDB(conn, patientQueue);
        ArrayList<Billing> billingList = Billing.getBillingFromDB(conn);
        ArrayList<Medication> medicationsList = Medication.getMedicationsFromDB(conn);
        ArrayList<String> reportsList = new ArrayList<>();

        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\nMain Menu:");
            System.out.println("1. Manage Nurses");
            System.out.println("2. Manage Physicians");
            System.out.println("3. Manage Patients");
            System.out.println("4. Manage Appointments");
            System.out.println("5. Manage Waiting List");
            System.out.println("6. Manage Rooms");
            System.out.println("7. Manage Billing");
            System.out.println("8. Manage Medications");
            System.out.println("9. Generate Reports");
            System.out.println("10. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    int choice1;
                    do {
                        System.out.println("\nNurse Management:");
                        System.out.println("1. Add Nurse");
                        System.out.println("2. Delete Nurse");
                        System.out.println("3. List Nurses");
                        System.out.println("4. Back to Main Menu");
                        System.out.print("Enter your choice: ");
                        choice1 = scanner.nextInt();
                        scanner.nextLine();

                        switch (choice1) {
                            case 1:
                                // Add Nurse
                                System.out.print("Enter Nurse's Full Name: ");
                                String nurseName = scanner.nextLine();
                                System.out.print("Enter Nurse's Phone: ");
                                String nursePhone = scanner.nextLine();
                                System.out.print("Is the Nurse Registered? (true/false): ");
                                boolean isRegistered = scanner.nextBoolean();
                                scanner.nextLine();
                                System.out.print("Enter Nurse's SSN: ");
                                String nurseSsn = scanner.nextLine();

                                Nurse newNurse = new Nurse(nurseName, nursePhone, isRegistered, nurseSsn);
                                String nurseAddResult = Nurse.addNurse(conn, newNurse, nursesList);
                                System.out.println(nurseAddResult);
                                break;
                            case 2:
                                // Delete Nurse
                                System.out.print("Enter Nurse ID to Delete: ");
                                int nurseId = scanner.nextInt();
                                scanner.nextLine();

                                String nurseDeleteResult = Nurse.deleteNurse(conn, nursesList, nurseId);
                                System.out.println(nurseDeleteResult);
                                break;

                            case 3:
                                // List Nurses
                                System.out.println("\nList of Nurses:");
                                for (Nurse nurse : nursesList) {
                                    System.out.println(nurse);
                                }
                                break;
                            case 4:
                                System.out.println("Returning to Main Menu...");
                                break;
                            default:
                                System.out.println("Invalid choice. Please try again.");
                        }
                    } while (choice1 != 4);
                    break;


                case 2:
                    int choice2;
                    do {
                        System.out.println("\nPhysician Management:");
                        System.out.println("1. Add Physician");
                        System.out.println("2. Delete Physician");
                        System.out.println("3. List Physicians");
                        System.out.println("4. Back to Main Menu");
                        System.out.print("Enter your choice: ");
                        choice2 = scanner.nextInt();
                        scanner.nextLine();
                        switch (choice2) {
                            case 1:
                                // Add Physician
                                System.out.print("Enter Physician's Full Name: ");
                                String physicianName = scanner.nextLine();
                                System.out.print("Enter Physician's Phone: ");
                                String physicianPhone = scanner.nextLine();
                                System.out.print("Enter Physician's SSN: ");
                                String physicianSsn = scanner.nextLine();

                                Physician newPhysician = new Physician(physicianName, physicianPhone, physicianSsn);
                                String physicianAddResult = Physician.addPhysician(conn, newPhysician, physiciansList);
                                System.out.println(physicianAddResult);
                                break;
                            case 2:
                                // Delete Physician
                                System.out.print("Enter Physician SSN to Delete: ");
                                String ssnToDelete = scanner.nextLine();

                                String physicianDeleteResult = Physician.deletePhysician(conn, physiciansList, ssnToDelete);
                                System.out.println(physicianDeleteResult);
                                break;
                            case 3:
                                // List Physicians
                                System.out.println("\nList of Physicians:");
                                for (Physician physician : physiciansList) {
                                    System.out.println(physician);
                                }
                                break;
                            case 4:
                                System.out.println("Returning to Main Menu...");
                                break;
                            default:
                                System.out.println("Invalid choice. Please try again.");
                        }
                    } while (choice2 != 4);
                    break;



                case 3:
                    // Manage Patients
                    int patientChoice;
                    do {
                        System.out.println("\nPatient Management Menu:");
                        System.out.println("1. Add Patient");
                        System.out.println("2. Update Patient Phone");
                        System.out.println("3. Delete Patient");
                        System.out.println("4. List Patients");
                        System.out.println("5. Back to Main Menu");
                        System.out.print("Enter your choice: ");
                        patientChoice = scanner.nextInt();
                        scanner.nextLine();

                        switch (patientChoice) {
                            case 1:
                                // Add Patient
                                System.out.print("Enter Patient SSN ID: ");
                                int ssnId = scanner.nextInt();
                                scanner.nextLine();
                                System.out.print("Enter Patient's Full Name: ");
                                String fullName = scanner.nextLine();
                                System.out.print("Enter Patient's Address: ");
                                String address = scanner.nextLine();
                                System.out.print("Enter Patient's Phone: ");
                                String phone = scanner.nextLine();
                                System.out.print("Enter Description of Condition: ");
                                String describeP = scanner.nextLine();
                                System.out.print("Enter Primary Care Physician ID: ");
                                int pcp = scanner.nextInt();
                                System.out.print("Enter Patient's Age: ");
                                int age = scanner.nextInt();
                                scanner.nextLine();

                                Patient newPatient = new Patient(ssnId, fullName, address, phone, describeP, pcp, age);
                                BinarySearchTree bst = Patient.retrieveSsnIdsFromDatabaseAndStoreInBst(conn);
                                String patientAddResult = Patient.addPatient(conn, newPatient, bst, physiciansList, patientQueue);
                                System.out.println(patientAddResult);
                                break;

                            case 2:
                                // Update Patient Phone
                                System.out.print("Enter Patient SSN ID: ");
                                int updateSsnId = scanner.nextInt();
                                scanner.nextLine();
                                System.out.print("Enter New Phone Number: ");
                                String newPhone = scanner.nextLine();

                                String updateResult = Patient.updatePatientPhone(conn, updateSsnId, newPhone, patientQueue);
                                System.out.println(updateResult);
                                break;

                            case 3:
                                // Delete Patient
                                System.out.print("Enter Patient SSN ID to Delete: ");
                                int deleteSsnId = scanner.nextInt();
                                scanner.nextLine();

                                String deleteResult = Patient.deletePatient(conn, patientQueue, deleteSsnId);
                                System.out.println(deleteResult);
                                break;

                            case 4:
                                // List Patients
                                System.out.println("\nList of Patients:");
                                patientQueue.display();
                                break;

                            case 5:
                                System.out.println("Returning to Main Menu...");
                                break;

                            default:
                                System.out.println("Invalid choice. Please try again.");
                        }
                    } while (patientChoice != 5);
                    break;


                case 4:
                    // Manage Appointments
                    int appointmentChoice;
                    do {
                        System.out.println("\nAppointment Management Menu:");
                        System.out.println("1. Schedule Appointment");
                        System.out.println("2. Cancel Appointment");
                        System.out.println("3. Reschedule Appointment");
                        System.out.println("4. List Appointments");
                        System.out.println("5. Back to Main Menu");
                        System.out.print("Enter your choice: ");
                        appointmentChoice = scanner.nextInt();
                        scanner.nextLine();

                        switch (appointmentChoice) {
                            case 1:
                                // Schedule Appointment
                                System.out.print("Enter Patient SSN ID: ");
                                int patientId = scanner.nextInt();
                                System.out.print("Enter Nurse ID: ");
                                int nurseId2 = scanner.nextInt();
                                System.out.print("Enter Physician ID: ");
                                int physicianId = scanner.nextInt();
                                scanner.nextLine(); // Consume newline
                                System.out.print("Enter Start DateTime (yyyy-mm-dd hh:mm:ss): ");
                                Timestamp startDtTime = Timestamp.valueOf(scanner.nextLine());
                                System.out.print("Enter End DateTime (yyyy-mm-dd hh:mm:ss): ");
                                Timestamp endDtTime = Timestamp.valueOf(scanner.nextLine());
                                System.out.print("Enter Examination Room Number: ");
                                int roomNumber = scanner.nextInt();
                                scanner.nextLine();

                                Appointment newAppointment = new Appointment( patientId, nurseId2, physicianId, startDtTime, endDtTime, roomNumber);
                                String scheduleResult = Appointment.scheduleAppointment(conn, newAppointment, roomsList, nursesList, physiciansList, appointmentsList);
                                System.out.println(scheduleResult);
                                break;

                            case 2:
                                // Cancel Appointment
                                System.out.print("Enter Appointment ID to Cancel: ");
                                int cancelAppointmentId = scanner.nextInt();
                                scanner.nextLine();

                                String cancelResult = Appointment.cancelAppointment(conn, cancelAppointmentId);
                                System.out.println(cancelResult);
                                break;

                            case 3:
                                // Reschedule Appointment
                                System.out.print("Enter Appointment ID to Reschedule: ");
                                int rescheduleAppointmentId = scanner.nextInt();
                                scanner.nextLine();
                                System.out.print("Enter New Start DateTime (yyyy-mm-dd hh:mm:ss): ");
                                Timestamp newStartDtTime = Timestamp.valueOf(scanner.nextLine());
                                System.out.print("Enter New End DateTime (yyyy-mm-dd hh:mm:ss): ");
                                Timestamp newEndDtTime = Timestamp.valueOf(scanner.nextLine());

                                String rescheduleResult = Appointment.rescheduleAppointment(conn, rescheduleAppointmentId, newStartDtTime, newEndDtTime);
                                System.out.println(rescheduleResult);
                                break;

                            case 4:
                                // List Appointments
                                System.out.println("\nList of Appointments:");
                                appointmentsList.clear();
                                appointmentsList.addAll(Appointment.getAppointmentsFromDB(conn));
                                for (Appointment appointment : appointmentsList) {
                                    System.out.println(appointment);
                                }
                                break;

                            case 5:
                                System.out.println("Returning to Main Menu...");
                                break;

                            default:
                                System.out.println("Invalid choice. Please try again.");
                        }
                    } while (appointmentChoice != 5);
                    break;


                case 5:
                    // Manage Waiting List
                    int waitingListChoice;
                    do {
                        System.out.println("\nWaiting List Management Menu:");
                        System.out.println("1. Add Patient to Waiting List");
                        System.out.println("2. Remove Patient from Waiting List");
                        System.out.println("3. View Waiting List");
                        System.out.println("4. Back to Main Menu");
                        System.out.print("Enter your choice: ");
                        waitingListChoice = scanner.nextInt();
                        scanner.nextLine();

                        switch (waitingListChoice) {
                            case 1:
                                // Add Patient to Waiting List
                                System.out.print("Enter Patient SSN ID: ");
                                int ssnId = scanner.nextInt();

                                scanner.nextLine();
                                Patient patient = Patient.getPatient(patientQueue, ssnId);
                                if (patient != null) {
                                    String addWaitingResult =WaitingList.addPatient(conn,patient,waitingListPriorityQueue);
                                    System.out.println(addWaitingResult);
                                } else {
                                    System.out.println("Patient not found.");
                                }
                                break;

                            case 2:
                                // Remove Patient from Waiting List
                                System.out.print("Enter Patient SSN ID to Remove: ");
                                int removeSsnId = scanner.nextInt();
                                scanner.nextLine();
                                boolean removeResult = WaitingList.deletePatient(conn, removeSsnId, waitingListPriorityQueue);
                                if (removeResult) {
                                    System.out.println("Patient removed from the waiting list.");
                                } else {
                                    System.out.println("Patient not found in the waiting list.");
                                }
                                break;

                            case 3:
                                // View Waiting List

                                System.out.println(WaitingList.display(waitingListPriorityQueue));
                                break;

                            case 4:
                                System.out.println("Returning to Main Menu...");
                                break;

                            default:
                                System.out.println("Invalid choice. Please try again.");
                        }
                    } while (waitingListChoice != 4);
                    break;

                case 6:
                    // Manage Rooms
                    int roomChoice;
                    do {
                        System.out.println("\nRoom Management Menu:");
                        System.out.println("1. Add Room");
                        System.out.println("2. Delete Room");
                        System.out.println("3. List Rooms");
                        System.out.println("4. Back to Main Menu");
                        System.out.print("Enter your choice: ");
                        roomChoice = scanner.nextInt();
                        scanner.nextLine();

                        switch (roomChoice) {
                            case 1:
                                // Add Room
                                System.out.print("Enter Room Type (e.g., ICU, private): ");
                                String roomType = scanner.nextLine();
                                System.out.print("Is the room unavailable? (true/false): ");
                                boolean unavailable = scanner.nextBoolean();
                                scanner.nextLine();

                                Room newRoom = new Room( roomType, unavailable);
                                String roomAddResult = Room.addRoom(conn, newRoom, roomsList);
                                System.out.println(roomAddResult);
                                break;

                            case 2:
                                // Delete Room
                                System.out.print("Enter Room Number to Delete: ");
                                int roomToDelete = scanner.nextInt();
                                scanner.nextLine();

                                String roomDeleteResult = Room.deleteRoom(conn, roomsList, roomToDelete);
                                System.out.println(roomDeleteResult);
                                break;

                            case 3:
                                // List Rooms
                                System.out.println("\nList of Rooms:");
                                for (Room room : roomsList) {
                                    System.out.println(room);
                                }
                                break;

                            case 4:
                                System.out.println("Returning to Main Menu...");
                                break;

                            default:
                                System.out.println("Invalid choice. Please try again.");
                        }
                    } while (roomChoice != 4);
                    break;

                case 7:
                    // Manage Billing
                    int billingChoice;
                    do {
                        System.out.println("\nBilling Management Menu:");
                        System.out.println("1. Generate Bill");
                        System.out.println("2. Add Payment");
                        System.out.println("3. View Payment History");
                        System.out.println("4. View Payment Status");
                        System.out.println("5. Display all Billing");
                        System.out.println("6. Back to Main Menu");
                        System.out.print("Enter your choice: ");
                        billingChoice = scanner.nextInt();
                        scanner.nextLine();

                        switch (billingChoice) {
                            case 1:
                                // Generate Bill
                                System.out.print("Enter Patient ID: ");
                                int ssnId = scanner.nextInt();
                                scanner.nextLine();
                                System.out.print("Enter Billing Amount: ");
                                double amount = scanner.nextDouble();
                                scanner.nextLine();

                                // Assuming Patient.getPatientById is a method to get patient details
                                Patient patient = Patient.getPatient(patientQueue, ssnId);
                                if (patient != null) {
                                    String billResult = Billing.generateBill(conn, amount, patient);
                                    System.out.println(billResult);
                                } else {
                                    System.out.println("Patient not found.");
                                }
                                break;

                            case 2:
                                // Add Payment
                                System.out.print("Enter Billing ID: ");
                                int billingId = scanner.nextInt();
                                scanner.nextLine();
                                System.out.print("Enter Payment Amount: ");
                                double paymentAmount = scanner.nextDouble();
                                scanner.nextLine();

                                String paymentResult = Billing.addPayment(conn, billingId, paymentAmount);
                                System.out.println(paymentResult);
                                break;

                            case 3:
                                // View Payment History
                                System.out.print("Enter Billing ID to view payment history: ");
                                int historyBillingId = scanner.nextInt();
                                scanner.nextLine();

                                String history = Billing.getPaymentHistory(conn, historyBillingId);
                                System.out.println(history);
                                break;

                            case 4:
                                // View Payment Status
                                System.out.print("Enter Billing ID to view payment status: ");
                                int statusBillingId = scanner.nextInt();
                                scanner.nextLine();

                                String status = Billing.getPaymentStatus(conn, statusBillingId);
                                System.out.println(status);
                                break;

                            case 5:
                                Billing.displayall(billingList);
                                break;
                            case 6:
                                System.out.println("Returning to Main Menu...");
                                break;

                            default:
                                System.out.println("Invalid choice. Please try again.");
                        }
                    } while (billingChoice != 6);
                    break;

                case 8:
                    // Manage Medications
                    int medicationChoice;
                    do {
                        System.out.println("\nMedication Management Menu:");
                        System.out.println("1. Add Medication");
                        System.out.println("2. Retrieve Medication Details");
                        System.out.println("3. Delete Medication");
                        System.out.println("4. Back to Main Menu");
                        System.out.print("Enter your choice: ");
                        medicationChoice = scanner.nextInt();
                        scanner.nextLine();

                        switch (medicationChoice) {
                            case 1:
                                // Add Medication
                                System.out.print("Enter Medication Code: ");
                                int code = scanner.nextInt();
                                scanner.nextLine();
                                System.out.print("Enter Medication Name: ");
                                String name = scanner.nextLine();
                                System.out.print("Enter Medication Brand: ");
                                String brand = scanner.nextLine();
                                System.out.print("Enter Medication Description: ");
                                String description = scanner.nextLine();

                                Medication medication = new Medication(code, name, brand, description);
                                String addResult = Medication.addMedication(conn, medication, medicationsList);
                                System.out.println(addResult);
                                break;

                            case 2:
                                // Retrieve Medication Details
                                System.out.print("Enter Medication Code to retrieve details: ");
                                int retrieveCode = scanner.nextInt();
                                scanner.nextLine();

                                Medication retrievedMedication = Medication.getMedication(medicationsList, retrieveCode);
                                if (retrievedMedication != null) {
                                    System.out.println(retrievedMedication);
                                } else {
                                    System.out.println("Medication not found.");
                                }
                                break;

                            case 3:
                                // Delete Medication
                                System.out.print("Enter Medication Code to delete: ");
                                int deleteCode = scanner.nextInt();
                                scanner.nextLine();

                                String deleteResult = Medication.deleteMedication(conn, medicationsList, deleteCode);
                                System.out.println(deleteResult);
                                break;

                            case 4:
                                System.out.println("Returning to Main Menu...");
                                break;

                            default:
                                System.out.println("Invalid choice. Please try again.");
                        }
                    } while (medicationChoice != 4);
                    break;

                case 9:
                    // Generate Reports
                    int reportChoice;
                    do {
                        System.out.println("\nReport Generation Menu:");
                        System.out.println("1. Generate Patient Report");
                        System.out.println("2. Generate Appointment Report");
                        System.out.println("3. Generate Revenue Report");
                        System.out.println("4. Back to Main Menu");
                        System.out.print("Enter your choice: ");
                        reportChoice = scanner.nextInt();
                        scanner.nextLine();

                        switch (reportChoice) {
                            case 1:
                                // Generate Patient Report
                                String patientReportResult = ReportGenerator.generatePatientReport(conn);
                                System.out.println(patientReportResult);
                                reportsList.add(patientReportResult);
                                break;

                            case 2:
                                // Generate Appointment Report
                                String appointmentReportResult = ReportGenerator.generateAppointmentReport(conn);
                                System.out.println(appointmentReportResult);
                                reportsList.add(appointmentReportResult);
                                break;

                            case 3:
                                // Generate Revenue Report
                                String revenueReportResult = ReportGenerator.generateRevenueReport(conn);
                                System.out.println(revenueReportResult);
                                reportsList.add(revenueReportResult);
                                break;

                            case 4:
                                System.out.println("Returning to Main Menu...");
                                break;

                            default:
                                System.out.println("Invalid choice. Please try again.");
                        }
                    } while (reportChoice != 4);
                    break;

                case 10:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 10);
    }
}
