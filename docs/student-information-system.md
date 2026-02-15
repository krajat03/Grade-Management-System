# Documentation – Grade Management System
##1. Project Structure

```text
GradeManagementSystem/
│
├── README.md
├── src/
│   └── in/
│       └── rj/
│           ├── frame/
│           │   └── GradeManagementSystem.java
│           │
│           ├── grade/
│           │   ├── GradeCalculator.java
│           │   ├── ReportGenerator.java
│           │   ├── StudentData.java
│           │   └── StudentGrade.java
│           │
│           └── input/
│               └── InputUtils.java
│
├── docs/
│   └── student-information-system.md
│
├── example/
│   └── sample-grade-data.txt  
│   └── usage-flow.txt
├── .classpath
├── .project
└── .settings/
```
        
##2. Package Description
#####2.1 in.rj.frame

-> Contains the main class responsible for controlling application flow.

#####Class:

-> GradeManagementSystem

-> Responsibilities:

-> Display menu options

-> Accept user input

-> Navigate between application features

#####2.2 in.rj.grade

-> Handles student data, grade calculations, and report generation.

#####Classes & Responsibilities:

#####i) GradeCalculator

-> Calculates average marks for each student

-> StudentGrade

-> Assigns grades based on average marks

#####ii) ReportGenerator

-> Displays student details

-> Shows averages and grades

-> Identifies top performers

-> Generates performance reports

#####iii) StudentData

-> Stores student names and subject marks

-> Adds new student records

-> Maintains total student count

#####iv) StudentGrade
-> Return suitable grade according to the average

#####4.3 in.rj.input

-> Responsible for validating user inputs.

#####Class:

-> InputUtils

-> Validations Include:

-> Valid menu choices

-> Valid marks range (0–100)

-> Prevention of invalid or unexpected inputs

##3. System Requirements
#####i) Hardware Requirements

-> Any computer capable of running Java

-> Minimum 2 GB RAM

-> Software Requirements

-> Java Development Kit (JDK) 8 or above

-> Any Java-supported IDE:

-> IntelliJ IDEA

-> Eclipse

-> Visual Studio Code

#####ii) Operating System:

-> Windows

-> Linux

-> macOS


##4. Application Architecture

-> The application follows a layered and modular architecture to maintain clarity and separation of concerns.

###Architecture Layers

#####Frame Layer
-> Application entry point and menu handling

#####Grade Layer
-> Student data storage, grade calculation, and report generation

#####Input Layer
-> Input validation utilities

-> This architecture improves maintainability, scalability, and readability of the system.


##5. Functional Modules
###5.1 Add Student Marks

-> Accepts student name

-> Takes marks for five subjects:

-> Mathematics

-> Science

-> English

-> History

-> Computer

-> Validates marks before storing

###5.2 View All Students

-> Displays all student records

-> Shows subject-wise marks and average

-> Uses formatted tabular output

-> Displays message if no records exist

###5.3 Calculate Averages

-> Computes average marks for each student

-> Displays assigned grade based on average

###5.4 Find Top Performers

-> Identifies top 3 students based on average marks

-> Displays rank-wise performance

###5.5 Generate Report

-> Generates a comprehensive performance report including:

-> Total number of students

-> Subject-wise average marks

-> Top-performing students

-> Grade distribution summary

###5.6 Exit

-> Safely terminates the application

###6. Data Handling

-> Student data is stored in-memory using arrays

-> No database or file storage is used

-> Data is lost when the application terminates

###7. Sample Test Data

-> Example student record:

Student Name : Rohit
Mathematics  : 90
Science      : 85
English      : 88
History      : 92
Computer     : 95
Average      : 90.00
Grade        : A+


###8. Limitations

-> No permanent data storage

-> Fixed maximum student limit

-> Console-based interface only

-> Single-user access

