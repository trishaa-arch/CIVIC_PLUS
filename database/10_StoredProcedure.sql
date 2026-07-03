-- =========================================================
-- SQL Program 10: Stored Procedure
-- =========================================================

USE CompanyDB;

-- 1. Simple stored procedure: get all employees in a given department
DELIMITER //

CREATE PROCEDURE GetEmployeesByDept(IN p_dept_name VARCHAR(50))
BEGIN
    SELECT e.emp_id, e.first_name, e.last_name, e.salary
    FROM Employees e
    JOIN Departments d ON e.dept_id = d.dept_id
    WHERE d.dept_name = p_dept_name;
END //

DELIMITER ;

-- Call the procedure
CALL GetEmployeesByDept('Engineering');


-- 2. Stored procedure with OUT parameter: get total salary for a department
DELIMITER //

CREATE PROCEDURE GetDeptTotalSalary(
    IN  p_dept_name VARCHAR(50),
    OUT p_total DECIMAL(12,2)
)
BEGIN
    SELECT SUM(e.salary) INTO p_total
    FROM Employees e
    JOIN Departments d ON e.dept_id = d.dept_id
    WHERE d.dept_name = p_dept_name;
END //

DELIMITER ;

-- Call the procedure and retrieve the OUT parameter
CALL GetDeptTotalSalary('Engineering', @total);
SELECT @total AS TotalSalary;


-- 3. Stored procedure to give a raise, with input validation
DELIMITER //

CREATE PROCEDURE GiveRaise(
    IN p_emp_id INT,
    IN p_percent DECIMAL(5,2)
)
BEGIN
    IF p_percent <= 0 THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Raise percentage must be greater than zero.';
    ELSE
        UPDATE Employees
        SET salary = salary * (1 + p_percent / 100)
        WHERE emp_id = p_emp_id;
    END IF;
END //

DELIMITER ;

-- Call the procedure
CALL GiveRaise(2, 10.0);
SELECT emp_id, first_name, salary FROM Employees WHERE emp_id = 2;

-- Drop procedures (uncomment if needed)
-- DROP PROCEDURE IF EXISTS GetEmployeesByDept;
-- DROP PROCEDURE IF EXISTS GetDeptTotalSalary;
-- DROP PROCEDURE IF EXISTS GiveRaise;
