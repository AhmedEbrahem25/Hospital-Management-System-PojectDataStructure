# Hospital Management System - Project Structure

## 📁 Directory Layout

```
PojectDataSt/
│
├── 📂 src/                          # Source code directory
│   ├── Appointment.java             # Appointment management
│   ├── Billing.java                 # Billing and payment system
│   ├── BinarySearchTree.java        # BST data structure implementation
│   ├── ConnectionSQL.java           # Database connection handler
│   ├── Main.java                    # Alternative main entry point
│   ├── Medication.java              # Medication inventory management
│   ├── Mian2.java                   # Primary application entry point
│   ├── NodeBST.java                 # BST node implementation
│   ├── NodeQueue.java               # Queue node implementation
│   ├── Nurse.java                   # Nurse management
│   ├── Patient.java                 # Patient records management
│   ├── Physician.java               # Physician management
│   ├── PriorityQueue.java           # Priority queue for waiting list
│   ├── Queue.java                   # Standard FIFO queue
│   ├── ReportGenerator.java         # Report generation system
│   ├── Room.java                    # Hospital room management
│   └── WaitingList.java             # Patient waiting list manager
│
├── 📂 docs/                         # Documentation
│   └── PROJECT_STRUCTURE.md         # This file
│
├── 📂 database/                     # Database scripts
│   ├── Hospital_Database_Schema.sql # Database creation script
│   └── Hospital_Backup_Script.sql   # Backup and restore script
│
├── 📂 out/                          # Compiled output (gitignored)
│
├── 📄 SETUP.bat                     # Setup script for Windows
├── 📄 RUN.bat                       # Run script for Windows
├── 📄 README.md                     # Project documentation
├── 📄 .gitignore                    # Git ignore file
└── 📄 PojectDataSt.iml             # IntelliJ IDEA module file
```

## 🏗️ Architecture Overview

### Core Components

#### 1. **Data Structures** (`/src/`)
- `BinarySearchTree.java` - Binary search tree for efficient patient lookups
- `NodeBST.java` - BST node definition
- `PriorityQueue.java` - Min-heap based priority queue for waiting lists
- `Queue.java` - FIFO queue for standard operations
- `NodeQueue.java` - Queue node implementation

#### 2. **Domain Models** (`/src/`)
- `Patient.java` - Patient entity and operations
- `Physician.java` - Physician entity and operations
- `Nurse.java` - Nurse entity and operations
- `Appointment.java` - Appointment scheduling and management
- `Room.java` - Hospital room management
- `Medication.java` - Medication inventory
- `Billing.java` - Billing and payment processing

#### 3. **Application Layer** (`/src/`)
- `Mian2.java` - Main application entry point (primary)
- `Main.java` - Alternative entry point
- `WaitingList.java` - Waiting list coordinator
- `ReportGenerator.java` - Report generation engine

#### 4. **Infrastructure** (`/src/`)
- `ConnectionSQL.java` - Database connectivity and connection pooling

#### 5. **Database** (`/database/`)
- `Hospital_Database_Schema.sql` - Complete database schema
- `Hospital_Backup_Script.sql` - Backup procedures

#### 6. **Scripts**
- `SETUP.bat` - Automated setup (database + compilation)
- `RUN.bat` - Application launcher

## 🗄️ Database Schema

The system uses SQL Server with the following main tables:

- **Patients** - Patient demographics and records
- **Physicians** - Doctor information and specialties
- **Nurses** - Nursing staff details
- **Appointments** - Scheduled appointments
- **Rooms** - Hospital room inventory
- **Medications** - Drug inventory
- **Billing** - Financial transactions
- **WaitingList** - Patient queue management

## 🚀 Getting Started

### Prerequisites
- Java JDK 21 or later
- SQL Server 2019 or later
- SQL Server running on `127.0.0.1:1434`

### Installation
1. Run `SETUP.bat` to:
   - Verify Java installation
   - Create database schema
   - Compile Java source files

2. Run `RUN.bat` to start the application

### Manual Setup
```batch
# 1. Create database
sqlcmd -S 127.0.0.1,1434 -i database\Hospital_Database_Schema.sql

# 2. Compile source
cd src
javac *.java

# 3. Run application
java Mian2
```

## 📝 Development Guidelines

### Code Organization
- Keep domain models in the root `/src/` directory
- Data structures are self-contained and reusable
- Database connection is managed centrally via `ConnectionSQL`

### Naming Conventions
- Classes: PascalCase (e.g., `BinarySearchTree`)
- Methods: camelCase (e.g., `addPatient`)
- Constants: UPPER_SNAKE_CASE (e.g., `MAX_CAPACITY`)

### Data Structure Design
- **BST**: O(log n) patient lookup by ID
- **Priority Queue**: O(log n) insertion/removal for urgent patients
- **FIFO Queue**: O(1) enqueue/dequeue for standard operations

## 🔧 Configuration

### Database Connection
Configure in `ConnectionSQL.java`:
- Server: `127.0.0.1,1434`
- Database: `Hospital`
- Authentication: Windows Authentication

## 📊 Features by Module

### Patient Management
- ✅ Add new patients
- ✅ Search patients (BST-optimized)
- ✅ Update patient records
- ✅ View patient history

### Appointment Scheduling
- ✅ Schedule appointments
- ✅ Conflict detection
- ✅ Reschedule/Cancel
- ✅ Resource allocation

### Billing System
- ✅ Generate bills
- ✅ Process payments
- ✅ Payment history
- ✅ Financial reports

### Reporting
- ✅ Patient statistics
- ✅ Revenue reports
- ✅ Appointment analytics
- ✅ Resource utilization

## 🐛 Troubleshooting

### Common Issues

**Database Connection Failed**
- Ensure SQL Server is running
- Verify connection string in `ConnectionSQL.java`
- Check firewall settings for port 1434

**Compilation Errors**
- Verify Java JDK 21+ is installed
- Check JAVA_HOME environment variable
- Ensure all source files are present

**Runtime Errors**
- Run `SETUP.bat` first to initialize database
- Check database exists: `Hospital`
- Verify all tables are created

## 📜 License

Educational project for Data Structures course.

## 👥 Contributors

Hospital Management System Development Team

