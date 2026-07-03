-- =========================================================
-- SQL Program 1: Create Database
-- =========================================================

-- Check existing databases
SHOW DATABASES;

-- Create a new database
CREATE DATABASE IF NOT EXISTS CompanyDB;

-- Select the database to use
USE CompanyDB;

-- Confirm the current database in use
SELECT DATABASE();

-- Drop database (use with caution, uncomment if needed)
-- DROP DATABASE CompanyDB;
