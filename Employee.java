package com.example.hr;

public class Employee {
private String firstName;
private String lastName;
private int employeeID;
private double salary;


/** No-arg constructor: salary starts at 0.0. */
public Employee() {
this.salary = 0.0;
}


/**
* Convenience constructor for optional initialization during tests.
* Kept to aid quick setup; not required by spec.
*/
public Employee(String firstName, String lastName, int employeeID, double salary) {
this.firstName = firstName;
this.lastName = lastName;
this.employeeID = employeeID;
this.salary = salary;
}


// --- Getters & Setters ---
public String getFirstName() { return firstName; }
public void setFirstName(String firstName) { this.firstName = firstName; }


public String getLastName() { return lastName; }
public void setLastName(String lastName) { this.lastName = lastName; }


public int getEmployeeID() { return employeeID; }
public void setEmployeeID(int employeeID) { this.employeeID = employeeID; }


public double getSalary() { return salary; }
public void setSalary(double salary) { this.salary = salary; }


/** Prints all attributes to standard output. */
public void employeeSummary() {
System.out.println("Employee Summary");
System.out.println("-----------------");
System.out.printf("First Name : %s%n", firstName);
System.out.printf("Last Name : %s%n", lastName);
System.out.printf("Employee ID: %d%n", employeeID);
System.out.printf("Salary : %.2f%n", salary);
}
}
