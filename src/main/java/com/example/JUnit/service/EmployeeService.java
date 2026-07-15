package com.example.JUnit.service;

import com.example.JUnit.model.Employee;

public class EmployeeService {

    public Employee getEmployee() {

        return new Employee(
                101,
                "Venkatesh",
                80000
        );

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

}