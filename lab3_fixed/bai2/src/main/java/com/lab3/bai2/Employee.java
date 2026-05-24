package com.lab3.bai2;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Employee {
    private String    empCode;
    private String    fullName;
    private String    email;
    private String    phone;
    private String    gender;
    private LocalDate birthDate;
    private String    department;
    private String    position;
    private BigDecimal salary;

    // Getters & Setters
    public String    getEmpCode()    { return empCode; }
    public void      setEmpCode(String empCode)       { this.empCode = empCode; }

    public String    getFullName()   { return fullName; }
    public void      setFullName(String fullName)     { this.fullName = fullName; }

    public String    getEmail()      { return email; }
    public void      setEmail(String email)           { this.email = email; }

    public String    getPhone()      { return phone; }
    public void      setPhone(String phone)           { this.phone = phone; }

    public String    getGender()     { return gender; }
    public void      setGender(String gender)         { this.gender = gender; }

    public LocalDate getBirthDate()  { return birthDate; }
    public void      setBirthDate(LocalDate birthDate){ this.birthDate = birthDate; }

    public String    getDepartment() { return department; }
    public void      setDepartment(String department) { this.department = department; }

    public String    getPosition()   { return position; }
    public void      setPosition(String position)     { this.position = position; }

    public BigDecimal getSalary()    { return salary; }
    public void      setSalary(BigDecimal salary)     { this.salary = salary; }

    @Override
    public String toString() {
        return String.format(
            "Code: %-8s | Tên: %-20s | Email: %-25s | PB: %-12s | Lương: %,.0f",
            empCode, fullName, email, department,
            salary != null ? salary.doubleValue() : 0);
    }
}
