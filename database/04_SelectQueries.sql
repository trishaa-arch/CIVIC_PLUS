-- =========================================================
-- SQL Program 4: SELECT Queries
-- =========================================================

USE CompanyDB;

-- 1. Select all columns from Employees
SELECT * FROM Employees;

-- 2. Select specific columns
SELECT first_name, last_name, salary FROM Employees;

-- 3. Select with WHERE clause
SELECT first_name, last_name, salary
FROM Employees
WHERE salary > 70000;

-- 4. Select with multiple conditions (AND / OR)
SELECT first_name, last_name, dept_id, salary
FROM Employees
WHERE salary > 60000 AND dept_id = 1;

-- 5. Select with ORDER BY (descending salary)
SELECT first_name, last_name, salary
FROM Employees
ORDER BY salary DESC;

-- 6. Select with LIMIT (top 3 highest paid employees)
SELECT first_name, last_name, salary
FROM Employees
ORDER BY salary DESC
LIMIT 3;

-- 7. Select with LIKE (names starting with 'A')
SELECT first_name, last_name
FROM Employees
WHERE first_name LIKE 'A%';

-- 8. Select with BETWEEN
SELECT first_name, last_name, salary
FROM Employees
WHERE salary BETWEEN 60000 AND 80000;

-- 9. Select with IN
SELECT first_name, last_name, dept_id
FROM Employees
WHERE dept_id IN (1, 3);

-- 10. Select with IS NULL (employees with no manager)
SELECT first_name, last_name
FROM Employees
WHERE manager_id IS NULL;

-- 11. Select DISTINCT department IDs used by employees
SELECT DISTINCT dept_id FROM Employees;

-- 12. Select with column alias
SELECT first_name AS "First Name", last_name AS "Last Name", salary AS "Annual Salary"
FROM Employees;
