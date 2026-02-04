package utils;

import models.*;
import datastructures.*;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws SQLException {


        Connection conn = ConnectionSQL.getConnection() ;
            // Create lists to hold nurses, patients, and physicians

            ArrayList<Nurse> nursesList = Nurse.getNursesFromDB(conn);
            ArrayList<Physician> physiciansList = Physician.getPhysiciansFromDB(conn);
            Queue<Patient> patientQueue = Patient.getPatientsFromDB(conn);
/*        System.out.println("Patients:");
        patientQueue.display();

        System.out.println(Patient.deletePatient(conn, patientQueue, 987654321));
        System.out.println(Patient.deletePatient(conn, patientQueue, 123456789));

        // Test Patient operations
        Patient patient1 = new Patient(987654321, "John Doe", "123 Main St", "321-654-0987", "Flu symptoms", 53, 30);
        System.out.println(Patient.addPatient(conn, patient1, new BinarySearchTree(), physiciansList, patientQueue));

        Patient patient2 = new Patient(123456789, "Jane Doe", "456 Elm St", "654-321-0987", "Check-up", 53, 25);
        System.out.println(Patient.addPatient(conn, patient2, new BinarySearchTree(), physiciansList, patientQueue));
                    System.out.println(Patient.updatePatientPhone(conn, patient1.getSsnId(), "111-222-3333", patientQueue));

        patientQueue.display();*/


            // Test Nurse operations

        // Retrieve and display all nurses
        System.out.println("Nurses:");
        for (Nurse n : nursesList) {
            System.out.println(n);
        }
        System.out.println(Nurse.deleteNurse(conn, nursesList, 10018));
        System.out.println(Nurse.deleteNurse(conn, nursesList, 10019));

            Nurse nurse1 = new Nurse( "Alice Smith", "123-456-7890", true, "123456789");
            System.out.println(Nurse.addNurse(conn, nurse1, nursesList));

            Nurse nurse2 = new Nurse( "Bob Johnson", "987-654-3210", false, "987654321");
            System.out.println(Nurse.addNurse(conn, nurse2, nursesList));

        System.out.println("Nurses:");
        for (Nurse n : nursesList) {
            System.out.println(n);
        }
/*

            // Test Physician operations
            Physician physician1 = new Physician("Dr. Emily Jones", "987-654-3210", "987654320");
            System.out.println(Physician.addPhysician(conn, physician1, physiciansList));

            Physician physician2 = new Physician("Dr. Sam Brown", "123-456-7890", "123456789");
            System.out.println(Physician.addPhysician(conn, physician2, physiciansList));


            // Retrieve and display all physicians
            System.out.println("Physicians:");
            for (Physician p : physiciansList) {
                System.out.println(p);
            }
*/

            // Update a patient's phone number




          /*  // Delete a physician
            System.out.println(Physician.deletePhysician(conn, physiciansList, physician1.getSsnId()));

*/
    }
}