-- =========================================================
-- SQL Program 5: UPDATE Queries
-- =========================================================

USE CompanyDB;

-- 1. Update a single employee's salary
UPDATE Employees
SET salary = 100000.00
WHERE emp_id = 1;

-- 2. Give a 10% raise to all employees in Engineering (dept_id = 1)
UPDATE Employees
SET salary = salary * 1.10
WHERE dept_id = 1;

-- 3. Update multiple columns at once
UPDATE Employees
SET email = 'priya.verma.new@company.com', salary = salary + 5000
WHERE emp_id = 2;

-- 4. Update using a condition based on another table's data (subquery)
UPDATE Employees
SET salary = salary * 1.05
WHERE dept_id = (SELECT dept_id FROM Departments WHERE dept_name = 'Finance');

-- 5. Assign a manager to employees who currently have none
UPDATE Employees
SET manager_id = 1
WHERE manager_id IS NULL AND emp_id != 1;

-- Verify updates
SELECT emp_id, first_name, last_name, salary, manager_id FROM Employees;
