-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Jan 14, 2026 at 09:05 AM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `office_db`
--

DELIMITER $$
--
-- Procedures
--
CREATE DEFINER=`root`@`localhost` PROCEDURE `AddEmployeeTransaction` (IN `p_name` VARCHAR(255), IN `p_dept_id` INT, IN `p_salary` DECIMAL(10,2), IN `p_email` VARCHAR(255), IN `p_city` VARCHAR(255))   BEGIN
    START TRANSACTION;

    INSERT INTO employees (emp_name, dept_id, salary, email, city)
    VALUES (p_name, p_dept_id, p_salary, p_email, p_city);

    COMMIT;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `CountEmployeesByDept` (IN `p_dept_id` INT, OUT `p_total_count` INT)   BEGIN
    SELECT COUNT(*) INTO p_total_count 
    FROM employees 
    WHERE dept_id = p_dept_id;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `GetAllEmployees` ()   BEGIN 
SELECT * FROM employees; 
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `GetEmployeeByID` (IN `p_emp_id` INT)   BEGIN
    SELECT * FROM employees WHERE emp_id = p_emp_id;
END$$

DELIMITER ;

-- --------------------------------------------------------

--
-- Table structure for table `departments`
--

CREATE TABLE `departments` (
  `dept_id` int(11) NOT NULL,
  `dept_name` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `departments`
--

INSERT INTO `departments` (`dept_id`, `dept_name`) VALUES
(1, 'IT'),
(2, 'HR');

-- --------------------------------------------------------

--
-- Table structure for table `employees`
--

CREATE TABLE `employees` (
  `emp_id` int(11) NOT NULL,
  `emp_name` varchar(50) NOT NULL,
  `dept_id` int(11) DEFAULT NULL,
  `salary` decimal(10,2) DEFAULT NULL,
  `email` varchar(100) DEFAULT NULL,
  `city` varchar(50) DEFAULT 'Colombo'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `employees`
--

INSERT INTO `employees` (`emp_id`, `emp_name`, `dept_id`, `salary`, `email`, `city`) VALUES
(0, 'Transaction User', 2, 90000.00, 'trans@test.com', 'Jaffna'),
(1, 'Yashmi Himansi', 1, 950000.00, 'yashmi@ac.com', 'Colombo'),
(2, 'Nuwanjana', 2, 45000.00, 'nuwa@abc.com', 'Kandy'),
(3, 'Selena Gomaz', 1, 75000.00, 'selena@example.com', 'Kandy'),
(4, 'Parami', 2, 75000.00, 'paramia@example.com', 'Kandy'),
(5, 'Parami', 2, 75000.00, 'parami@example.com', 'Kandy');

--
-- Triggers `employees`
--
DELIMITER $$
CREATE TRIGGER `log_emp_delete` AFTER DELETE ON `employees` FOR EACH ROW BEGIN
    INSERT INTO employee_audit(emp_id, action_type, details)
    VALUES (OLD.emp_id, 'DELETE', CONCAT('Deleted Employee: ', OLD.emp_name));
END
$$
DELIMITER ;
DELIMITER $$
CREATE TRIGGER `log_emp_insert` AFTER INSERT ON `employees` FOR EACH ROW BEGIN 
	INSERT INTO employee_audit(emp_id, action_type, details)
    VALUES
    (NEW.emp_id, 'INSERT', CONCAT('Added Employee', NEW.emp_name));
END
$$
DELIMITER ;
DELIMITER $$
CREATE TRIGGER `log_emp_update` AFTER UPDATE ON `employees` FOR EACH ROW BEGIN 
	INSERT INTO employee_audit(emp_id, action_type, details)
    VALUES
    (NEW.emp_id, 'UPDATE', CONCAT('Updated Salary from', OLD.salary, 'TO', NEW.salary));
END
$$
DELIMITER ;
DELIMITER $$
CREATE TRIGGER `prevent_negative_salary` BEFORE INSERT ON `employees` FOR EACH ROW BEGIN
	IF NEW.salary < 0 THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Error: Salary cannot be negative.';
    END IF;
END
$$
DELIMITER ;

-- --------------------------------------------------------

--
-- Table structure for table `employee_audit`
--

CREATE TABLE `employee_audit` (
  `audit_id` int(11) NOT NULL,
  `emp_id` int(11) DEFAULT NULL,
  `action_type` varchar(50) DEFAULT NULL,
  `action_time` datetime DEFAULT current_timestamp(),
  `details` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `employee_audit`
--

INSERT INTO `employee_audit` (`audit_id`, `emp_id`, `action_type`, `action_time`, `details`) VALUES
(5, 1, 'INSERT', '2026-01-12 00:45:45', 'Added EmployeeYashmi Himansi'),
(6, 2, 'INSERT', '2026-01-12 00:45:45', 'Added EmployeeNuwanjana'),
(7, 3, 'INSERT', '2026-01-13 23:50:05', 'Added EmployeeSelena Gomaz'),
(8, 4, 'INSERT', '2026-01-14 00:59:34', 'Added EmployeeParami'),
(9, 5, 'INSERT', '2026-01-14 01:24:32', 'Added EmployeeParami'),
(10, 1, 'UPDATE', '2026-01-14 01:38:34', 'Updated Salary from50000.00TO950000.00'),
(11, 6, 'INSERT', '2026-01-14 01:49:26', 'Added EmployeeNamali'),
(12, 6, 'DELETE', '2026-01-14 01:49:59', 'Deleted Employee: Namali'),
(13, 0, 'INSERT', '2026-01-14 02:56:50', 'Added EmployeeTransaction User');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `departments`
--
ALTER TABLE `departments`
  ADD PRIMARY KEY (`dept_id`);

--
-- Indexes for table `employees`
--
ALTER TABLE `employees`
  ADD PRIMARY KEY (`emp_id`),
  ADD UNIQUE KEY `email` (`email`),
  ADD KEY `dept_id` (`dept_id`);

--
-- Indexes for table `employee_audit`
--
ALTER TABLE `employee_audit`
  ADD PRIMARY KEY (`audit_id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `employee_audit`
--
ALTER TABLE `employee_audit`
  MODIFY `audit_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=14;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `employees`
--
ALTER TABLE `employees`
  ADD CONSTRAINT `employees_ibfk_1` FOREIGN KEY (`dept_id`) REFERENCES `departments` (`dept_id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
