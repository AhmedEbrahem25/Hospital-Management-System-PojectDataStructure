# Quick Start Guide

## 🚀 Get Started in 5 Minutes

### Step 1: Check Prerequisites (1 minute)

Open PowerShell and run:
```powershell
# Check Java
java -version
# Should show Java 21 or higher

# Check SQL Server (optional, will verify during setup)
sqlcmd -S 127.0.0.1,1434 -Q "SELECT @@VERSION"
```

**Don't have Java?** Download from: https://www.oracle.com/java/technologies/downloads/

**Don't have SQL Server?** Download SQL Server 2019 Express: https://www.microsoft.com/sql-server/sql-server-downloads

---

### Step 2: Run Setup (2 minutes)

Double-click `SETUP.bat` or run in PowerShell:
```powershell
.\SETUP.bat
```

This will:
✅ Verify Java installation  
✅ Create the Hospital database  
✅ Compile all Java files  

---

### Step 3: Launch Application (1 minute)

Double-click `RUN.bat` or run:
```powershell
.\RUN.bat
```

---

### Step 4: Start Using (1 minute)

You'll see the main menu:

```
========================================
 Hospital Management System
========================================

1. Manage Patients
2. Manage Physicians
3. Manage Nurses
4. Manage Appointments
5. Manage Rooms
6. Manage Medications
7. Billing Operations
8. Generate Reports
9. Waiting List Management
0. Exit

Enter your choice:
```

Try adding your first patient:
1. Select option `1` (Manage Patients)
2. Select `1` (Add Patient)
3. Follow the prompts

---

## 🎯 Quick Tasks

### Add a Patient
```
Main Menu → 1 (Patients) → 1 (Add Patient)
Enter details when prompted
```

### Schedule an Appointment
```
Main Menu → 4 (Appointments) → 1 (Schedule)
Enter Patient ID, Physician ID, Date/Time
```

### Generate a Report
```
Main Menu → 8 (Reports)
Choose report type
```

---

## 🐛 Troubleshooting

### "Java is not installed" Error
- Install Java JDK 21+ from Oracle
- Add Java to PATH environment variable
- Restart PowerShell

### Database Connection Failed
1. Ensure SQL Server is running
2. Check if running on port 1434
3. Verify Windows Authentication is enabled
4. Try running SETUP.bat as Administrator

### Compilation Failed
1. Ensure all .java files are in `src/` folder
2. Check for syntax errors
3. Verify Java version is 21+

---

## 📚 Next Steps

Once you're comfortable:
- Read [README.md](README.md) for detailed features
- Check [docs/DEVELOPMENT_GUIDE.md](docs/DEVELOPMENT_GUIDE.md) to understand the code
- Review [docs/API_DOCUMENTATION.md](docs/API_DOCUMENTATION.md) for class references

---

## 💡 Tips

1. **First Time?** Start by adding a few test patients and physicians
2. **Exploring?** Try the "View All" options to see data
3. **Testing?** The waiting list and priority queue features are cool to demo
4. **Learning?** Check the data structure implementations (BST, Priority Queue)

---

## ⚡ One-Command Setup (Advanced)

Run everything at once:
```powershell
.\SETUP.bat; .\RUN.bat
```

---

## 📞 Need Help?

- Check [docs/DATABASE_SETUP.md](docs/DATABASE_SETUP.md) for database issues
- See [docs/PROJECT_STRUCTURE.md](docs/PROJECT_STRUCTURE.md) for file organization
- Review error messages - they usually indicate what's wrong

---

**Ready to manage a hospital? Let's go! 🏥**

