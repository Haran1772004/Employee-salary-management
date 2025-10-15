package com.backend.interview.service;

import com.backend.interview.dao.Employeedao;
import com.backend.interview.model.Employeemodel;

import java.sql.SQLException;
import java.util.ArrayList;

public class EmployeeService {
    private final Employeedao dao = new Employeedao();

    public void addEmployee(Employeemodel emp) throws SQLException {
        dao.insertEmployee(emp);
        System.out.println("✅ Employee added successfully!");
    }

    public void viewEmployees() throws SQLException {
        ArrayList<Employeemodel> list = dao.getAllEmployees();
        if (list.isEmpty()) {
            System.out.println("⚠️ No employees found!");
        } else {
            for (Employeemodel emp : list) {
                System.out.println(emp);
            }
        }
    }

    public void updateEmployee(Employeemodel emp) throws SQLException {
        dao.updateEmployee(emp);
        System.out.println("✅ Employee updated successfully!");
    }

    public void deleteEmployee(int empId) throws SQLException {
        dao.deleteEmployee(empId);
        System.out.println("✅ Employee deleted successfully!");
    }
}
