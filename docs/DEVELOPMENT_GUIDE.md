# Development Guide

## 🚀 Getting Started with Development

### Environment Setup

#### Required Software
1. **Java Development Kit (JDK) 21+**
   - Download: https://www.oracle.com/java/technologies/downloads/
   - Verify: `java -version` and `javac -version`

2. **SQL Server 2019+**
   - Download: https://www.microsoft.com/sql-server/sql-server-downloads
   - Enable TCP/IP on port 1434

3. **IDE (Recommended: IntelliJ IDEA)**
   - Download: https://www.jetbrains.com/idea/download/
   - Alternative: Eclipse, VS Code with Java extensions

4. **Git** (for version control)
   - Download: https://git-scm.com/downloads

### Project Setup

#### Initial Setup
```batch
# 1. Clone or download the project
cd C:\Users\YourUsername\IdeaProjects\PojectDataSt

# 2. Run setup script
SETUP.bat

# 3. Verify setup
RUN.bat
```

#### Manual Compilation
```batch
cd src
javac *.java
```

#### Running the Application
```batch
cd src
java Mian2
```

## 📁 Code Organization

### Source Files (`/src/`)

#### Entry Points
- `Mian2.java` - Primary application entry (main menu system)
- `Main.java` - Alternative entry point

#### Domain Models
- `Patient.java` - Patient entity and operations
- `Physician.java` - Physician management
- `Nurse.java` - Nurse management
- `Appointment.java` - Appointment scheduling
- `Room.java` - Room management
- `Medication.java` - Medication inventory
- `Billing.java` - Billing operations

#### Data Structures
- `BinarySearchTree.java` - BST implementation for patient lookup
- `NodeBST.java` - BST node
- `PriorityQueue.java` - Min-heap priority queue
- `Queue.java` - Standard FIFO queue
- `NodeQueue.java` - Queue node

#### Utilities
- `ConnectionSQL.java` - Database connection manager
- `ReportGenerator.java` - Report generation
- `WaitingList.java` - Waiting list coordinator

## 🏗️ Architecture Patterns

### Database Access Pattern
```java
// Connection management in ConnectionSQL.java
public class ConnectionSQL {
    private static final String URL = "jdbc:sqlserver://127.0.0.1:1434;databaseName=Hospital;...";
    
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }
}
```

### Data Structure Usage

#### Binary Search Tree (Patient Lookup)
- **Time Complexity**: O(log n) average case
- **Use Case**: Fast patient ID lookup
- **Implementation**: `BinarySearchTree.java`

```java
// Example usage
BinarySearchTree patientTree = new BinarySearchTree();
patientTree.insert(patient);
Patient found = patientTree.search(patientId);
```

#### Priority Queue (Waiting List)
- **Time Complexity**: O(log n) insert/delete, O(1) peek
- **Use Case**: Urgent patient prioritization
- **Implementation**: `PriorityQueue.java` (min-heap)

```java
// Example usage
PriorityQueue waitingList = new PriorityQueue();
waitingList.enqueue(patient, priority);
Patient next = waitingList.dequeue();
```

#### FIFO Queue (Standard Operations)
- **Time Complexity**: O(1) enqueue/dequeue
- **Use Case**: Standard appointment queue
- **Implementation**: `Queue.java`

```java
// Example usage
Queue standardQueue = new Queue();
standardQueue.enqueue(patient);
Patient next = standardQueue.dequeue();
```

## 💻 Coding Standards

### Java Conventions

#### Naming
- **Classes**: PascalCase (e.g., `BinarySearchTree`)
- **Methods**: camelCase (e.g., `addPatient`)
- **Variables**: camelCase (e.g., `patientId`)
- **Constants**: UPPER_SNAKE_CASE (e.g., `MAX_CAPACITY`)

#### File Structure
```java
// 1. Package declaration (if using packages)
package com.hospital;

// 2. Imports
import java.sql.*;
import java.util.*;

// 3. Class documentation
/**
 * Patient management class
 * Handles patient CRUD operations
 */
public class Patient {
    // 4. Constants
    private static final int MAX_NAME_LENGTH = 100;
    
    // 5. Fields
    private int patientId;
    private String firstName;
    
    // 6. Constructors
    public Patient() { }
    
    // 7. Methods
    public void save() { }
    
    // 8. Getters/Setters
    public int getPatientId() { return patientId; }
}
```

### Database Operations

#### Using Prepared Statements
```java
public void addPatient(String firstName, String lastName) {
    String sql = "INSERT INTO Patients (FirstName, LastName) VALUES (?, ?)";
    
    try (Connection conn = ConnectionSQL.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {
        
        pstmt.setString(1, firstName);
        pstmt.setString(2, lastName);
        pstmt.executeUpdate();
        
    } catch (SQLException e) {
        System.err.println("Error adding patient: " + e.getMessage());
    }
}
```

#### Resource Management
Always use try-with-resources for auto-closing:
```java
try (Connection conn = ConnectionSQL.getConnection();
     PreparedStatement pstmt = conn.prepareStatement(sql);
     ResultSet rs = pstmt.executeQuery()) {
    // Use resources
} catch (SQLException e) {
    // Handle exception
}
```

## 🧪 Testing

### Manual Testing
```batch
# 1. Compile
cd src
javac *.java

# 2. Run
java Mian2

# 3. Test each menu option
```

### Test Cases

#### Patient Management
- [ ] Add new patient
- [ ] Search patient by ID
- [ ] Update patient phone
- [ ] View all patients
- [ ] Delete patient

#### Appointments
- [ ] Schedule new appointment
- [ ] Check for conflicts
- [ ] Reschedule appointment
- [ ] Cancel appointment
- [ ] View patient appointments

#### Billing
- [ ] Generate bill
- [ ] Process payment
- [ ] View billing history
- [ ] Generate revenue report

#### Data Structures
- [ ] BST insert/search/delete
- [ ] Priority queue enqueue/dequeue
- [ ] Standard queue operations

## 🐛 Debugging

### Common Issues

#### Database Connection Failed
```java
// Add debug output in ConnectionSQL.java
System.out.println("Attempting connection to: " + URL);
try {
    Connection conn = DriverManager.getConnection(URL);
    System.out.println("Connection successful!");
    return conn;
} catch (SQLException e) {
    System.err.println("Connection failed: " + e.getMessage());
    e.printStackTrace();
    throw e;
}
```

#### SQL Exceptions
```java
catch (SQLException e) {
    System.err.println("SQL Error Code: " + e.getErrorCode());
    System.err.println("SQL State: " + e.getSQLState());
    System.err.println("Message: " + e.getMessage());
    e.printStackTrace();
}
```

### Logging
Add logging for debugging:
```java
import java.util.logging.*;

public class Patient {
    private static final Logger logger = Logger.getLogger(Patient.class.getName());
    
    public void addPatient() {
        logger.info("Adding new patient...");
        try {
            // Database operation
            logger.info("Patient added successfully");
        } catch (SQLException e) {
            logger.severe("Failed to add patient: " + e.getMessage());
        }
    }
}
```

## 📊 Performance Optimization

### Database Optimization

#### Use Connection Pooling
```java
// Consider implementing a connection pool
import javax.sql.DataSource;
import com.microsoft.sqlserver.jdbc.SQLServerDataSource;

public class ConnectionPool {
    private static SQLServerDataSource ds = null;
    
    static {
        ds = new SQLServerDataSource();
        ds.setServerName("127.0.0.1");
        ds.setPortNumber(1434);
        ds.setDatabaseName("Hospital");
        ds.setIntegratedSecurity(true);
    }
    
    public static Connection getConnection() throws SQLException {
        return ds.getConnection();
    }
}
```

#### Batch Operations
```java
public void addMultiplePatients(List<Patient> patients) {
    String sql = "INSERT INTO Patients (FirstName, LastName) VALUES (?, ?)";
    
    try (Connection conn = ConnectionSQL.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {
        
        for (Patient p : patients) {
            pstmt.setString(1, p.getFirstName());
            pstmt.setString(2, p.getLastName());
            pstmt.addBatch();
        }
        
        pstmt.executeBatch();
        
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
```

### Algorithm Optimization

#### Use Appropriate Data Structures
- **BST**: For sorted data with frequent searches
- **Priority Queue**: For priority-based processing
- **HashMap**: For O(1) lookup (consider for future enhancements)

#### Avoid N+1 Query Problem
```java
// Bad: N+1 queries
for (Appointment apt : appointments) {
    Patient p = getPatient(apt.getPatientId()); // Separate query for each
}

// Good: Single JOIN query
String sql = "SELECT a.*, p.* FROM Appointments a " +
             "INNER JOIN Patients p ON a.PatientID = p.PatientID";
```

## 🔒 Security Best Practices

### SQL Injection Prevention
```java
// Always use PreparedStatement
String sql = "SELECT * FROM Patients WHERE PatientID = ?";
pstmt.setInt(1, patientId); // Safe

// Never concatenate user input
String sql = "SELECT * FROM Patients WHERE PatientID = " + patientId; // UNSAFE!
```

### Input Validation
```java
public boolean validatePhone(String phone) {
    return phone != null && phone.matches("\\d{10,15}");
}

public boolean validateSSN(String ssn) {
    return ssn != null && ssn.matches("\\d{3}-\\d{2}-\\d{4}");
}
```

### Error Handling
```java
// Don't expose internal errors to users
catch (SQLException e) {
    // Log detailed error
    logger.severe("Database error: " + e.getMessage());
    
    // Show generic message to user
    System.out.println("An error occurred. Please try again.");
}
```

## 📝 Adding New Features

### Step 1: Database Changes
```sql
-- Example: Add new table
CREATE TABLE Prescriptions (
    PrescriptionID INT PRIMARY KEY IDENTITY(1,1),
    PatientID INT FOREIGN KEY REFERENCES Patients(PatientID),
    MedicationID INT FOREIGN KEY REFERENCES Medications(MedicationID),
    Dosage VARCHAR(50),
    PrescriptionDate DATETIME
);
```

### Step 2: Create Java Class
```java
public class Prescription {
    private int prescriptionId;
    private int patientId;
    private int medicationId;
    private String dosage;
    private Date prescriptionDate;
    
    // Constructor, getters, setters
    
    public void save() {
        // Database insert logic
    }
    
    public static Prescription getById(int id) {
        // Database select logic
    }
}
```

### Step 3: Add Menu Option
```java
// In Mian2.java
System.out.println("8. Manage Prescriptions");

// Handle menu choice
case 8:
    managePrescriptions();
    break;
```

### Step 4: Test
- Compile and run
- Test all operations
- Verify database updates

## 📚 Resources

### Java Documentation
- [Java SE Documentation](https://docs.oracle.com/en/java/)
- [JDBC Tutorial](https://docs.oracle.com/javase/tutorial/jdbc/)

### SQL Server
- [SQL Server Documentation](https://docs.microsoft.com/en-us/sql/)
- [T-SQL Reference](https://docs.microsoft.com/en-us/sql/t-sql/)

### Data Structures
- [Binary Search Trees](https://en.wikipedia.org/wiki/Binary_search_tree)
- [Priority Queues](https://en.wikipedia.org/wiki/Priority_queue)
- [Queue (Abstract Data Type)](https://en.wikipedia.org/wiki/Queue_(abstract_data_type))

## 🤝 Contributing

### Before Committing
1. Compile and test all changes
2. Remove all `.class` files
3. Update documentation if needed
4. Follow coding standards
5. Test database operations

### Git Workflow
```batch
# 1. Check status
git status

# 2. Add changes
git add .

# 3. Commit with descriptive message
git commit -m "Add prescription management feature"

# 4. Push to repository
git push origin main
```

## 🎓 Learning Resources

### Data Structures Topics
- Time Complexity (Big O Notation)
- Tree Traversals (Inorder, Preorder, Postorder)
- Heap Operations
- Queue vs Stack

### Database Topics
- Normalization (1NF, 2NF, 3NF)
- Indexes and Performance
- Transactions and ACID
- Stored Procedures

### Java Topics
- Exception Handling
- Collections Framework
- JDBC Best Practices
- Object-Oriented Design Patterns

---

**Happy Coding! 🚀**

