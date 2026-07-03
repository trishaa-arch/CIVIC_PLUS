-- =========================================================
-- SQL Program 9: Views
-- =========================================================

USE CompanyDB;

-- 1. Create a view showing employee details with department name
CREATE OR REPLACE VIEW EmployeeDeptView AS
SELECT e.emp_id, e.first_name, e.last_name, e.salary, d.dept_name, d.location
FROM Employees e
JOIN Departments d ON e.dept_id = d.dept_id;

-- Query the view like a regular table
SELECT * FROM EmployeeDeptView;

-- 2. Create a view for high-earning employees (salary > 70000)
CREATE OR REPLACE VIEW HighEarners AS
SELECT first_name, last_name, salary
FROM Employees
WHERE salary > 70000;

SELECT * FROM HighEarners;

-- 3. Create a view summarizing department statistics
CREATE OR REPLACE VIEW DeptSummary AS
SELECT d.dept_name,
       COUNT(e.emp_id) AS employee_count,
       AVG(e.salary) AS avg_salary,
       SUM(e.salary) AS total_salary
FROM Departments d
LEFT JOIN Employees e ON d.dept_id = e.dept_id
GROUP BY d.dept_name;

SELECT * FROM DeptSummary;

-- 4. Update data through a view (only works if the view is simple/updatable)
-- UPDATE HighEarners SET salary = salary + 1000 WHERE first_name = 'Arjun';

-- 5. Drop a view
-- DROP VIEW IF EXISTS HighEarners;
