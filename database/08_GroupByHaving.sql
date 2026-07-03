-- =========================================================
-- SQL Program 8: GROUP BY & HAVING
-- =========================================================

USE CompanyDB;

-- 1. Count employees per department
SELECT d.dept_name, COUNT(e.emp_id) AS employee_count
FROM Departments d
LEFT JOIN Employees e ON d.dept_id = e.dept_id
GROUP BY d.dept_name;

-- 2. Average salary per department
SELECT d.dept_name, AVG(e.salary) AS avg_salary
FROM Departments d
JOIN Employees e ON d.dept_id = e.dept_id
GROUP BY d.dept_name;

-- 3. Total salary expenditure per department, sorted descending
SELECT d.dept_name, SUM(e.salary) AS total_salary
FROM Departments d
JOIN Employees e ON d.dept_id = e.dept_id
GROUP BY d.dept_name
ORDER BY total_salary DESC;

-- 4. HAVING clause: departments with more than 2 employees
SELECT d.dept_name, COUNT(e.emp_id) AS employee_count
FROM Departments d
JOIN Employees e ON d.dept_id = e.dept_id
GROUP BY d.dept_name
HAVING COUNT(e.emp_id) > 2;

-- 5. HAVING clause: departments where average salary exceeds 70000
SELECT d.dept_name, AVG(e.salary) AS avg_salary
FROM Departments d
JOIN Employees e ON d.dept_id = e.dept_id
GROUP BY d.dept_name
HAVING AVG(e.salary) > 70000;

-- 6. Max and min salary per department
SELECT d.dept_name, MAX(e.salary) AS max_salary, MIN(e.salary) AS min_salary
FROM Departments d
JOIN Employees e ON d.dept_id = e.dept_id
GROUP BY d.dept_name;
