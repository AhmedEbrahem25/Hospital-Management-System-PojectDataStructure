-- ===================================================
-- Hospital Database Backup Script
-- ===================================================

USE Hospital;
GO

-- Backup Full Database
BACKUP DATABASE Hospital
TO DISK = 'C:\Backup\Hospital_Full_Backup.bak'
WITH FORMAT,
     MEDIANAME = 'HospitalBackup',
     NAME = 'Full Backup of Hospital Database';
GO

-- Export Data to SQL Insert Statements

PRINT '-- ===================================================';
PRINT '-- Exporting Physicians Data';
PRINT '-- ===================================================';
SELECT 'INSERT INTO physicians (full_name, phone, ssn_id) VALUES (''' +
       full_name + ''', ''' +
       ISNULL(phone, '') + ''', ''' +
       ssn_id + ''');'
FROM physicians;
GO

PRINT '-- ===================================================';
PRINT '-- Exporting Nurses Data';
PRINT '-- ===================================================';
SELECT 'INSERT INTO nurses (full_name, phone, registered, ssn_id) VALUES (''' +
       full_name + ''', ''' +
       ISNULL(phone, '') + ''', ' +
       CAST(registered AS NVARCHAR) + ', ''' +
       ssn_id + ''');'
FROM nurses;
GO

PRINT '-- ===================================================';
PRINT '-- Exporting Patients Data';
PRINT '-- ===================================================';
SELECT 'INSERT INTO patients (ssn_id, full_name, address, phone, describe_p, pcp, age) VALUES (' +
       CAST(ssn_id AS NVARCHAR) + ', ''' +
       full_name + ''', ''' +
       ISNULL(address, '') + ''', ''' +
       ISNULL(phone, '') + ''', ''' +
       ISNULL(describe_p, '') + ''', ' +
       CAST(pcp AS NVARCHAR) + ', ' +
       CAST(age AS NVARCHAR) + ');'
FROM patients;
GO

PRINT '-- ===================================================';
PRINT '-- Exporting Rooms Data';
PRINT '-- ===================================================';
SELECT 'INSERT INTO rooms (room_type, unavailable) VALUES (''' +
       ISNULL(room_type, '') + ''', ' +
       CAST(unavailable AS NVARCHAR) + ');'
FROM rooms;
GO

PRINT '-- ===================================================';
PRINT '-- Exporting Medication Data';
PRINT '-- ===================================================';
SELECT 'INSERT INTO medication (code, name, brand, description) VALUES (' +
       CAST(code AS NVARCHAR) + ', ''' +
       name + ''', ''' +
       ISNULL(brand, '') + ''', ''' +
       ISNULL(description, '') + ''');'
FROM medication;
GO

PRINT 'Backup completed successfully!';
GO

