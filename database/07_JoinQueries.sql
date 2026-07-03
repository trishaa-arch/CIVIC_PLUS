-- =========================================================
-- SQL Program 7: JOIN Queries
-- =========================================================

USE CompanyDB;

-- 1. INNER JOIN: employees with their department names
SELECT e.first_name, e.last_name, d.dept_name
FROM Employees e
INNER JOIN Departments d ON e.dept_id = d.dept_id;

-- 2. LEFT JOIN: all employees, with department name if available
SELECT e.first_name, e.last_name, d.dept_name
FROM Employees e
LEFT JOIN Departments d ON e.dept_id = d.dept_id;

-- 3. RIGHT JOIN: all departments, with employees if any
SELECT d.dept_name, e.first_name, e.last_name
FROM Employees e
RIGHT JOIN Departments d ON e.dept_id = d.dept_id;

-- 4. Self JOIN: employees and their managers
SELECT e.first_name AS employee, m.first_name AS manager
FROM Employees e
LEFT JOIN Employees m ON e.manager_id = m.emp_id;

-- 5. JOIN across three tables: employees, departments, and projects
SELECT e.first_name, e.last_name, d.dept_name, p.project_name
FROM Employees e
JOIN Departments d ON e.dept_id = d.dept_id
JOIN Projects p ON p.dept_id = d.dept_id
ORDER BY d.dept_name;

-- 6. CROSS JOIN (Cartesian product) - example only, use with caution
-- SELECT e.first_name, p.project_name FROM Employees e CROSS JOIN Projects p;
