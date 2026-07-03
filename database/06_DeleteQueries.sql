-- =========================================================
-- SQL Program 6: DELETE Queries
-- =========================================================

USE CompanyDB;

-- 1. Delete a specific employee by ID
DELETE FROM Employees
WHERE emp_id = 10;

-- 2. Delete employees matching a condition (salary below threshold)
DELETE FROM Employees
WHERE salary < 50000;

-- 3. Delete records using a subquery
DELETE FROM Projects
WHERE dept_id = (SELECT dept_id FROM Departments WHERE dept_name = 'Marketing')
  AND end_date < '2024-06-01';

-- 4. Delete all rows from a table but keep its structure (TRUNCATE)
-- TRUNCATE TABLE Projects;  -- Uncomment to remove all project records

-- 5. Delete a department (cascades to related projects due to ON DELETE CASCADE)
-- DELETE FROM Departments WHERE dept_name = 'Marketing';

-- Verify remaining data
SELECT * FROM Employees;
SELECT * FROM Projects;
