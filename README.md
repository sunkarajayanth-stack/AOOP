
# Corporate Asset Management System

## 📌 Project Overview

The Corporate Asset Management System is a Java-based application designed to help organizations efficiently manage and track their corporate assets, including laptops, vehicles, and software licenses.

The system maintains asset information throughout its lifecycle, from purchase and allocation to maintenance and retirement. It helps reduce asset mismanagement, improve resource utilization, and simplify asset tracking across different departments.

This project is developed as part of the Advanced Object-Oriented Programming (AOOP) course.

## 🎯 Objectives

- Efficiently manage corporate assets in an organization.
- Track asset allocation across departments and employees.
- Maintain asset purchase, maintenance, and retirement records.
- Reduce manual record-keeping and asset mismanagement.
- Apply advanced object-oriented programming concepts.

## ✨ Features

- **Asset Registration:** Add and maintain details of corporate assets.
- **Asset Tracking:** View asset information, availability, and status.
- **Asset Allocation:** Assign assets to employees or departments.
- **Maintenance Management:** Maintain records of asset servicing and repairs.
- **Asset Lifecycle Management:** Track assets from purchase to retirement.
- **Asset Search:** Search and retrieve asset information.
- **Exception Handling:** Handle invalid inputs and unexpected situations.
- **Data Management:** Store and manage asset records.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Application development |
| Object-Oriented Programming | Application design and implementation |
| Java Collections | Managing asset records |
| Exception Handling | Handling runtime errors |
| [Database / File Storage] | Persistent data storage |
| [GUI Framework, if applicable] | User interface development |

## 🧠 OOP Concepts Implemented

The project demonstrates the following Advanced Object-Oriented Programming concepts:

- **Encapsulation:** Protecting asset data using private fields and public methods.
- **Inheritance:** Creating specialized asset classes from a common asset class.
- **Polymorphism:** Implementing different behaviors for different asset types.
- **Abstraction:** Defining common asset operations through abstract classes and interfaces.
- **Interfaces:** Defining common operations for asset management.
- **Exception Handling:** Managing invalid operations and errors.

## 📂 Project Structure

```text
Corporate-Asset-Management-System/
│
├── src/
│   ├── model/
│   │   ├── Asset.java
│   │   ├── Laptop.java
│   │   ├── Vehicle.java
│   │   └── SoftwareLicense.java
│   │
│   ├── service/
│   │   └── AssetManagementService.java
│   │
│   ├── interfaces/
│   │   └── AssetOperations.java
│   │
│   ├── exceptions/
│   │   └── AssetException.java
│   │
│   └── Main.java
│
├── README.md
└── .gitignore
```

*Note: The structure above is an example. Update it to match your actual project files.*

## ⚙️ Installation and Execution

### Prerequisites

- Java Development Kit (JDK 17 or later, depending on your project configuration)
- Java IDE such as IntelliJ IDEA, Eclipse, or Visual Studio Code

### Steps to Run

1. Clone the repository:

   ```bash
   git clone https://github.com/YOUR-USERNAME/YOUR-REPOSITORY.git
   ```

2. Navigate to the project directory:

   ```bash
   cd YOUR-REPOSITORY
   ```

3. Open the project in your preferred Java IDE.

4. Configure the JDK according to your project requirements.

5. Run the `Main.java` file to start the application.

## 📋 Modules

### 1. Asset Management
Handles asset registration, updating, searching, and viewing.

### 2. Asset Allocation
Manages the assignment of assets to employees and departments.

### 3. Maintenance Management
Tracks maintenance activities, repairs, and servicing records.

### 4. Asset Lifecycle Management
Maintains asset information from acquisition to retirement.

## 🚀 Future Enhancements

- Integration with a database such as MySQL.
- User authentication and role-based access control.
- Automated maintenance reminders.
- Asset depreciation calculation.
- Report generation and export functionality.
- Web-based dashboard for asset monitoring.

## 👥 Team Members

| Name | Role |
|---|---|
| Jayanth | Asset Management Module |
| Member 2 | Asset Allocation Module |
| Member 3 | Maintenance and Lifecycle Management |

## 🎓 Academic Information

**Course:** Advanced Object-Oriented Programming (AOOP)  
**Project Title:** Corporate Asset Management System  
**Institution:** KL University

## 📄 License

This project is developed for academic and educational purposes.
