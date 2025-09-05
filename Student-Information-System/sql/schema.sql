-- Database creation
CREATE DATABASE IF NOT EXISTS ajp;
USE ajp;

-- Table for student registration
CREATE TABLE IF NOT EXISTS regform (
  academic_term VARCHAR(20),
  sname         VARCHAR(100),
  enrollment_no VARCHAR(50) PRIMARY KEY,
  gender        VARCHAR(10),
  branch        VARCHAR(50),
  year_val      VARCHAR(20),
  address_val   VARCHAR(255),
  contact       VARCHAR(20),
  email         VARCHAR(100)
);
