# Database Setup Guide

## 🗄️ SQL Server Configuration

### Prerequisites
- SQL Server 2019 or later
- SQL Server Management Studio (SSMS) - Optional but recommended
- TCP/IP protocol enabled on SQL Server
- SQL Server Browser service running

## 📋 Setup Instructions

### Option 1: Automated Setup (Recommended)
Run the provided setup script:
```batch
SETUP.bat
```

This will:
1. Check Java installation
2. Create the Hospital database
3. Compile all Java source files

### Option 2: Manual Database Setup

#### Step 1: Verify SQL Server is Running
```batch
# Check if SQL Server is running
sqlcmd -S 127.0.0.1,1434 -Q "SELECT @@VERSION"
```

#### Step 2: Create Database
```batch
# Run the schema creation script
sqlcmd -S 127.0.0.1,1434 -i "database\Hospital_Database_Schema.sql"
```

#### Step 3: Verify Database Creation
Open SQL Server Management Studio and connect to `127.0.0.1,1434`, then:
```sql
USE Hospital;
GO

-- Check all tables were created
SELECT TABLE_NAME 
FROM INFORMATION_SCHEMA.TABLES 
WHERE TABLE_TYPE = 'BASE TABLE'
ORDER BY TABLE_NAME;
```

Expected tables:
- Appointments
- Billing
- Medications
- Nurses
- Patients
- Physicians
- Rooms
- WaitingList

## 🔧 Database Configuration

### Connection Settings
The application uses the following connection settings (configured in `ConnectionSQL.java`):

```
Server: 127.0.0.1,1434
Database: Hospital
Authentication: Windows Authentication
Driver: com.microsoft.sqlserver.jdbc.SQLServerDriver
```

### Connection String Format
```
jdbc:sqlserver://127.0.0.1:1434;databaseName=Hospital;integratedSecurity=true;encrypt=false;trustServerCertificate=true;
```

## 🛠️ Troubleshooting

### Issue: Cannot connect to SQL Server

**Solution 1: Enable TCP/IP Protocol**
1. Open SQL Server Configuration Manager
2. Navigate to: SQL Server Network Configuration → Protocols for [Your Instance]
3. Right-click TCP/IP → Enable
4. Restart SQL Server service

**Solution 2: Check SQL Server Browser**
1. Open Services (services.msc)
2. Find "SQL Server Browser"
3. Set Startup Type to "Automatic"
4. Start the service

**Solution 3: Configure Firewall**
```batch
# Add firewall rule for SQL Server
netsh advfirewall firewall add rule name="SQL Server" dir=in action=allow protocol=TCP localport=1434
```

### Issue: Database already exists

**Solution: Drop and recreate**
```sql
USE master;
GO
DROP DATABASE Hospital;
GO
```
Then run the setup script again.

### Issue: Permission denied

**Solution: Run as Administrator**
- Right-click `SETUP.bat`
- Select "Run as administrator"

## 📊 Database Schema Overview

### Patients Table
Stores patient demographic and medical information.
- Primary Key: PatientID (INT, Auto-increment)
- Fields: FirstName, LastName, DateOfBirth, Gender, Phone, Address, etc.

### Physicians Table
Manages physician/doctor information.
- Primary Key: PhysicianID (INT, Auto-increment)
- Fields: FirstName, LastName, Specialty, SSN, Phone, etc.

### Nurses Table
Tracks nursing staff details.
- Primary Key: NurseID (INT, Auto-increment)
- Fields: FirstName, LastName, RegistrationStatus, etc.

### Appointments Table
Handles appointment scheduling.
- Primary Key: AppointmentID (INT, Auto-increment)
- Foreign Keys: PatientID, PhysicianID, RoomID, NurseID

### Rooms Table
Hospital room inventory and availability.
- Primary Key: RoomID (INT, Auto-increment)
- Fields: RoomNumber, RoomType, AvailabilityStatus

### Medications Table
Medication inventory management.
- Primary Key: MedicationID (INT, Auto-increment)
- Fields: BrandName, GenericName, Stock

### Billing Table
Financial transactions and billing.
- Primary Key: BillingID (INT, Auto-increment)
- Foreign Keys: PatientID, AppointmentID

### WaitingList Table
Patient queue management.
- Primary Key: WaitingListID (INT, Auto-increment)
- Fields: PatientID, Priority, EntryTime

## 🔒 Security Considerations

### Windows Authentication
The application uses Windows Authentication for database access:
- No credentials stored in code
- Uses current Windows user identity
- Ensure the Windows user has appropriate SQL Server permissions

### Required Permissions
The database user needs:
- `db_datareader` - Read data from tables
- `db_datawriter` - Insert, update, delete data
- `EXECUTE` - Run stored procedures (if any)

### Grant Permissions (If needed)
```sql
USE Hospital;
GO

-- Replace DOMAIN\Username with your Windows username
CREATE USER [DOMAIN\Username] FOR LOGIN [DOMAIN\Username];
GO

ALTER ROLE db_datareader ADD MEMBER [DOMAIN\Username];
ALTER ROLE db_datawriter ADD MEMBER [DOMAIN\Username];
GO
```

## 💾 Backup and Restore

### Backup Database
```batch
# Using the backup script
sqlcmd -S 127.0.0.1,1434 -i "database\Hospital_Backup_Script.sql"
```

### Manual Backup via SSMS
1. Right-click Hospital database
2. Tasks → Back Up...
3. Choose backup destination
4. Click OK

### Restore Database
```sql
USE master;
GO

RESTORE DATABASE Hospital
FROM DISK = 'C:\Backup\Hospital.bak'
WITH REPLACE;
GO
```

## 📈 Performance Optimization

### Recommended Indexes
The schema includes indexes on frequently queried columns:
- Patient.PatientID
- Physician.PhysicianID
- Appointment.AppointmentDateTime
- Appointment.PatientID
- Appointment.PhysicianID

### Query Optimization Tips
- Use prepared statements (already implemented)
- Minimize data retrieved (SELECT specific columns)
- Use connection pooling (implemented in ConnectionSQL)

## 🔍 Useful Queries

### Check Database Size
```sql
USE Hospital;
GO

SELECT 
    DB_NAME() AS DatabaseName,
    (SUM(size) * 8 / 1024) AS SizeMB
FROM sys.database_files;
```

### View All Records Count
```sql
SELECT 
    t.name AS TableName,
    p.rows AS RowCount
FROM sys.tables t
INNER JOIN sys.partitions p ON t.object_id = p.object_id
WHERE p.index_id IN (0,1)
ORDER BY t.name;
```

### Recent Appointments
```sql
SELECT TOP 10
    p.FirstName + ' ' + p.LastName AS PatientName,
    ph.FirstName + ' ' + ph.LastName AS PhysicianName,
    a.AppointmentDateTime,
    a.Purpose,
    a.Status
FROM Appointments a
INNER JOIN Patients p ON a.PatientID = p.PatientID
INNER JOIN Physicians ph ON a.PhysicianID = ph.PhysicianID
ORDER BY a.AppointmentDateTime DESC;
```

## 📞 Support

If you encounter database issues:
1. Check SQL Server error logs
2. Verify Windows Event Viewer for system errors
3. Review connection string in `ConnectionSQL.java`
4. Ensure SQL Server service is running

## 📚 Additional Resources

- [SQL Server Documentation](https://docs.microsoft.com/en-us/sql/)
- [JDBC Driver Documentation](https://docs.microsoft.com/en-us/sql/connect/jdbc/)
- [SQL Server Configuration Manager Guide](https://docs.microsoft.com/en-us/sql/relational-databases/sql-server-configuration-manager)

