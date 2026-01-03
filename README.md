# Employee Payroll System (Java)

A Java console application that reads employee data from a file, calculates payroll information, and exports the results to a CSV report compatible with Microsoft Excel.

This project demonstrates core Java skills including file I/O, object-oriented programming, and data processing.

---

## Features

- Reads employee data from a text file (`employees.txt`)
- Uses Object-Oriented Programming principles (Employee, PayrollSystem)
- Calculates gross pay based on hours worked and hourly rate
- Exports payroll data to a CSV file (`payroll_report.csv`)
- Generated CSV file can be opened directly in Microsoft Excel

---

## Technologies Used

- Java
- IntelliJ IDEA
- File I/O (Scanner, FileWriter)
- CSV data formatting

---

## Project Structure

src
├── employees.txt
└── main
└── java
├── Main.java
├── Employee.java
└── PayrollSystem.java



---

## Input Format (`employees.txt`)

Each line represents one employee:

EmployeeID,Name,Role,HoursWorked,HourlyRate



Example:
5658845,Alice,Engineer,45,40
4520125,Bob,Technician,38,30



---

## Output

After execution, the program generates a file named:

payroll_report.csv



The CSV file contains the following columns:
- Employee ID
- Name
- Role
- Hours Worked
- Hourly Rate
- Gross Pay

This file can be opened and analyzed using Microsoft Excel or any spreadsheet software.

---

## How to Run

1. Open the project in IntelliJ IDEA
2. Make sure `employees.txt` is located inside the `src` directory
3. Run the `Main.java` file
4. Check the project root directory for `payroll_report.csv`

---

## Sample Console Output

---- PAYROLL REPORT ----
5658845 | Alice | Engineer | Gross Pay: $1800.00
4520125 | Bob | Technician | Gross Pay: $1140.00

payroll_report.csv created successfully.



