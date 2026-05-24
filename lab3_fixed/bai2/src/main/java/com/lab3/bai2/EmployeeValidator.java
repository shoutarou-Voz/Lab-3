package com.lab3.bai2;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * AI-suggested: Validation dữ liệu Employee
 */
public class EmployeeValidator {

    /**
     * Trả về danh sách lỗi. Nếu rỗng => dữ liệu hợp lệ.
     */
    public static List<String> validate(Employee e) {
        List<String> errors = new ArrayList<>();

        // emp_code: bắt buộc, max 10 ký tự, chỉ chữ/số
        if (e.getEmpCode() == null || e.getEmpCode().isBlank())
            errors.add("Mã NV (emp_code) không được để trống.");
        else if (e.getEmpCode().length() > 10)
            errors.add("Mã NV không quá 10 ký tự.");
        else if (!e.getEmpCode().matches("[A-Za-z0-9]+"))
            errors.add("Mã NV chỉ được chứa chữ cái và chữ số.");

        // full_name: bắt buộc
        if (e.getFullName() == null || e.getFullName().isBlank())
            errors.add("Họ tên không được để trống.");
        else if (e.getFullName().length() > 100)
            errors.add("Họ tên không quá 100 ký tự.");

        // email: bắt buộc, định dạng hợp lệ
        if (e.getEmail() == null || e.getEmail().isBlank())
            errors.add("Email không được để trống.");
        else if (!e.getEmail().matches("^[\\w.+-]+@[\\w-]+\\.[a-zA-Z]{2,}$"))
            errors.add("Email không đúng định dạng.");

        // phone: tùy chọn, nếu có thì phải đúng định dạng VN
        if (e.getPhone() != null && !e.getPhone().isBlank()
                && !e.getPhone().matches("^(0|\\+84)[0-9]{8,10}$"))
            errors.add("Số điện thoại không hợp lệ (VD: 0901234567).");

        // gender
        if (e.getGender() != null && !e.getGender().isBlank()) {
            if (!e.getGender().equalsIgnoreCase("Male")
                    && !e.getGender().equalsIgnoreCase("Female")
                    && !e.getGender().equalsIgnoreCase("Other"))
                errors.add("Giới tính phải là Male, Female hoặc Other.");
        }

        // birth_date: không được trong tương lai, tuổi >= 16
        if (e.getBirthDate() != null) {
            if (e.getBirthDate().isAfter(LocalDate.now()))
                errors.add("Ngày sinh không được là ngày tương lai.");
            else if (LocalDate.now().getYear() - e.getBirthDate().getYear() < 16)
                errors.add("Nhân viên phải đủ 16 tuổi.");
        }

        // salary: không âm
        if (e.getSalary() != null && e.getSalary().compareTo(BigDecimal.ZERO) < 0)
            errors.add("Lương không được âm.");

        return errors;
    }

    /** In danh sách lỗi và trả về true nếu hợp lệ */
    public static boolean printAndCheck(Employee e) {
        List<String> errors = validate(e);
        if (errors.isEmpty()) return true;
        System.out.println(">>> Dữ liệu không hợp lệ:");
        errors.forEach(err -> System.out.println("  - " + err));
        return false;
    }
}
