package com.lab3.bai1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Bai1Main {

    static final String URL  = "jdbc:sqlserver://localhost:1433;"
            + "databaseName=lab3db;"
            + "encrypt=false;"
            + "trustServerCertificate=true;";
    static final String USER = "sa";
    static final String PASS = "hieu150807";

    public static void main(String[] args) {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        } catch (ClassNotFoundException e) {
            System.out.println("Không tìm thấy driver JDBC: " + e.getMessage());
            return;
        }

        try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {
            System.out.println(">>> Kết nối SQL Server thành công!\n");

            hienThiTatCaNhanVien(conn);
            locPhongBanCoNhieuNhanVien(conn, 2);
            thongKeTheoPhongBan(conn);

        } catch (Exception e) {
            System.out.println("Lỗi: " + e.getMessage());
            e.printStackTrace();
        }
    }
    static void hienThiTatCaNhanVien(Connection conn) throws Exception {
        System.out.println("========================================");
        System.out.println("  DANH SACH NHAN VIEN");
        System.out.println("========================================");
        System.out.printf("%-5s %-20s %-15s %-10s%n",
                "ID", "Tên", "Lương", "Mã PB");
        System.out.println("----------------------------------------");

        String sql = "SELECT id, full_name, salary, dept_id FROM employees_b1";

        try (Statement stmt = conn.createStatement();
             ResultSet rs   = stmt.executeQuery(sql)) {

            while (rs.next()) {
                // Validation: kiểm tra dữ liệu hợp lệ trước khi in
                int    id       = rs.getInt("id");
                String fullName = rs.getString("full_name");
                double salary   = rs.getDouble("salary");
                int    deptId   = rs.getInt("dept_id");

                // AI-suggested validation: đảm bảo dữ liệu không null/âm
                if (fullName == null || fullName.isBlank()) fullName = "(Chưa có tên)";
                if (salary < 0) salary = 0;

                System.out.printf("%-5d %-20s %-15.0f %-10d%n",
                        id, fullName, salary, deptId);
            }
        }
        System.out.println();
    }
    static void locPhongBanCoNhieuNhanVien(Connection conn, int minCount) throws Exception {
        System.out.println("========================================");
        System.out.printf("  PHONG BAN CO SO NHAN VIEN>= %d%n", minCount);
        System.out.println("========================================");
        System.out.printf("%-5s %-20s %-10s%n", "ID PB", "Ten phong ban", "So NV");
        System.out.println("----------------------------------------");

        // Dùng Statement (không tham số động - phù hợp yêu cầu bài 1)
        String sql = "SELECT d.dept_id, d.dept_name, COUNT(e.id) AS so_nv "
                   + "FROM departments d "
                   + "JOIN employees_b1 e ON d.dept_id = e.dept_id "
                   + "GROUP BY d.dept_id, d.dept_name "
                   + "HAVING COUNT(e.id) >= " + minCount;

        try (Statement stmt = conn.createStatement();
             ResultSet rs   = stmt.executeQuery(sql)) {

            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.printf("%-5d %-20s %-10d%n",
                        rs.getInt("dept_id"),
                        rs.getString("dept_name"),
                        rs.getInt("so_nv"));
            }
            if (!found) System.out.println("Khong co phong ban nao thoa dieu kien.");
        }
        System.out.println();
    }
    static void thongKeTheoPhongBan(Connection conn) throws Exception {
        System.out.println("========================================");
        System.out.println("  THONG KE NHAN VIEN THEO PHONG BAN");
        System.out.println("========================================");
        System.out.printf("%-25s %-10s%n", "Ten phong ban", "So NV");
        System.out.println("----------------------------------------");

        String sql = "SELECT d.dept_name, COUNT(e.id) AS so_nv "
                   + "FROM departments d "
                   + "LEFT JOIN employees_b1 e ON d.dept_id = e.dept_id "
                   + "GROUP BY d.dept_name "
                   + "ORDER BY so_nv DESC";

        try (Statement stmt = conn.createStatement();
             ResultSet rs   = stmt.executeQuery(sql)) {

            while (rs.next()) {
                String deptName = rs.getString("dept_name");
                int    soNv     = rs.getInt("so_nv");

                // Validation
                if (deptName == null || deptName.isBlank()) deptName = "(Chua dat ten)";

                System.out.printf("%-25s %-10d%n", deptName, soNv);
            }
        }
        System.out.println();
    }
}
