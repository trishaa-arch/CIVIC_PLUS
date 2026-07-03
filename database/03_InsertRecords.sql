-- =========================================================
-- SQL Program 3: Insert Records
-- =========================================================

USE CompanyDB;

-- Insert Departments
INSERT INTO Departments (dept_name, location) VALUES
('Engineering', 'Bangalore'),
('Human Resources', 'Mumbai'),
('Sales', 'Delhi'),
('Marketing', 'Pune'),
('Finance', 'Hyderabad');

-- Insert Employees
INSERT INTO Employees (first_name, last_name, email, salary, hire_date, dept_id, manager_id) VALUES
('Arjun', 'Sharma', 'arjun.sharma@company.com', 95000.00, '2019-03-15', 1, NULL),
('Priya', 'Verma', 'priya.verma@company.com', 72000.00, '2020-06-01', 1, 1),
('Rahul', 'Gupta', 'rahul.gupta@company.com', 68000.00, '2021-01-20', 1, 1),
('Sneha', 'Iyer', 'sneha.iyer@company.com', 55000.00, '2018-11-05', 2, NULL),
('Vikram', 'Nair', 'vikram.nair@company.com', 61000.00, '2022-02-14', 2, 4),
('Ananya', 'Das', 'ananya.das@company.com', 78000.00, '2017-08-23', 3, NULL),
('Karan', 'Mehta', 'karan.mehta@company.com', 65000.00, '2020-09-10', 3, 6),
('Divya', 'Rao', 'divya.rao@company.com', 59000.00, '2021-05-30', 4, NULL),
('Aditya', 'Kumar', 'aditya.kumar@company.com', 88000.00, '2016-04-18', 5, NULL),
('Meera', 'Pillai', 'meera.pillai@company.com', 71000.00, '2019-12-01', 5, 9);

-- Insert Projects
INSERT INTO Projects (project_name, dept_id, budget, start_date, end_date) VALUES
('Website Revamp', 1, 500000.00, '2024-01-01', '2024-06-30'),
('Mobile App Launch', 1, 750000.00, '2024-02-15', '2024-12-31'),
('Employee Onboarding Portal', 2, 200000.00, '2024-03-01', '2024-05-31'),
('Q1 Sales Campaign', 3, 300000.00, '2024-01-10', '2024-03-31'),
('Brand Awareness Drive', 4, 450000.00, '2024-04-01', '2024-09-30'),
('Annual Audit', 5, 150000.00, '2024-01-01', '2024-02-28');

-- Verify inserted data
SELECT * FROM Departments;
SELECT * FROM Employees;
SELECT * FROM Projects;
