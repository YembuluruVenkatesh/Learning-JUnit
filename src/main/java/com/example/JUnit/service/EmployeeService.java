package com.example.JUnit.service;

import com.example.JUnit.model.Employee;

public class EmployeeService {

    public Employee getEmployee() {
        return new Employee(101, "Venkatesh", 80000);
    }

    public boolean isEligibleForBonus(double salary) {
        return salary >= 50000;
    }

    public String getDepartment() {
        return "IT";
    }

    public String getNullDepartment() {
        return null;
    }

    public int[] getRatings() {
        return new int[]{5,4,5};
    }

    // NEW METHODS

    public int calculateBonus(int salary) {
        return salary / 10;
    }

    public String validateEmployeeName(String name) {

        if(name == null) {
            throw new IllegalArgumentException("Name cannot be null");
        }

        if(name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }

        return name;
    }

    public String getRole(String code) {

        if("DEV".equals(code))
            return "Developer";

        if("QA".equals(code))
            return "Tester";

        if("BA".equals(code))
            return "Business Analyst";

        return "Unknown";
    }

}