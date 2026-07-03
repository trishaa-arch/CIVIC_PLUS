-- =========================================================
-- SQL Program 2: Create Tables
-- =========================================================

USE CompanyDB;

-- Drop tables if they already exist (for a clean re-run)
DROP TABLE IF EXISTS Employees;
DROP TABLE IF EXISTS Departments;
DROP TABLE IF EXISTS Projects;

-- Departments table
CREATE TABLE Departments (
    dept_id      INT PRIMARY KEY AUTO_INCREMENT,
    dept_name    VARCHAR(50) NOT NULL UNIQUE,
    location     VARCHAR(50)
);

-- Employees table (references Departments)
CREATE TABLE Employees (
    emp_id       INT PRIMARY KEY AUTO_INCREMENT,
    first_name   VARCHAR(50) NOT NULL,
    last_name    VARCHAR(50) NOT NULL,
    email        VARCHAR(100) UNIQUE,
    salary       DECIMAL(10, 2) NOT NULL CHECK (salary >= 0),
    hire_date    DATE NOT NULL,
    dept_id      INT,
    manager_id   INT,
    FOREIGN KEY (dept_id) REFERENCES Departments(dept_id) ON DELETE SET NULL,
    FOREIGN KEY (manager_id) REFERENCES Employees(emp_id) ON DELETE SET NULL
);

-- Projects table (references Departments)
CREATE TABLE Projects (
    project_id     INT PRIMARY KEY AUTO_INCREMENT,
    project_name   VARCHAR(100) NOT NULL,
    dept_id        INT,
    budget         DECIMAL(12, 2),
    start_date     DATE,
    end_date       DATE,
    FOREIGN KEY (dept_id) REFERENCES Departments(dept_id) ON DELETE CASCADE
);

-- Verify table structures
DESCRIBE Departments;
DESCRIBE Employees;
DESCRIBE Projects;
