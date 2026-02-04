<div align="center">

# 🏥 Hospital Management System

**A comprehensive hospital management system demonstrating data structures and algorithms in action**

[![Java](https://img.shields.io/badge/Java-21+-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![SQL Server](https://img.shields.io/badge/SQL_Server-2019+-CC2927?style=for-the-badge&logo=microsoft-sql-server&logoColor=white)](https://www.microsoft.com/sql-server)
[![License](https://img.shields.io/badge/License-MIT-green.svg?style=for-the-badge)](LICENSE)

[Quick Start](#-quick-start) • [Features](#-features) • [Documentation](#-documentation) • [Installation](#-installation)

</div>

---

## 📖 About

A professional hospital management system built with **Java** and **SQL Server**, showcasing practical implementations of:
- **Binary Search Trees** for O(log n) patient lookups
- **Priority Queues** for urgent patient management
- **FIFO Queues** for appointment processing
- **Database Design** with referential integrity
- **Three-tier Architecture** for maintainable code

Perfect for learning data structures, algorithms, and enterprise application development.

---

## ⚡ Quick Start

```bash
# 1. Setup database and compile code
SETUP.bat

# 2. Run the application
RUN.bat
```

That's it! The system will guide you through the menu.

---

## ✨ Features

<table>
<tr>
<td width="50%">

### 🏥 Patient Management
- Patient registration & records
- BST-optimized search (O(log n))
- Update contact information
- Medical history tracking

### 👨‍⚕️ Staff Management
- Physician profiles & specialties
- Nurse registration & assignments
- Staff availability tracking

### 📅 Appointments
- Smart scheduling with conflict detection
- Resource allocation (rooms, staff)
- Reschedule & cancellation
- Appointment history

</td>
<td width="50%">

### 🏨 Resources
- Multi-type room management
- Medication inventory
- Availability tracking
- Utilization reports

### 💰 Billing
- Automated bill generation
- Payment processing
- Payment history
- Revenue reports

### 📊 Reports
- Patient statistics
- Appointment analytics
- Financial summaries
- Custom report generation

</td>
</tr>
</table>

---

## 🏗️ Architecture

```
┌─────────────────────────────────────────┐
│     Presentation Layer (CLI Menu)      │
│           utils/Mian2.java              │
└─────────────────────────────────────────┘
                    ↓
┌─────────────────────────────────────────┐
│        Business Logic Layer             │
│    models/ (Patient, Physician, etc.)   │
└─────────────────────────────────────────┘
                    ↓
┌─────────────────────────────────────────┐
│      Data Access Layer (JDBC)           │
│      utils/ConnectionSQL.java           │
└─────────────────────────────────────────┘
                    ↓
┌─────────────────────────────────────────┐
│      Database Layer (SQL Server)        │
│         Hospital Database               │
└─────────────────────────────────────────┘
```

### Data Structures

| Structure | Purpose | Time Complexity |
|-----------|---------|-----------------|
| **Binary Search Tree** | Patient lookup | O(log n) |
| **FIFO Queue** | Patient processing | O(1) |
| **Priority Queue** | Urgent patients | O(log n) |

---

## 📂 Project Structure

```
PojectDataSt/
│
├── 📂 src/
│   ├── 📂 datastructures/        # Data structure implementations
│   │   ├── BinarySearchTree.java
│   │   ├── PriorityQueue.java
│   │   └── Queue.java
│   │
│   ├── 📂 models/                # Domain models
│   │   ├── Patient.java
│   │   ├── Physician.java
│   │   ├── Appointment.java
│   │   └── ...
│   │
│   └── 📂 utils/                 # Utilities
│       ├── Mian2.java           # Main entry point
│       ├── ConnectionSQL.java
│       └── ReportGenerator.java
│
├── 📂 database/                  # SQL scripts
│   ├── Hospital_Database_Schema.sql
│   └── Hospital_Backup_Script.sql
│
├── 📂 docs/                      # Documentation
│   ├── PROJECT_STRUCTURE.md
│   ├── DATABASE_SETUP.md
│   ├── DEVELOPMENT_GUIDE.md
│   └── API_DOCUMENTATION.md
│
├── SETUP.bat                     # Automated setup
├── RUN.bat                       # Run application
└── README.md                     # This file
```

---

## 🚀 Installation

### Prerequisites

| Requirement | Version | Download |
|-------------|---------|----------|
| Java JDK | 21+ | [Oracle](https://www.oracle.com/java/technologies/downloads/) |
| SQL Server | 2019+ | [Microsoft](https://www.microsoft.com/sql-server/sql-server-downloads) |
| JDBC Driver | Latest | Included |

### Installation Steps

**Option 1: Automated (Recommended)**
```bash
SETUP.bat
```

**Option 2: Manual**
```bash
# 1. Create database
sqlcmd -S 127.0.0.1,1434 -i database/Hospital_Database_Schema.sql

# 2. Compile code
cd src
javac datastructures/*.java models/*.java utils/*.java

# 3. Run
java utils.Mian2
```

---

## 💻 Usage

### Main Menu
```
========================================
     Hospital Management System
========================================

1. Patient Management
2. Physician Management
3. Nurse Management
4. Appointment Management
5. Room Management
6. Medication Management
7. Billing Operations
8. Waiting List Management
9. Generate Reports
0. Exit

Enter your choice: _
```

### Quick Examples

**Add a Patient**
```
Main Menu → 1 → 1
Enter patient details when prompted
```

**Schedule Appointment**
```
Main Menu → 4 → 1
Select patient, physician, room, and time
```

**Generate Report**
```
Main Menu → 9
Select report type (Patient/Revenue/Appointment)
```

---

## 🔌 API Usage

### Patient Operations
```java
// Add new patient
Patient.addPatient(conn, patient, bst, physiciansList, patientQueue);

// Search patient by ID (BST - O(log n))
Patient found = bst.search(patientId);

// Update patient information
Patient.updatePatientPhone(conn, patientId, newPhone, patientQueue);
```

### Appointment Operations
```java
// Schedule appointment with conflict checking
Appointment.scheduleAppointment(
    conn, appointment, rooms, nurses, physicians, appointments
);

// Cancel appointment
Appointment.cancelAppointment(conn, appointmentId);
```

### Report Generation
```java
// Generate patient statistics report
String report = ReportGenerator.generatePatientReport(conn);

// Generate revenue report
String revenue = ReportGenerator.generateRevenueReport(conn);
```

---

## 🗄️ Database

### Schema Overview
- **patients** - Patient demographics and medical records
- **physicians** - Doctor profiles and specialties
- **nurses** - Nursing staff information
- **appointments** - Scheduled appointments
- **rooms** - Hospital room inventory
- **medications** - Drug inventory
- **Billing** - Financial transactions
- **WaitingList** - Priority-based patient queue

### Connection Configuration
Edit `src/utils/ConnectionSQL.java`:
```java
String url = "jdbc:sqlserver://127.0.0.1:1434;" +
             "databaseName=Hospital;" +
             "integratedSecurity=true;";
```

---

## 🛠️ Troubleshooting

<details>
<summary><b>Database Connection Failed</b></summary>

- Verify SQL Server is running: `services.msc`
- Enable TCP/IP in SQL Server Configuration Manager
- Check port 1434 is correct
- Test with: `sqlcmd -S 127.0.0.1,1434 -Q "SELECT @@VERSION"`
</details>

<details>
<summary><b>Compilation Errors</b></summary>

- Verify Java version: `java -version` (need 21+)
- Check all files are in correct folders
- Run `SETUP.bat` for automated compilation
</details>

<details>
<summary><b>Runtime Errors</b></summary>

- Run `SETUP.bat` first to create database
- Ensure JDBC driver is in classpath
- Copy `mssql-jdbc_auth.dll` to `C:\Windows\System32\`
</details>

---

## 📚 Documentation

| Document | Description |
|----------|-------------|
| [Quick Start Guide](QUICKSTART.md) | Get running in 5 minutes |
| [Project Structure](docs/PROJECT_STRUCTURE.md) | Architecture and organization |
| [Database Setup](docs/DATABASE_SETUP.md) | Database configuration |
| [Development Guide](docs/DEVELOPMENT_GUIDE.md) | Developer handbook |
| [API Documentation](docs/API_DOCUMENTATION.md) | Complete API reference |
| [Contributing](CONTRIBUTING.md) | How to contribute |

---

## 🤝 Contributing

Contributions are welcome! Please follow these steps:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

See [CONTRIBUTING.md](CONTRIBUTING.md) for detailed guidelines.

---

## 📜 License

This project is licensed under the **MIT License** - see [LICENSE](LICENSE) for details.

**Educational Use Notice:** This project is designed for learning Data Structures and Algorithms.

---

## 🎓 Learning Objectives

This project demonstrates:
- ✅ Object-Oriented Programming (OOP)
- ✅ Data Structures (BST, Queue, Priority Queue)
- ✅ Algorithm Analysis (Time/Space Complexity)
- ✅ Database Design & SQL
- ✅ JDBC Programming
- ✅ Three-tier Architecture
- ✅ Error Handling & Validation
- ✅ Professional Documentation

---

## 📊 Project Stats

![Language](https://img.shields.io/badge/Language-Java-orange)
![Database](https://img.shields.io/badge/Database-SQL_Server-red)
![Files](https://img.shields.io/badge/Java_Files-17-blue)
![Status](https://img.shields.io/badge/Status-Production_Ready-green)

- **Total Java Classes:** 17
- **Data Structures:** 3 (BST, Queue, Priority Queue)
- **Database Tables:** 8
- **Lines of Code:** ~5,000+

---

## 🌟 Key Highlights

- ⚡ **Fast Patient Lookup** - Binary Search Tree with O(log n) complexity
- 🎯 **Smart Scheduling** - Automatic conflict detection
- 📊 **Advanced Reports** - Comprehensive analytics
- 🔒 **Secure** - SQL injection prevention with PreparedStatements
- 📱 **Professional UI** - Clean console-based interface
- 📚 **Well Documented** - 10+ documentation files
---

<div align="center">

### Made with ❤️ using Java & SQL Server

**⭐ Star this repo if you find it helpful!**

[⬆ Back to Top](#-hospital-management-system)

---

*Hospital Management System © 2024-2026*

</div>

