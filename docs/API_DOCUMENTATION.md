# API Documentation

## 📚 Class Reference

This document provides detailed API documentation for all classes in the Hospital Management System.

---

## Table of Contents
- [Data Structures](#data-structures)
  - [BinarySearchTree](#binarysearchtree)
  - [PriorityQueue](#priorityqueue)
  - [Queue](#queue)
- [Domain Models](#domain-models)
  - [Patient](#patient)
  - [Physician](#physician)
  - [Nurse](#nurse)
  - [Appointment](#appointment)
  - [Room](#room)
  - [Medication](#medication)
  - [Billing](#billing)
- [Utilities](#utilities)
  - [ConnectionSQL](#connectionsql)
  - [ReportGenerator](#reportgenerator)
  - [WaitingList](#waitinglist)

---

## Data Structures

### BinarySearchTree

Binary Search Tree implementation for efficient patient lookup.

**File**: `BinarySearchTree.java`

**Time Complexity**:
- Insert: O(log n) average, O(n) worst case
- Search: O(log n) average, O(n) worst case
- Delete: O(log n) average, O(n) worst case

#### Constructor
```java
public BinarySearchTree()
```
Creates an empty binary search tree.

#### Methods

##### insert
```java
public void insert(Patient patient)
```
Inserts a patient into the BST based on PatientID.

**Parameters**:
- `patient` - Patient object to insert

**Example**:
```java
BinarySearchTree tree = new BinarySearchTree();
Patient patient = new Patient(101, "John", "Doe");
tree.insert(patient);
```

##### search
```java
public Patient search(int patientId)
```
Searches for a patient by ID.

**Parameters**:
- `patientId` - The patient ID to search for

**Returns**: Patient object if found, null otherwise

**Example**:
```java
Patient found = tree.search(101);
if (found != null) {
    System.out.println("Found: " + found.getName());
}
```

##### delete
```java
public void delete(int patientId)
```
Removes a patient from the BST.

**Parameters**:
- `patientId` - The patient ID to delete

##### inorderTraversal
```java
public void inorderTraversal()
```
Prints all patients in sorted order (by ID).

---

### PriorityQueue

Min-heap based priority queue for managing urgent patients.

**File**: `PriorityQueue.java`

**Time Complexity**:
- Insert: O(log n)
- Delete Min: O(log n)
- Peek: O(1)

#### Constructor
```java
public PriorityQueue()
public PriorityQueue(int capacity)
```
Creates a priority queue with default or specified capacity.

#### Methods

##### enqueue
```java
public void enqueue(Patient patient, int priority)
```
Adds a patient with specified priority (lower number = higher priority).

**Parameters**:
- `patient` - Patient to add
- `priority` - Priority level (1-10, where 1 is most urgent)

**Example**:
```java
PriorityQueue pq = new PriorityQueue();
pq.enqueue(patient1, 1); // Critical
pq.enqueue(patient2, 5); // Moderate
```

##### dequeue
```java
public Patient dequeue()
```
Removes and returns the highest priority patient.

**Returns**: Patient with highest priority (lowest number)

##### peek
```java
public Patient peek()
```
Returns the highest priority patient without removing.

**Returns**: Patient with highest priority

##### isEmpty
```java
public boolean isEmpty()
```
Checks if the queue is empty.

**Returns**: true if empty, false otherwise

---

### Queue

Standard FIFO queue implementation.

**File**: `Queue.java`

**Time Complexity**:
- Enqueue: O(1)
- Dequeue: O(1)
- Peek: O(1)

#### Constructor
```java
public Queue()
```
Creates an empty queue.

#### Methods

##### enqueue
```java
public void enqueue(Patient patient)
```
Adds a patient to the end of the queue.

##### dequeue
```java
public Patient dequeue()
```
Removes and returns the patient at the front.

##### isEmpty
```java
public boolean isEmpty()
```
Checks if queue is empty.

---

## Domain Models

### Patient

Manages patient information and operations.

**File**: `Patient.java`

**Database Table**: `Patients`

#### Fields
```java
private int patientId;
private String firstName;
private String lastName;
private Date dateOfBirth;
private String gender;
private String phone;
private String address;
private String email;
```

#### Constructor
```java
public Patient()
public Patient(int id, String firstName, String lastName)
```

#### Methods

##### addPatient
```java
public static void addPatient(String firstName, String lastName, Date dob, 
                               String gender, String phone, String address, String email)
```
Adds a new patient to the database.

**Parameters**:
- `firstName` - Patient's first name
- `lastName` - Patient's last name
- `dob` - Date of birth
- `gender` - Gender (M/F/Other)
- `phone` - Contact phone number
- `address` - Residential address
- `email` - Email address

**Example**:
```java
Date dob = new SimpleDateFormat("yyyy-MM-dd").parse("1990-05-15");
Patient.addPatient("John", "Doe", dob, "M", "1234567890", 
                   "123 Main St", "john@email.com");
```

##### getPatientById
```java
public static Patient getPatientById(int patientId)
```
Retrieves a patient by ID.

**Returns**: Patient object or null if not found

##### updatePhone
```java
public static void updatePhone(int patientId, String newPhone)
```
Updates patient's phone number.

##### getAllPatients
```java
public static List<Patient> getAllPatients()
```
Retrieves all patients from database.

**Returns**: List of Patient objects

##### deletePatient
```java
public static void deletePatient(int patientId)
```
Removes a patient from the database.

---

### Physician

Manages physician/doctor information.

**File**: `Physician.java`

**Database Table**: `Physicians`

#### Fields
```java
private int physicianId;
private String firstName;
private String lastName;
private String specialty;
private String ssn;
private String phone;
private String email;
```

#### Methods

##### addPhysician
```java
public static void addPhysician(String firstName, String lastName, 
                                String specialty, String ssn, String phone, String email)
```
Adds a new physician to the system.

**Example**:
```java
Physician.addPhysician("Jane", "Smith", "Cardiology", 
                       "123-45-6789", "9876543210", "jane.smith@hospital.com");
```

##### getPhysicianById
```java
public static Physician getPhysicianById(int physicianId)
```
Retrieves physician by ID.

##### getAllPhysicians
```java
public static List<Physician> getAllPhysicians()
```
Gets all physicians.

##### updateSpecialty
```java
public static void updateSpecialty(int physicianId, String specialty)
```
Updates physician's specialty.

---

### Nurse

Manages nursing staff information.

**File**: `Nurse.java`

**Database Table**: `Nurses`

#### Fields
```java
private int nurseId;
private String firstName;
private String lastName;
private String registrationStatus; // RN, LPN, etc.
```

#### Methods

##### addNurse
```java
public static void addNurse(String firstName, String lastName, String registrationStatus)
```
Adds a new nurse.

**Parameters**:
- `registrationStatus` - "RN" (Registered Nurse) or "LPN" (Licensed Practical Nurse)

##### getAllNurses
```java
public static List<Nurse> getAllNurses()
```
Retrieves all nurses.

---

### Appointment

Handles appointment scheduling and management.

**File**: `Appointment.java`

**Database Table**: `Appointments`

#### Fields
```java
private int appointmentId;
private int patientId;
private int physicianId;
private int roomId;
private int nurseId;
private Date appointmentDateTime;
private String purpose;
private String status; // Scheduled, Completed, Cancelled
```

#### Methods

##### scheduleAppointment
```java
public static void scheduleAppointment(int patientId, int physicianId, 
                                        int roomId, int nurseId, 
                                        Date dateTime, String purpose)
```
Schedules a new appointment with conflict detection.

**Example**:
```java
Date appointmentTime = new SimpleDateFormat("yyyy-MM-dd HH:mm")
                           .parse("2026-02-15 14:30");
Appointment.scheduleAppointment(101, 5, 201, 10, appointmentTime, "Checkup");
```

##### getAppointmentById
```java
public static Appointment getAppointmentById(int appointmentId)
```
Retrieves appointment details.

##### getAppointmentsByPatient
```java
public static List<Appointment> getAppointmentsByPatient(int patientId)
```
Gets all appointments for a patient.

##### getAppointmentsByPhysician
```java
public static List<Appointment> getAppointmentsByPhysician(int physicianId)
```
Gets all appointments for a physician.

##### cancelAppointment
```java
public static void cancelAppointment(int appointmentId)
```
Cancels an appointment.

##### rescheduleAppointment
```java
public static void rescheduleAppointment(int appointmentId, Date newDateTime)
```
Reschedules an appointment to a new time.

##### checkConflict
```java
public static boolean checkConflict(int physicianId, Date dateTime)
```
Checks if physician has a conflicting appointment.

**Returns**: true if conflict exists, false otherwise

---

### Room

Manages hospital room inventory and availability.

**File**: `Room.java`

**Database Table**: `Rooms`

#### Fields
```java
private int roomId;
private String roomNumber;
private String roomType; // ICU, Private, General, Emergency, Surgery
private String availabilityStatus; // Available, Occupied, Maintenance
```

#### Methods

##### addRoom
```java
public static void addRoom(String roomNumber, String roomType)
```
Adds a new room.

**Parameters**:
- `roomType` - One of: "ICU", "Private", "General", "Emergency", "Surgery"

**Example**:
```java
Room.addRoom("ICU-101", "ICU");
Room.addRoom("GEN-205", "General");
```

##### getAvailableRooms
```java
public static List<Room> getAvailableRooms()
```
Gets all available rooms.

##### getRoomsByType
```java
public static List<Room> getRoomsByType(String roomType)
```
Gets rooms of specific type.

##### updateRoomStatus
```java
public static void updateRoomStatus(int roomId, String status)
```
Updates room availability status.

**Parameters**:
- `status` - "Available", "Occupied", or "Maintenance"

---

### Medication

Manages medication inventory.

**File**: `Medication.java`

**Database Table**: `Medications`

#### Fields
```java
private int medicationId;
private String brandName;
private String genericName;
private int stock;
```

#### Methods

##### addMedication
```java
public static void addMedication(String brandName, String genericName, int stock)
```
Adds a new medication to inventory.

**Example**:
```java
Medication.addMedication("Tylenol", "Acetaminophen", 500);
```

##### getAllMedications
```java
public static List<Medication> getAllMedications()
```
Gets all medications.

##### updateStock
```java
public static void updateStock(int medicationId, int newStock)
```
Updates medication stock level.

##### searchByBrandName
```java
public static List<Medication> searchByBrandName(String brandName)
```
Searches medications by brand name.

---

### Billing

Handles billing and payment processing.

**File**: `Billing.java`

**Database Table**: `Billing`

#### Fields
```java
private int billingId;
private int patientId;
private int appointmentId;
private double amount;
private Date billingDate;
private String paymentStatus; // Pending, Paid, Overdue
```

#### Methods

##### generateBill
```java
public static void generateBill(int patientId, int appointmentId, double amount)
```
Creates a new bill for a patient.

**Example**:
```java
Billing.generateBill(101, 501, 250.00);
```

##### processPayment
```java
public static void processPayment(int billingId, double paymentAmount)
```
Processes a payment for a bill.

##### getBillsByPatient
```java
public static List<Billing> getBillsByPatient(int patientId)
```
Gets all bills for a patient.

##### getTotalRevenue
```java
public static double getTotalRevenue()
```
Calculates total revenue from all paid bills.

##### getOutstandingBalance
```java
public static double getOutstandingBalance(int patientId)
```
Gets total unpaid amount for a patient.

---

## Utilities

### ConnectionSQL

Database connection manager.

**File**: `ConnectionSQL.java`

#### Configuration
```java
private static final String SERVER = "127.0.0.1";
private static final int PORT = 1434;
private static final String DATABASE = "Hospital";
```

#### Methods

##### getConnection
```java
public static Connection getConnection() throws SQLException
```
Gets a database connection.

**Returns**: Connection object

**Throws**: SQLException if connection fails

**Example**:
```java
try (Connection conn = ConnectionSQL.getConnection()) {
    // Use connection
} catch (SQLException e) {
    e.printStackTrace();
}
```

##### closeConnection
```java
public static void closeConnection(Connection conn)
```
Safely closes a connection.

---

### ReportGenerator

Generates various system reports.

**File**: `ReportGenerator.java`

#### Methods

##### generatePatientReport
```java
public static void generatePatientReport()
```
Generates a summary report of all patients.

##### generateRevenueReport
```java
public static void generateRevenueReport()
```
Generates financial revenue report.

##### generateAppointmentReport
```java
public static void generateAppointmentReport()
```
Generates appointment statistics report.

##### generatePhysicianUtilizationReport
```java
public static void generatePhysicianUtilizationReport()
```
Shows physician workload distribution.

---

### WaitingList

Coordinates patient waiting list management.

**File**: `WaitingList.java`

**Database Table**: `WaitingList`

#### Methods

##### addToWaitingList
```java
public static void addToWaitingList(int patientId, int priority)
```
Adds patient to waiting list with priority.

**Parameters**:
- `priority` - 1 (critical) to 10 (routine)

##### getNextPatient
```java
public static Patient getNextPatient()
```
Gets the next patient based on priority.

##### removeFromWaitingList
```java
public static void removeFromWaitingList(int patientId)
```
Removes patient from waiting list.

##### getWaitingListSize
```java
public static int getWaitingListSize()
```
Returns number of patients in waiting list.

---

## Error Handling

All database operations throw `SQLException`. Always use try-catch blocks:

```java
try {
    Patient.addPatient(...);
} catch (SQLException e) {
    System.err.println("Database error: " + e.getMessage());
    e.printStackTrace();
}
```

## Best Practices

1. **Always close resources**: Use try-with-resources
2. **Validate input**: Check for null and invalid values before database operations
3. **Use PreparedStatement**: Prevent SQL injection
4. **Handle exceptions**: Don't let SQLExceptions crash the application
5. **Check return values**: Verify operations completed successfully

---

**Last Updated**: February 4, 2026

