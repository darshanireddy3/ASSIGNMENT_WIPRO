package com.solid;

class Employee {
    private String name;

    public Employee(String name) {
        this.name = name;
    }

    public String getDetails() {
        return "Employee Name: " + name;
    }
}


class EmployeePrinter {
    public void print(Employee employee) {
        System.out.println(employee.getDetails());
    }
}

public class SingleResponsibilityPrinciple {
    public static void main(String[] args) {
        Employee e = new Employee("Darshani");
        EmployeePrinter printer = new EmployeePrinter();
        printer.print(e);
    }
}
