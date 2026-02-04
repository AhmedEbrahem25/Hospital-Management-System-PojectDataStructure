-- ===================================================
-- Hospital Management System Database Schema
-- Database Name: Hospital
-- Created: 2024
-- ===================================================

-- Create Database
IF NOT EXISTS (SELECT * FROM sys.databases WHERE name = 'Hospital')
BEGIN
    CREATE DATABASE Hospital;
END
GO

USE Hospital;
GO

-- ===================================================
-- Table: Physicians
-- Description: Stores physician information
-- ===================================================
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'physicians')
BEGIN
    CREATE TABLE physicians (
        physician_id INT IDENTITY(1,1) PRIMARY KEY,
        full_name NVARCHAR(100) NOT NULL,
        phone NVARCHAR(20),
        ssn_id NVARCHAR(20) UNIQUE NOT NULL
    );
END
GO

-- ===================================================
-- Table: Nurses
-- Description: Stores nurse information
-- ===================================================
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'nurses')
BEGIN
    CREATE TABLE nurses (
        nurse_id INT IDENTITY(1,1) PRIMARY KEY,
        full_name NVARCHAR(100) NOT NULL,
        phone NVARCHAR(20),
        registered BIT NOT NULL,
        ssn_id NVARCHAR(20) UNIQUE NOT NULL
    );
END
GO

-- ===================================================
-- Table: Patients
-- Description: Stores patient information
-- ===================================================
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'patients')
BEGIN
    CREATE TABLE patients (
        ssn_id INT PRIMARY KEY,
        full_name NVARCHAR(100) NOT NULL,
        address NVARCHAR(200),
        phone NVARCHAR(20),
        describe_p NVARCHAR(500),
        pcp INT,
        age INT,
        FOREIGN KEY (pcp) REFERENCES physicians(physician_id)
    );
END
GO

-- ===================================================
-- Table: Rooms
-- Description: Stores room information
-- ===================================================
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'rooms')
BEGIN
    CREATE TABLE rooms (
        room_number INT IDENTITY(1,1) PRIMARY KEY,
        room_type NVARCHAR(50),
        unavailable INT DEFAULT 0
    );
END
GO

-- ===================================================
-- Table: Appointments
-- Description: Stores appointment information
-- ===================================================
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'appointments')
BEGIN
    CREATE TABLE appointments (
        appointment_id INT IDENTITY(1,1) PRIMARY KEY,
        patient INT NOT NULL,
        prepnurse_id INT,
        physician_id INT,
        start_dt_time DATETIME,
        end_dt_time DATETIME,
        examinationroom INT,
        FOREIGN KEY (patient) REFERENCES patients(ssn_id),
        FOREIGN KEY (prepnurse_id) REFERENCES nurses(nurse_id),
        FOREIGN KEY (physician_id) REFERENCES physicians(physician_id),
        FOREIGN KEY (examinationroom) REFERENCES rooms(room_number)
    );
END
GO

-- ===================================================
-- Table: Medication
-- Description: Stores medication information
-- ===================================================
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'medication')
BEGIN
    CREATE TABLE medication (
        code INT PRIMARY KEY,
        name NVARCHAR(100) NOT NULL,
        brand NVARCHAR(100),
        description NVARCHAR(500)
    );
END
GO

-- ===================================================
-- Table: Billing
-- Description: Stores billing information
-- ===================================================
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'Billing')
BEGIN
    CREATE TABLE Billing (
        billing_id INT IDENTITY(1,1) PRIMARY KEY,
        patient_id INT NOT NULL,
        billing_amount DECIMAL(10, 2) NOT NULL,
        payment_history NVARCHAR(MAX),
        last_payment_date DATE,
        FOREIGN KEY (patient_id) REFERENCES patients(ssn_id)
    );
END
GO

-- ===================================================
-- Table: WaitingList
-- Description: Stores waiting list information
-- ===================================================
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'WaitingList')
BEGIN
    CREATE TABLE WaitingList (
        WaitingListID INT IDENTITY(1,1) PRIMARY KEY,
        PatientID INT NOT NULL,
        PriorityLevel INT NOT NULL,
        AddedToQueue DATETIME NOT NULL,
        FOREIGN KEY (PatientID) REFERENCES patients(ssn_id)
    );
END
GO

-- ===================================================
-- Table: Reports
-- Description: Stores generated reports
-- ===================================================
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'Reports')
BEGIN
    CREATE TABLE Reports (
        report_id INT IDENTITY(1,1) PRIMARY KEY,
        report_type NVARCHAR(100) NOT NULL,
        data NVARCHAR(MAX),
        generated_date DATETIME DEFAULT GETDATE()
    );
END
GO

-- ===================================================
-- Sample Data Insertion
-- ===================================================

-- Insert Sample Physicians
IF NOT EXISTS (SELECT * FROM physicians)
BEGIN
    INSERT INTO physicians (full_name, phone, ssn_id) VALUES
    ('Dr. Ahmed Hassan', '010-1234-5678', 'PHY001'),
    ('Dr. Sarah Mohamed', '010-2345-6789', 'PHY002'),
    ('Dr. Khaled Ali', '010-3456-7890', 'PHY003');
END
GO

-- Insert Sample Nurses
IF NOT EXISTS (SELECT * FROM nurses)
BEGIN
    INSERT INTO nurses (full_name, phone, registered, ssn_id) VALUES
    ('Nurse Fatma Ibrahim', '011-1111-2222', 1, 'NRS001'),
    ('Nurse Mona Saeed', '011-2222-3333', 1, 'NRS002'),
    ('Nurse Heba Mahmoud', '011-3333-4444', 0, 'NRS003');
END
GO

-- Insert Sample Rooms
IF NOT EXISTS (SELECT * FROM rooms)
BEGIN
    INSERT INTO rooms (room_type, unavailable) VALUES
    ('ICU', 0),
    ('Private Room', 0),
    ('General Ward', 0),
    ('Emergency Room', 0),
    ('Surgery Room', 1);
END
GO

-- Insert Sample Patients
IF NOT EXISTS (SELECT * FROM patients WHERE ssn_id IN (100001, 100002, 100003))
BEGIN
    INSERT INTO patients (ssn_id, full_name, address, phone, describe_p, pcp, age) VALUES
    (100001, 'Mohamed Ali', '123 Cairo Street, Cairo', '012-1111-1111', 'Regular checkup', 1, 45),
    (100002, 'Amira Hassan', '456 Alexandria Ave, Alex', '012-2222-2222', 'Flu symptoms', 2, 32),
    (100003, 'Omar Khaled', '789 Giza Road, Giza', '012-3333-3333', 'Follow-up visit', 1, 28);
END
GO

-- Insert Sample Medications
IF NOT EXISTS (SELECT * FROM medication)
BEGIN
    INSERT INTO medication (code, name, brand, description) VALUES
    (1001, 'Paracetamol', 'Panadol', 'Pain reliever and fever reducer'),
    (1002, 'Amoxicillin', 'Amoxil', 'Antibiotic for bacterial infections'),
    (1003, 'Ibuprofen', 'Advil', 'Anti-inflammatory drug');
END
GO

-- Insert Sample Billing
IF NOT EXISTS (SELECT * FROM Billing)
BEGIN
    INSERT INTO Billing (patient_id, billing_amount, payment_history, last_payment_date) VALUES
    (100001, 500.00, 'Paid 500', '2024-01-15'),
    (100002, 750.50, 'Paid 750.50', '2024-02-01'),
    (100003, 300.00, 'Paid 150, Remaining 150', '2024-02-03');
END
GO

-- ===================================================
-- Indexes for Performance Optimization
-- ===================================================

-- Index on patient name for faster searches
IF NOT EXISTS (SELECT * FROM sys.indexes WHERE name = 'IX_Patients_FullName')
BEGIN
    CREATE INDEX IX_Patients_FullName ON patients(full_name);
END
GO

-- Index on appointment dates
IF NOT EXISTS (SELECT * FROM sys.indexes WHERE name = 'IX_Appointments_StartDate')
BEGIN
    CREATE INDEX IX_Appointments_StartDate ON appointments(start_dt_time);
END
GO

-- Index on billing patient_id
IF NOT EXISTS (SELECT * FROM sys.indexes WHERE name = 'IX_Billing_PatientID')
BEGIN
    CREATE INDEX IX_Billing_PatientID ON Billing(patient_id);
END
GO

PRINT 'Hospital Database Schema Created Successfully!';
GO

