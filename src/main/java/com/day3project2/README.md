# School Management System

A console-based Java application developed using OOP concepts to manage school staff details and salary calculations.

##  Technologies Used
- Java 17
- Maven
- OOP Concepts

##  Features
- Add and manage staff details
- Calculate salaries and taxes
- Display staff information
- Calculate total salary payout

## Staff Types
- Teacher
- AdminStaff
- Principal
- Intern

##  OOP Concepts Used
- Abstract Class
- Inheritance
- Polymorphism
- Encapsulation
- Service Layer

##  Project Structure

```text
src/main/java/com/day3project2
│
├── App.java
├── models
│   ├── Staff.java
│   ├── Teacher.java
│   ├── Principal.java
│   ├── AdminStaff.java
│   └── Intern.java
│
└── services
    └── StaffService.java
```

##  Run the Project

```bash
mvn clean compile
mvn exec:java
```

## Sample Output

```text
Teacher Details
Admin Staff Details
Principal Details
Intern Details

Total Salary Payout = 195000.0
```

##  Author
Kanika