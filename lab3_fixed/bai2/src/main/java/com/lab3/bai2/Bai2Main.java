package com.lab3.bai2;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

/**
 * Bài 2: Console CRUD Employee dùng JDBC + PreparedStatement
 */
public class Bai2Main {

    static final String URL  = "jdbc:sqlserver://localhost:1433;"
            + "databaseName=lab3db;"
            + "encrypt=false;"
            + "trustServerCertificate=true;";
    static final String USER = "sa";
    static final String PASS = "hieu150807"; // đổi theo password của bạn

    public static void main(String[] args) {
        EmployeeDAO dao = new EmployeeDAO(URL, USER, PASS);
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== EMPLOYEE MENU ===");
            System.out.println("1. Thêm nhân viên");
            System.out.println("2. Danh sách nhân viên");
            System.out.println("3. Xem chi tiết nhân viên");
            System.out.println("4. Cập nhật nhân viên");
            System.out.println("5. Xóa nhân viên");
            System.out.println("6. Thoát");
            System.out.print("Chọn: ");
            String choice = sc.nextLine().trim();

            try {
                switch (choice) {
                    case "1" -> themNhanVien(dao, sc);
                    case "2" -> danhSachNhanVien(dao, sc);
                    case "3" -> chiTietNhanVien(dao, sc);
                    case "4" -> capNhatNhanVien(dao, sc);
                    case "5" -> xoaNhanVien(dao, sc);
                    case "6" -> { System.out.println("Tạm biệt!"); return; }
                    default  -> System.out.println("Lựa chọn không hợp lệ.");
                }
            } catch (Exception ex) {
                System.out.println("Lỗi: " + ex.getMessage());
            }
        }
    }

    // -------------------------------------------------------
    // 1. THÊM NHÂN VIÊN
    // -------------------------------------------------------
    static void themNhanVien(EmployeeDAO dao, Scanner sc) throws Exception {
        System.out.println("\n--- Thêm nhân viên ---");
        Employee e = new Employee();

        System.out.print("Mã NV (emp_code): ");    e.setEmpCode(sc.nextLine().trim());
        System.out.print("Họ tên: ");               e.setFullName(sc.nextLine().trim());
        System.out.print("Email: ");                e.setEmail(sc.nextLine().trim());
        System.out.print("Điện thoại: ");           e.setPhone(sc.nextLine().trim());
        System.out.print("Giới tính (Male/Female/Other): "); e.setGender(sc.nextLine().trim());
        System.out.print("Ngày sinh (YYYY-MM-DD, bỏ qua=Enter): ");
        String bd = sc.nextLine().trim();
        if (!bd.isBlank()) {
            try { e.setBirthDate(LocalDate.parse(bd)); }
            catch (DateTimeParseException ex) { System.out.println("Ngày sinh không đúng định dạng, bỏ qua."); }
        }
        System.out.print("Phòng ban: ");            e.setDepartment(sc.nextLine().trim());
        System.out.print("Chức vụ: ");              e.setPosition(sc.nextLine().trim());
        System.out.print("Lương: ");
        String salStr = sc.nextLine().trim();
        try { e.setSalary(new BigDecimal(salStr)); }
        catch (NumberFormatException ex) { e.setSalary(BigDecimal.ZERO); }

        // Validation
        if (!EmployeeValidator.printAndCheck(e)) return;

        boolean ok = dao.insert(e);
        System.out.println(ok ? "Thêm thành công!" : "Thêm thất bại.");
    }

    // -------------------------------------------------------
    // 2. DANH SÁCH NHÂN VIÊN (tìm kiếm)
    // -------------------------------------------------------
    static void danhSachNhanVien(EmployeeDAO dao, Scanner sc) throws Exception {
        System.out.print("\nTìm kiếm (emp_code/họ tên, Enter=tất cả): ");
        String search = sc.nextLine().trim();
        List<Employee> list = dao.list(search.isBlank() ? null : search);

        if (list.isEmpty()) { System.out.println("Không tìm thấy nhân viên."); return; }

        System.out.println("\n" + "-".repeat(100));
        System.out.printf("%-8s %-20s %-25s %-12s %-15s %s%n",
                "Code", "Họ tên", "Email", "Phòng ban", "Chức vụ", "Lương");
        System.out.println("-".repeat(100));
        for (Employee e : list) {
            System.out.printf("%-8s %-20s %-25s %-12s %-15s %,.0f%n",
                    e.getEmpCode(), e.getFullName(), e.getEmail(),
                    e.getDepartment(), e.getPosition(),
                    e.getSalary() != null ? e.getSalary().doubleValue() : 0);
        }
        System.out.println("-".repeat(100));
        System.out.println("Tổng: " + list.size() + " nhân viên.");
    }

    // -------------------------------------------------------
    // 3. CHI TIẾT NHÂN VIÊN
    // -------------------------------------------------------
    static void chiTietNhanVien(EmployeeDAO dao, Scanner sc) throws Exception {
        System.out.print("\nNhập emp_code: ");
        String code = sc.nextLine().trim();
        Employee e = dao.findByCode(code);
        if (e == null) { System.out.println("Không tìm thấy nhân viên: " + code); return; }

        System.out.println("\n--- Chi tiết nhân viên ---");
        System.out.println("Mã NV    : " + e.getEmpCode());
        System.out.println("Họ tên   : " + e.getFullName());
        System.out.println("Email    : " + e.getEmail());
        System.out.println("Điện thoại: " + e.getPhone());
        System.out.println("Giới tính: " + e.getGender());
        System.out.println("Ngày sinh: " + e.getBirthDate());
        System.out.println("Phòng ban: " + e.getDepartment());
        System.out.println("Chức vụ  : " + e.getPosition());
        System.out.printf ("Lương    : %,.0f%n", e.getSalary() != null ? e.getSalary().doubleValue() : 0);
    }

    // -------------------------------------------------------
    // 4. CẬP NHẬT NHÂN VIÊN
    // -------------------------------------------------------
    static void capNhatNhanVien(EmployeeDAO dao, Scanner sc) throws Exception {
        System.out.print("\nNhập emp_code cần cập nhật: ");
        String code = sc.nextLine().trim();
        Employee e = dao.findByCode(code);
        if (e == null) { System.out.println("Không tìm thấy nhân viên: " + code); return; }

        System.out.println("(Enter = giữ nguyên giá trị hiện tại)");
        System.out.print("Họ tên [" + e.getFullName() + "]: ");
        String tmp = sc.nextLine().trim();
        if (!tmp.isBlank()) e.setFullName(tmp);

        System.out.print("Email [" + e.getEmail() + "]: ");
        tmp = sc.nextLine().trim();
        if (!tmp.isBlank()) e.setEmail(tmp);

        System.out.print("Điện thoại [" + e.getPhone() + "]: ");
        tmp = sc.nextLine().trim();
        if (!tmp.isBlank()) e.setPhone(tmp);

        System.out.print("Giới tính [" + e.getGender() + "]: ");
        tmp = sc.nextLine().trim();
        if (!tmp.isBlank()) e.setGender(tmp);

        System.out.print("Ngày sinh [" + e.getBirthDate() + "]: ");
        tmp = sc.nextLine().trim();
        if (!tmp.isBlank()) {
            try { e.setBirthDate(LocalDate.parse(tmp)); }
            catch (DateTimeParseException ex) { System.out.println("Ngày không hợp lệ, giữ nguyên."); }
        }

        System.out.print("Phòng ban [" + e.getDepartment() + "]: ");
        tmp = sc.nextLine().trim();
        if (!tmp.isBlank()) e.setDepartment(tmp);

        System.out.print("Chức vụ [" + e.getPosition() + "]: ");
        tmp = sc.nextLine().trim();
        if (!tmp.isBlank()) e.setPosition(tmp);

        System.out.print("Lương [" + e.getSalary() + "]: ");
        tmp = sc.nextLine().trim();
        if (!tmp.isBlank()) {
            try { e.setSalary(new BigDecimal(tmp)); }
            catch (NumberFormatException ex) { System.out.println("Lương không hợp lệ, giữ nguyên."); }
        }

        // Validation
        if (!EmployeeValidator.printAndCheck(e)) return;

        boolean ok = dao.update(e);
        System.out.println(ok ? "Cập nhật thành công!" : "Cập nhật thất bại.");
    }

    // -------------------------------------------------------
    // 5. XÓA NHÂN VIÊN (xác nhận)
    // -------------------------------------------------------
    static void xoaNhanVien(EmployeeDAO dao, Scanner sc) throws Exception {
        System.out.print("\nNhập emp_code cần xóa: ");
        String code = sc.nextLine().trim();
        Employee e = dao.findByCode(code);
        if (e == null) { System.out.println("Không tìm thấy nhân viên: " + code); return; }

        System.out.println("Bạn muốn xóa: " + e.getFullName() + " (" + code + ")?");
        System.out.print("Xác nhận (y/n): ");
        String confirm = sc.nextLine().trim();
        if (!confirm.equalsIgnoreCase("y")) { System.out.println("Hủy xóa."); return; }

        boolean ok = dao.delete(code);
        System.out.println(ok ? "Xóa thành công!" : "Xóa thất bại.");
    }
}
