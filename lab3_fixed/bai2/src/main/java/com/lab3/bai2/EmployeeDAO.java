package com.lab3.bai2;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * EmployeeDAO: thực hiện CRUD với PreparedStatement + SQL Server
 */
public class EmployeeDAO {

    private final String jdbcUrl;
    private final String dbUser;
    private final String dbPass;

    public EmployeeDAO(String jdbcUrl, String dbUser, String dbPass) {
        this.jdbcUrl = jdbcUrl;
        this.dbUser  = dbUser;
        this.dbPass  = dbPass;
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        } catch (ClassNotFoundException ex) {
            throw new RuntimeException("Không tìm thấy JDBC driver!", ex);
        }
    }

    private Connection getConn() throws SQLException {
        return DriverManager.getConnection(jdbcUrl, dbUser, dbPass);
    }

    // -------------------------------------------------------
    // CREATE
    // -------------------------------------------------------
    public boolean insert(Employee e) throws SQLException {
        String sql = "INSERT INTO employees "
                + "(emp_code, full_name, email, phone, gender, birth_date, department, position, salary) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = getConn();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, e.getEmpCode());
            ps.setString(2, e.getFullName());
            ps.setString(3, e.getEmail());
            ps.setString(4, e.getPhone());
            ps.setString(5, e.getGender());
            if (e.getBirthDate() != null)
                ps.setDate(6, Date.valueOf(e.getBirthDate()));
            else
                ps.setNull(6, Types.DATE);
            ps.setString(7, e.getDepartment());
            ps.setString(8, e.getPosition());
            ps.setBigDecimal(9, e.getSalary());

            return ps.executeUpdate() == 1;
        }
    }

    // -------------------------------------------------------
    // READ - danh sách (hỗ trợ tìm theo emp_code hoặc full_name LIKE)
    // -------------------------------------------------------
    public List<Employee> list(String search) throws SQLException {
        String sql = "SELECT emp_code, full_name, email, department, position, salary "
                   + "FROM employees";
        boolean useSearch = (search != null && !search.isBlank());
        if (useSearch)
            sql += " WHERE emp_code LIKE ? OR full_name LIKE ?";
        sql += " ORDER BY emp_code";

        List<Employee> result = new ArrayList<>();
        try (Connection conn = getConn();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            if (useSearch) {
                String q = "%" + search + "%";
                ps.setString(1, q);
                ps.setString(2, q);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Employee e = new Employee();
                    e.setEmpCode(rs.getString("emp_code"));
                    e.setFullName(rs.getString("full_name"));
                    e.setEmail(rs.getString("email"));
                    e.setDepartment(rs.getString("department"));
                    e.setPosition(rs.getString("position"));
                    e.setSalary(rs.getBigDecimal("salary"));
                    result.add(e);
                }
            }
        }
        return result;
    }

    // -------------------------------------------------------
    // READ - chi tiết theo emp_code
    // -------------------------------------------------------
    public Employee findByCode(String code) throws SQLException {
        String sql = "SELECT * FROM employees WHERE emp_code = ?";
        try (Connection conn = getConn();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, code);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Employee e = new Employee();
                    e.setEmpCode(rs.getString("emp_code"));
                    e.setFullName(rs.getString("full_name"));
                    e.setEmail(rs.getString("email"));
                    e.setPhone(rs.getString("phone"));
                    e.setGender(rs.getString("gender"));
                    Date bd = rs.getDate("birth_date");
                    if (bd != null) e.setBirthDate(bd.toLocalDate());
                    e.setDepartment(rs.getString("department"));
                    e.setPosition(rs.getString("position"));
                    e.setSalary(rs.getBigDecimal("salary"));
                    return e;
                }
            }
        }
        return null;
    }

    // -------------------------------------------------------
    // UPDATE
    // -------------------------------------------------------
    public boolean update(Employee e) throws SQLException {
        String sql = "UPDATE employees SET full_name=?, email=?, phone=?, gender=?, "
                + "birth_date=?, department=?, position=?, salary=?, updated_at=GETDATE() "
                + "WHERE emp_code=?";
        try (Connection conn = getConn();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, e.getFullName());
            ps.setString(2, e.getEmail());
            ps.setString(3, e.getPhone());
            ps.setString(4, e.getGender());
            if (e.getBirthDate() != null)
                ps.setDate(5, Date.valueOf(e.getBirthDate()));
            else
                ps.setNull(5, Types.DATE);
            ps.setString(6, e.getDepartment());
            ps.setString(7, e.getPosition());
            ps.setBigDecimal(8, e.getSalary());
            ps.setString(9, e.getEmpCode());

            return ps.executeUpdate() == 1;
        }
    }

    // -------------------------------------------------------
    // DELETE
    // -------------------------------------------------------
    public boolean delete(String code) throws SQLException {
        String sql = "DELETE FROM employees WHERE emp_code = ?";
        try (Connection conn = getConn();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, code);
            return ps.executeUpdate() == 1;
        }
    }
}
