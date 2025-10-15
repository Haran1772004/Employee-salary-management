package com.backend.interview.dao;

import com.backend.interview.model.Employeemodel;
import com.backend.interview.util.DBconnection;

import java.sql.*;
import java.util.ArrayList;

public class Employeedao {

    public void insertEmployee(Employeemodel emp) throws SQLException {
        String sql = "INSERT INTO employees(emp_id, name, dept, email) VALUES (?, ?, ?, ?)";
        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, emp.getEmpId());
            ps.setString(2, emp.getName());
            ps.setString(3, emp.getDept());
            ps.setString(4, emp.getEmail());
            ps.executeUpdate();
        }
    }

    public ArrayList<Employeemodel> getAllEmployees() throws SQLException {
        ArrayList<Employeemodel> list = new ArrayList<>();
        String sql = "SELECT * FROM employees";
        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Employeemodel(
                        rs.getInt("emp_id"),
                        rs.getString("name"),
                        rs.getString("dept"),
                        rs.getString("email")
                ));
            }
        }
        return list;
    }

    public void updateEmployee(Employeemodel emp) throws SQLException {
        String sql = "UPDATE employees SET name=?, dept=?, email=? WHERE emp_id=?";
        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, emp.getName());
            ps.setString(2, emp.getDept());
            ps.setString(3, emp.getEmail());
            ps.setInt(4, emp.getEmpId());
            ps.executeUpdate();
        }
    }

    public void deleteEmployee(int empId) throws SQLException {
        String sql = "DELETE FROM employees WHERE emp_id=?";
        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, empId);
            ps.executeUpdate();
        }
    }
}
