-- ================================================
-- CHẠY FILE NÀY TRƯỚC TIÊN TRÊN SQL SERVER
-- ================================================

IF DB_ID('lab3db') IS NULL
BEGIN
    CREATE DATABASE lab3db;
END
GO

USE lab3db;
GO

-- Xóa bảng cũ nếu có (để chạy lại sạch)
IF OBJECT_ID('users',        'U') IS NOT NULL DROP TABLE users;
IF OBJECT_ID('employees',    'U') IS NOT NULL DROP TABLE employees;
IF OBJECT_ID('employees_b1', 'U') IS NOT NULL DROP TABLE employees_b1;
IF OBJECT_ID('departments',  'U') IS NOT NULL DROP TABLE departments;
GO

-- ================================================
-- BÀI 1: departments + employees_b1
-- employees_b1 có cột dept_id (FK) dùng cho Statement/JOIN
-- ================================================
CREATE TABLE departments (
    dept_id   INT IDENTITY(1,1) PRIMARY KEY,
    dept_name NVARCHAR(100) NOT NULL
);

CREATE TABLE employees_b1 (
    id        INT IDENTITY(1,1) PRIMARY KEY,
    full_name NVARCHAR(100) NOT NULL,
    salary    DECIMAL(12,2) DEFAULT 0,
    dept_id   INT,
    CONSTRAINT FK_empb1_dept FOREIGN KEY (dept_id) REFERENCES departments(dept_id)
);

INSERT INTO departments (dept_name) VALUES
(N'Ky thuat'),
(N'Kinh doanh'),
(N'Nhan su'),
(N'Ke toan');

INSERT INTO employees_b1 (full_name, salary, dept_id) VALUES
(N'Nguyen Van An',   15000000, 1),
(N'Tran Thi Binh',   12000000, 1),
(N'Le Van Cuong',    18000000, 2),
(N'Pham Thi Dung',   14000000, 2),
(N'Hoang Van Em',    11000000, 2),
(N'Ngo Thi Phuong',  13000000, 3),
(N'Vu Van Giang',    16000000, 1),
(N'Dang Thi Hoa',    17000000, 4);

-- ================================================
-- BÀI 2: employees (CRUD đầy đủ)
-- Có cột department kiểu text (không FK)
-- ================================================
CREATE TABLE employees (
    id          INT IDENTITY(1,1) PRIMARY KEY,
    emp_code    NVARCHAR(10)  NOT NULL UNIQUE,
    full_name   NVARCHAR(100) NOT NULL,
    email       NVARCHAR(100) NOT NULL,
    phone       NVARCHAR(20)  NULL,
    gender      NVARCHAR(10)  NULL,
    birth_date  DATE          NULL,
    department  NVARCHAR(100) NULL,
    position    NVARCHAR(50)  NULL,
    salary      DECIMAL(12,2) DEFAULT 0,
    created_at  DATETIME      DEFAULT GETDATE(),
    updated_at  DATETIME      DEFAULT GETDATE()
);

INSERT INTO employees (emp_code, full_name, email, phone, gender, birth_date, department, position, salary) VALUES
('EMP001', N'Nguyen Van An',   'an@gmail.com',    '0900000001', 'Male',   '2000-01-10', N'Ky thuat',   N'Lap trinh vien',   15000000),
('EMP002', N'Tran Thi Binh',   'binh@gmail.com',  '0900000002', 'Female', '2001-05-20', N'Ke toan',    N'Ke toan truong',   18000000),
('EMP003', N'Le Van Cuong',    'cuong@gmail.com', '0900000003', 'Male',   '1999-03-15', N'Nhan su',    N'Nhan vien',        11000000);

-- ================================================
-- BÀI 3: users (đăng nhập MVC)
-- ================================================
CREATE TABLE users (
    id        INT IDENTITY(1,1) PRIMARY KEY,
    username  NVARCHAR(50)  NOT NULL UNIQUE,
    password  NVARCHAR(100) NOT NULL,
    full_name NVARCHAR(100) NOT NULL,
    role      NVARCHAR(20)  NOT NULL
);

INSERT INTO users (username, password, full_name, role) VALUES
('admin', 'admin123', N'Quan tri vien', 'admin'),
('user1', 'user123',  N'Nguoi dung 1',  'user');
GO

PRINT '>>> Database lab3db da tao xong! <<<';
