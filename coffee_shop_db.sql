-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: localhost
-- Generation Time: Jul 07, 2026 at 03:09 AM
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
-- Database: `coffee_shop_db`
--

-- --------------------------------------------------------

--
-- Table structure for table `attendance`
--

CREATE TABLE `attendance` (
  `id` int(11) NOT NULL,
  `employee_id` varchar(20) NOT NULL,
  `attendance_date` date NOT NULL,
  `clock_in` time DEFAULT NULL,
  `clock_out` time DEFAULT NULL,
  `work_hours` decimal(5,2) DEFAULT NULL,
  `status` enum('Present','Absent','Late','Half Day','Holiday') DEFAULT 'Present',
  `notes` text DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp(),
  `updated_at` timestamp NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

--
-- Dumping data for table `attendance`
--

INSERT INTO `attendance` (`id`, `employee_id`, `attendance_date`, `clock_in`, `clock_out`, `work_hours`, `status`, `notes`, `created_at`, `updated_at`) VALUES
(1, 'EMP001', '2026-01-06', '08:00:00', '16:00:00', 8.00, 'Present', NULL, '2026-07-05 15:35:25', '2026-07-05 15:35:25'),
(2, 'EMP002', '2026-01-06', '09:00:00', '17:00:00', 8.00, 'Present', NULL, '2026-07-05 15:35:25', '2026-07-05 15:35:25'),
(3, 'EMP003', '2026-01-06', '12:00:00', '20:00:00', 8.00, 'Present', NULL, '2026-07-05 15:35:25', '2026-07-05 15:35:25'),
(4, 'EMP004', '2026-01-06', '14:00:00', '22:00:00', 8.00, 'Present', NULL, '2026-07-05 15:35:25', '2026-07-05 15:35:25'),
(5, 'EMP005', '2026-01-06', '10:30:00', '18:00:00', 7.50, 'Late', NULL, '2026-07-05 15:35:25', '2026-07-05 15:35:25');

-- --------------------------------------------------------

--
-- Table structure for table `customer`
--

CREATE TABLE `customer` (
  `customerId` int(11) NOT NULL,
  `cardID` varchar(50) NOT NULL,
  `membershipId` varchar(20) NOT NULL,
  `name` varchar(100) NOT NULL,
  `membershipLevel` enum('Regular','Silver','Gold','Platinum') DEFAULT 'Regular',
  `loyaltyPoints` int(11) DEFAULT 0,
  `phoneNumber` varchar(15) DEFAULT NULL,
  `email` varchar(100) DEFAULT NULL,
  `address` text DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp(),
  `updated_at` timestamp NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

--
-- Dumping data for table `customer`
--

INSERT INTO `customer` (`customerId`, `cardID`, `membershipId`, `name`, `membershipLevel`, `loyaltyPoints`, `phoneNumber`, `email`, `address`, `created_at`, `updated_at`) VALUES
(1, 'C001', 'MEM001', 'Budi Santoso', 'Gold', 550, '081234567890', 'budi@email.com', 'Jl. Merdeka No. 1, Jakarta', '2026-07-05 15:35:25', '2026-07-05 15:35:25'),
(2, 'C002', 'MEM002', 'Siti Rahayu', 'Silver', 250, '081298765432', 'siti@email.com', 'Jl. Sudirman No. 10, Bandung', '2026-07-05 15:35:25', '2026-07-05 15:35:25'),
(3, 'C003', 'MEM003', 'Agus Wijaya', 'Platinum', 1200, '081356789012', 'agus@email.com', 'Jl. Gatot Subroto No. 5, Surabaya', '2026-07-05 15:35:25', '2026-07-05 15:35:25'),
(4, 'C004', 'MEM004', 'Dewi Lestari', 'Regular', 50, '081345678901', 'dewi@email.com', 'Jl. Diponegoro No. 20, Yogyakarta', '2026-07-05 15:35:25', '2026-07-05 15:35:25'),
(5, 'C005', 'MEM005', 'Rudi Hermawan', 'Silver', 300, '081378901234', 'rudi@email.com', 'Jl. Ahmad Yani No. 15, Semarang', '2026-07-05 15:35:25', '2026-07-05 15:35:25'),
(6, '123', '321', 'y', 'Regular', 50, NULL, NULL, NULL, '2026-07-06 07:04:39', '2026-07-06 07:04:39'),
(9, '654', '777', 'f', 'Regular', 50, NULL, NULL, NULL, '2026-07-06 08:01:27', '2026-07-06 08:01:27'),
(10, '008', 'MEM098', 'sa', 'Regular', 50, NULL, NULL, NULL, '2026-07-06 08:13:29', '2026-07-06 08:13:29'),
(11, '969', 'MEM555', 'gh', 'Regular', 50, NULL, NULL, NULL, '2026-07-06 08:27:16', '2026-07-06 08:27:16'),
(12, '48932', 'MEM1213', 'su', 'Regular', 100, NULL, NULL, NULL, '2026-07-06 08:35:16', '2026-07-06 08:35:16'),
(15, '67767', 'MEM67', 'evan', 'Platinum', 1003, NULL, NULL, NULL, '2026-07-06 08:44:52', '2026-07-06 14:50:26');

-- --------------------------------------------------------

--
-- Table structure for table `discount`
--

CREATE TABLE `discount` (
  `id` int(11) NOT NULL,
  `discount_code` varchar(20) NOT NULL,
  `discount_name` varchar(100) NOT NULL,
  `discount_type` enum('Percentage','Fixed') NOT NULL,
  `discount_value` decimal(12,2) NOT NULL,
  `min_purchase` decimal(12,2) DEFAULT 0.00,
  `start_date` date NOT NULL,
  `end_date` date NOT NULL,
  `isActive` tinyint(1) DEFAULT 1,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp(),
  `updated_at` timestamp NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

--
-- Dumping data for table `discount`
--

INSERT INTO `discount` (`id`, `discount_code`, `discount_name`, `discount_type`, `discount_value`, `min_purchase`, `start_date`, `end_date`, `isActive`, `created_at`, `updated_at`) VALUES
(1, 'NEWYEAR25', 'New Year 25% Off', 'Percentage', 25.00, 50000.00, '2026-01-01', '2026-01-31', 1, '2026-07-05 15:35:25', '2026-07-05 15:35:25'),
(2, 'WEEKEND10', 'Weekend Special 10%', 'Percentage', 10.00, 30000.00, '2026-01-06', '2026-12-31', 1, '2026-07-05 15:35:25', '2026-07-05 15:35:25'),
(3, 'LOYALTY50', 'Loyalty Discount Rp 50k', 'Fixed', 50000.00, 200000.00, '2026-01-01', '2026-12-31', 1, '2026-07-05 15:35:25', '2026-07-05 15:35:25');

-- --------------------------------------------------------

--
-- Table structure for table `employee`
--

CREATE TABLE `employee` (
  `id` int(11) NOT NULL,
  `cardID` varchar(50) NOT NULL,
  `employeeId` varchar(20) NOT NULL,
  `username` varchar(50) DEFAULT NULL,
  `password` varchar(100) DEFAULT NULL,
  `name` varchar(100) NOT NULL,
  `position` enum('Manager','Barista','Cashier','Cleaner','Supervisor') NOT NULL,
  `salary` decimal(12,2) DEFAULT 0.00,
  `phoneNumber` varchar(15) DEFAULT NULL,
  `email` varchar(100) DEFAULT NULL,
  `address` text DEFAULT NULL,
  `hireDate` date DEFAULT NULL,
  `isActive` tinyint(1) DEFAULT 1,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp(),
  `updated_at` timestamp NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

--
-- Dumping data for table `employee`
--

INSERT INTO `employee` (`id`, `cardID`, `employeeId`, `username`, `password`, `name`, `position`, `salary`, `phoneNumber`, `email`, `address`, `hireDate`, `isActive`, `created_at`, `updated_at`) VALUES
(1, 'E001', 'EMP001', 'maria', 'maria123', 'Maria Susanti', 'Manager', 8500000.00, '081567890123', 'maria@coffee.com', 'Jl. Pahlawan No. 3, Jakarta', '2023-01-15', 1, '2026-07-05 15:35:25', '2026-07-06 22:24:32'),
(2, 'E002', 'EMP002', 'joko', 'joko123', 'Joko Pratomo', 'Barista', 4500000.00, '081678901234', 'joko@coffee.com', 'Jl. Pemuda No. 7, Bandung', '2023-03-01', 1, '2026-07-05 15:35:25', '2026-07-06 22:24:33'),
(3, 'E003', 'EMP003', 'lisa', 'lisa123', 'Lisa Permata', 'Barista', 4500000.00, '081789012345', 'lisa@coffee.com', 'Jl. Kartini No. 12, Surabaya', '2023-05-20', 1, '2026-07-05 15:35:25', '2026-07-06 22:24:33'),
(4, 'E004', 'EMP004', 'anton', 'anton123', 'Anton Sudrajat', 'Cashier', 4000000.00, '081890123456', 'anton@coffee.com', 'Jl. Sisingamangaraja No. 8, Jakarta', '2023-06-10', 1, '2026-07-05 15:35:25', '2026-07-06 22:24:33'),
(5, 'E005', 'EMP005', 'rina', 'rina123', 'Rina Anggraeni', 'Supervisor', 6000000.00, '081901234567', 'rina@coffee.com', 'Jl. Soekarno-Hatta No. 25, Bandung', '2023-02-01', 1, '2026-07-05 15:35:25', '2026-07-06 22:24:33'),
(6, '2515', 'EMP006', NULL, NULL, 'evan', 'Manager', 480000.00, NULL, NULL, NULL, NULL, 1, '2026-07-06 09:03:36', '2026-07-06 13:49:59'),
(9, '0098', 'EMP069', NULL, NULL, 'abi', 'Manager', 1200000.00, NULL, NULL, NULL, NULL, 1, '2026-07-06 14:09:53', '2026-07-06 14:11:26');

-- --------------------------------------------------------

--
-- Table structure for table `feedback`
--

CREATE TABLE `feedback` (
  `id` int(11) NOT NULL,
  `customer_id` int(11) DEFAULT NULL,
  `transaction_id` int(11) DEFAULT NULL,
  `rating` int(11) DEFAULT NULL CHECK (`rating` between 1 and 5),
  `comment` text DEFAULT NULL,
  `feedback_date` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

--
-- Dumping data for table `feedback`
--

INSERT INTO `feedback` (`id`, `customer_id`, `transaction_id`, `rating`, `comment`, `feedback_date`) VALUES
(1, 1, 1, 5, 'Excellent service and great coffee!', '2026-07-05 15:35:25'),
(2, 2, 2, 4, 'Good coffee, nice ambiance', '2026-07-05 15:35:25'),
(3, 3, 3, 5, 'Best espresso in town!', '2026-07-05 15:35:25'),
(4, 4, 5, 4, 'Matcha latte was delicious', '2026-07-05 15:35:25'),
(5, 5, 6, 3, 'Iced americano could be stronger', '2026-07-05 15:35:25');

-- --------------------------------------------------------

--
-- Table structure for table `inventory`
--

CREATE TABLE `inventory` (
  `id` int(11) NOT NULL,
  `product_code` varchar(20) DEFAULT NULL,
  `ingredient_name` varchar(100) NOT NULL,
  `quantity` decimal(12,2) NOT NULL,
  `unit` enum('gram','ml','kg','liter','piece','pack') NOT NULL,
  `supplier` varchar(100) DEFAULT NULL,
  `reorder_level` decimal(12,2) DEFAULT 0.00,
  `last_restock` date DEFAULT NULL,
  `expiry_date` date DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp(),
  `updated_at` timestamp NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

--
-- Dumping data for table `inventory`
--

INSERT INTO `inventory` (`id`, `product_code`, `ingredient_name`, `quantity`, `unit`, `supplier`, `reorder_level`, `last_restock`, `expiry_date`, `created_at`, `updated_at`) VALUES
(1, 'PRD001', 'Coffee Beans Arabica', 50.00, 'kg', 'Java Coffee Supplier', 10.00, '2026-01-01', '2026-06-30', '2026-07-05 15:35:25', '2026-07-05 15:35:25'),
(2, 'PRD001', 'Milk Fresh', 100.00, 'liter', 'Dairy Farm Indonesia', 20.00, '2026-01-05', '2026-01-15', '2026-07-05 15:35:25', '2026-07-05 15:35:25'),
(3, 'PRD002', 'Coffee Beans Arabica', 50.00, 'kg', 'Java Coffee Supplier', 10.00, '2026-01-01', '2026-06-30', '2026-07-05 15:35:25', '2026-07-05 15:35:25'),
(4, 'PRD002', 'Milk Fresh', 100.00, 'liter', 'Dairy Farm Indonesia', 20.00, '2026-01-05', '2026-01-15', '2026-07-05 15:35:25', '2026-07-05 15:35:25'),
(5, 'PRD003', 'Coffee Beans Arabica', 50.00, 'kg', 'Java Coffee Supplier', 10.00, '2026-01-01', '2026-06-30', '2026-07-05 15:35:25', '2026-07-05 15:35:25'),
(6, 'PRD003', 'Milk Fresh', 100.00, 'liter', 'Dairy Farm Indonesia', 20.00, '2026-01-05', '2026-01-15', '2026-07-05 15:35:25', '2026-07-05 15:35:25'),
(7, 'PRD004', 'Matcha Powder', 10.00, 'kg', 'Tea Garden Supply', 2.00, '2026-01-03', '2026-06-30', '2026-07-05 15:35:25', '2026-07-05 15:35:25'),
(8, 'PRD004', 'Milk Fresh', 50.00, 'liter', 'Dairy Farm Indonesia', 10.00, '2026-01-05', '2026-01-15', '2026-07-05 15:35:25', '2026-07-05 15:35:25'),
(9, 'PRD005', 'Flour', 25.00, 'kg', 'Bake Ingredients Inc', 5.00, '2026-01-02', '2026-06-30', '2026-07-05 15:35:25', '2026-07-05 15:35:25'),
(10, 'PRD005', 'Chocolate', 15.00, 'kg', 'Bake Ingredients Inc', 3.00, '2026-01-02', '2026-06-30', '2026-07-05 15:35:25', '2026-07-05 15:35:25');

-- --------------------------------------------------------

--
-- Table structure for table `payment_log`
--

CREATE TABLE `payment_log` (
  `id` int(11) NOT NULL,
  `transaction_id` int(11) NOT NULL,
  `payment_amount` decimal(12,2) NOT NULL,
  `payment_method` enum('Cash','Credit Card','E-Wallet','Debit Card') NOT NULL,
  `payment_status` enum('Paid','Failed','Pending') DEFAULT 'Pending',
  `payment_reference` varchar(100) DEFAULT NULL,
  `payment_date` timestamp NOT NULL DEFAULT current_timestamp(),
  `notes` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- --------------------------------------------------------

--
-- Table structure for table `product`
--

CREATE TABLE `product` (
  `productCode` varchar(20) NOT NULL,
  `productName` varchar(100) NOT NULL,
  `category` enum('Coffee','Tea','Non-Coffee','Snack','Pastry','Beverage') NOT NULL,
  `price` decimal(12,2) NOT NULL,
  `stock` int(11) DEFAULT 0,
  `size` enum('Small','Medium','Large','Regular') DEFAULT 'Regular',
  `description` text DEFAULT NULL,
  `isAvailable` tinyint(1) DEFAULT 1,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp(),
  `updated_at` timestamp NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

--
-- Dumping data for table `product`
--

INSERT INTO `product` (`productCode`, `productName`, `category`, `price`, `stock`, `size`, `description`, `isAvailable`, `created_at`, `updated_at`) VALUES
('PRD001', 'Espresso', 'Coffee', 25000.00, 100, 'Small', 'Strong and bold espresso shot', 1, '2026-07-05 15:35:25', '2026-07-05 15:35:25'),
('PRD002', 'Cappuccino', 'Coffee', 35000.00, 79, 'Medium', 'Classic cappuccino with perfect foam', 1, '2026-07-05 15:35:25', '2026-07-06 14:50:26'),
('PRD003', 'Latte', 'Coffee', 38000.00, 75, 'Medium', 'Smooth and creamy latte', 1, '2026-07-05 15:35:25', '2026-07-05 15:35:25'),
('PRD004', 'Matcha Latte', 'Non-Coffee', 40000.00, 50, 'Medium', 'Japanese green tea latte', 1, '2026-07-05 15:35:25', '2026-07-05 15:35:25'),
('PRD005', 'Chocolate Croissant', 'Pastry', 18000.00, 40, 'Regular', 'Buttery and flaky croissant with chocolate', 1, '2026-07-05 15:35:25', '2026-07-05 15:35:25'),
('PRD006', 'Iced Americano', 'Coffee', 28000.00, 90, 'Large', 'Refreshing iced americano', 1, '2026-07-05 15:35:25', '2026-07-05 15:35:25'),
('PRD007', 'Green Tea', 'Tea', 22000.00, 11, 'Regular', 'Premium Japanese green tea', 1, '2026-07-05 15:35:25', '2026-07-06 14:52:07'),
('PRD008', 'Cheesecake Slice', 'Snack', 35000.00, 30, 'Regular', 'Creamy New York style cheesecake', 1, '2026-07-05 15:35:25', '2026-07-05 15:35:25'),
('PRD009', 'Caramel Macchiato', 'Coffee', 42000.00, 45, 'Medium', 'Sweet caramel macchiato with vanilla', 1, '2026-07-05 15:35:25', '2026-07-05 15:35:25'),
('PRD010', 'Mango Smoothie', 'Beverage', 32000.00, 35, 'Large', 'Refreshing mango smoothie', 1, '2026-07-05 15:35:25', '2026-07-05 15:35:25');

-- --------------------------------------------------------

--
-- Table structure for table `product_ingredients`
--

CREATE TABLE `product_ingredients` (
  `id` int(11) NOT NULL,
  `product_code` varchar(20) NOT NULL,
  `inventory_id` int(11) NOT NULL,
  `quantity_needed` decimal(12,2) NOT NULL,
  `unit` enum('gram','ml','kg','liter','piece','pack') NOT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- --------------------------------------------------------

--
-- Table structure for table `shift_schedule`
--

CREATE TABLE `shift_schedule` (
  `id` int(11) NOT NULL,
  `employee_id` varchar(20) NOT NULL,
  `shift_date` date NOT NULL,
  `shift_start` time NOT NULL,
  `shift_end` time NOT NULL,
  `shift_type` enum('Morning','Afternoon','Evening','Night') NOT NULL,
  `notes` text DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp(),
  `updated_at` timestamp NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

--
-- Dumping data for table `shift_schedule`
--

INSERT INTO `shift_schedule` (`id`, `employee_id`, `shift_date`, `shift_start`, `shift_end`, `shift_type`, `notes`, `created_at`, `updated_at`) VALUES
(1, 'EMP001', '2026-01-06', '08:00:00', '16:00:00', 'Morning', NULL, '2026-07-05 15:35:25', '2026-07-05 15:35:25'),
(2, 'EMP002', '2026-01-06', '09:00:00', '17:00:00', 'Morning', NULL, '2026-07-05 15:35:25', '2026-07-05 15:35:25'),
(3, 'EMP003', '2026-01-06', '12:00:00', '20:00:00', 'Afternoon', NULL, '2026-07-05 15:35:25', '2026-07-05 15:35:25'),
(4, 'EMP004', '2026-01-06', '14:00:00', '22:00:00', 'Evening', NULL, '2026-07-05 15:35:25', '2026-07-05 15:35:25'),
(5, 'EMP005', '2026-01-06', '10:00:00', '18:00:00', 'Morning', NULL, '2026-07-05 15:35:25', '2026-07-05 15:35:25');

-- --------------------------------------------------------

--
-- Table structure for table `transaction`
--

CREATE TABLE `transaction` (
  `id` int(11) NOT NULL,
  `customer_id` int(11) DEFAULT NULL,
  `product_code` varchar(20) DEFAULT NULL,
  `employee_id` varchar(20) DEFAULT NULL,
  `total_amount` decimal(12,2) NOT NULL,
  `tax` decimal(12,2) DEFAULT 0.00,
  `discount` decimal(12,2) DEFAULT 0.00,
  `final_amount` decimal(12,2) NOT NULL,
  `payment_method` enum('Cash','Credit Card','E-Wallet','Debit Card') NOT NULL,
  `quantity` int(11) NOT NULL,
  `status` enum('Pending','Completed','Cancelled','Processing') DEFAULT 'Pending',
  `loyalty_points_earned` int(11) DEFAULT 0,
  `notes` text DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp(),
  `updated_at` timestamp NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

--
-- Dumping data for table `transaction`
--

INSERT INTO `transaction` (`id`, `customer_id`, `product_code`, `employee_id`, `total_amount`, `tax`, `discount`, `final_amount`, `payment_method`, `quantity`, `status`, `loyalty_points_earned`, `notes`, `created_at`, `updated_at`) VALUES
(1, 1, 'PRD002', 'EMP002', 35000.00, 3850.00, 0.00, 38850.00, 'Cash', 1, 'Completed', 3, 'Regular customer', '2026-07-05 15:35:25', '2026-07-05 15:35:25'),
(2, 2, 'PRD003', 'EMP003', 38000.00, 4180.00, 0.00, 42180.00, 'E-Wallet', 1, 'Completed', 3, 'First order', '2026-07-05 15:35:25', '2026-07-05 15:35:25'),
(3, 3, 'PRD001', 'EMP002', 25000.00, 2750.00, 0.00, 27750.00, 'Credit Card', 1, 'Completed', 2, 'Good service', '2026-07-05 15:35:25', '2026-07-05 15:35:25'),
(4, 1, 'PRD005', 'EMP004', 18000.00, 1980.00, 0.00, 19980.00, 'Cash', 1, 'Completed', 1, '', '2026-07-05 15:35:25', '2026-07-05 15:35:25'),
(5, 4, 'PRD004', 'EMP003', 40000.00, 4400.00, 0.00, 44400.00, 'E-Wallet', 1, 'Completed', 4, '', '2026-07-05 15:35:25', '2026-07-05 15:35:25'),
(6, 5, 'PRD006', 'EMP002', 28000.00, 3080.00, 0.00, 31080.00, 'Cash', 1, 'Completed', 2, '', '2026-07-05 15:35:25', '2026-07-05 15:35:25'),
(7, 2, 'PRD008', 'EMP004', 35000.00, 3850.00, 0.00, 38850.00, 'Credit Card', 1, 'Completed', 3, '', '2026-07-05 15:35:25', '2026-07-05 15:35:25'),
(8, 3, 'PRD009', 'EMP003', 42000.00, 4620.00, 0.00, 46620.00, 'E-Wallet', 1, 'Completed', 4, '', '2026-07-05 15:35:25', '2026-07-05 15:35:25'),
(10, 4, 'PRD010', 'EMP003', 32000.00, 3520.00, 0.00, 35520.00, 'Cash', 1, 'Completed', 3, '', '2026-07-05 15:35:25', '2026-07-05 15:35:25'),
(11, 15, 'PRD002', 'EMP004', 35000.00, 0.11, 0.00, 38850.00, 'Cash', 1, 'Completed', 3, NULL, '2026-07-06 14:50:26', '2026-07-06 14:50:26');

-- --------------------------------------------------------

--
-- Table structure for table `transaction_detail`
--

CREATE TABLE `transaction_detail` (
  `id` int(11) NOT NULL,
  `transaction_id` int(11) NOT NULL,
  `product_code` varchar(20) NOT NULL,
  `quantity` int(11) NOT NULL,
  `price_per_unit` decimal(12,2) NOT NULL,
  `subtotal` decimal(12,2) NOT NULL,
  `notes` text DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

--
-- Dumping data for table `transaction_detail`
--

INSERT INTO `transaction_detail` (`id`, `transaction_id`, `product_code`, `quantity`, `price_per_unit`, `subtotal`, `notes`, `created_at`) VALUES
(1, 1, 'PRD002', 1, 35000.00, 35000.00, NULL, '2026-07-05 15:35:25'),
(2, 2, 'PRD003', 1, 38000.00, 38000.00, NULL, '2026-07-05 15:35:25'),
(3, 3, 'PRD001', 1, 25000.00, 25000.00, NULL, '2026-07-05 15:35:25'),
(4, 4, 'PRD005', 1, 18000.00, 18000.00, NULL, '2026-07-05 15:35:25'),
(5, 5, 'PRD004', 1, 40000.00, 40000.00, NULL, '2026-07-05 15:35:25'),
(6, 6, 'PRD006', 1, 28000.00, 28000.00, NULL, '2026-07-05 15:35:25'),
(7, 7, 'PRD008', 1, 35000.00, 35000.00, NULL, '2026-07-05 15:35:25'),
(8, 8, 'PRD009', 1, 42000.00, 42000.00, NULL, '2026-07-05 15:35:25'),
(10, 10, 'PRD010', 1, 32000.00, 32000.00, NULL, '2026-07-05 15:35:25');

-- --------------------------------------------------------

--
-- Stand-in structure for view `view_customer_loyalty`
-- (See below for the actual view)
--
CREATE TABLE `view_customer_loyalty` (
`customerId` int(11)
,`membershipId` varchar(20)
,`name` varchar(100)
,`membershipLevel` enum('Regular','Silver','Gold','Platinum')
,`loyaltyPoints` int(11)
,`total_transactions` bigint(21)
,`total_spent` decimal(34,2)
,`avg_transaction_value` decimal(16,6)
);

-- --------------------------------------------------------

--
-- Stand-in structure for view `view_daily_sales`
-- (See below for the actual view)
--
CREATE TABLE `view_daily_sales` (
`transaction_date` date
,`total_transactions` bigint(21)
,`total_sales_before_tax` decimal(34,2)
,`total_tax` decimal(34,2)
,`total_discount` decimal(34,2)
,`total_sales_after_tax` decimal(34,2)
,`total_loyalty_points_given` decimal(32,0)
);

-- --------------------------------------------------------

--
-- Stand-in structure for view `view_employee_performance`
-- (See below for the actual view)
--
CREATE TABLE `view_employee_performance` (
`employeeId` varchar(20)
,`name` varchar(100)
,`position` enum('Manager','Barista','Cashier','Cleaner','Supervisor')
,`transactions_handled` bigint(21)
,`total_sales_handled` decimal(34,2)
,`avg_transaction_amount` decimal(16,6)
,`unique_customers_served` bigint(21)
);

-- --------------------------------------------------------

--
-- Stand-in structure for view `view_inventory_status`
-- (See below for the actual view)
--
CREATE TABLE `view_inventory_status` (
`productCode` varchar(20)
,`productName` varchar(100)
,`stock` int(11)
,`needs_restock` int(1)
,`total_sold_this_month` decimal(32,0)
,`estimated_days_remaining` decimal(16,4)
);

-- --------------------------------------------------------

--
-- Stand-in structure for view `view_top_products`
-- (See below for the actual view)
--
CREATE TABLE `view_top_products` (
`productCode` varchar(20)
,`productName` varchar(100)
,`category` enum('Coffee','Tea','Non-Coffee','Snack','Pastry','Beverage')
,`total_quantity_sold` decimal(32,0)
,`total_revenue` decimal(34,2)
,`number_of_transactions` bigint(21)
);

-- --------------------------------------------------------

--
-- Structure for view `view_customer_loyalty`
--
DROP TABLE IF EXISTS `view_customer_loyalty`;

CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `view_customer_loyalty`  AS SELECT `c`.`customerId` AS `customerId`, `c`.`membershipId` AS `membershipId`, `c`.`name` AS `name`, `c`.`membershipLevel` AS `membershipLevel`, `c`.`loyaltyPoints` AS `loyaltyPoints`, count(`t`.`id`) AS `total_transactions`, sum(`t`.`final_amount`) AS `total_spent`, avg(`t`.`final_amount`) AS `avg_transaction_value` FROM (`customer` `c` left join `transaction` `t` on(`c`.`customerId` = `t`.`customer_id` and `t`.`status` = 'Completed')) GROUP BY `c`.`customerId`, `c`.`membershipId`, `c`.`name`, `c`.`membershipLevel`, `c`.`loyaltyPoints` ORDER BY `c`.`loyaltyPoints` DESC ;

-- --------------------------------------------------------

--
-- Structure for view `view_daily_sales`
--
DROP TABLE IF EXISTS `view_daily_sales`;

CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `view_daily_sales`  AS SELECT cast(`t`.`created_at` as date) AS `transaction_date`, count(`t`.`id`) AS `total_transactions`, sum(`t`.`total_amount`) AS `total_sales_before_tax`, sum(`t`.`tax`) AS `total_tax`, sum(`t`.`discount`) AS `total_discount`, sum(`t`.`final_amount`) AS `total_sales_after_tax`, sum(`t`.`loyalty_points_earned`) AS `total_loyalty_points_given` FROM `transaction` AS `t` WHERE `t`.`status` = 'Completed' GROUP BY cast(`t`.`created_at` as date) ORDER BY cast(`t`.`created_at` as date) DESC ;

-- --------------------------------------------------------

--
-- Structure for view `view_employee_performance`
--
DROP TABLE IF EXISTS `view_employee_performance`;

CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `view_employee_performance`  AS SELECT `e`.`employeeId` AS `employeeId`, `e`.`name` AS `name`, `e`.`position` AS `position`, count(`t`.`id`) AS `transactions_handled`, sum(`t`.`final_amount`) AS `total_sales_handled`, avg(`t`.`final_amount`) AS `avg_transaction_amount`, count(distinct `t`.`customer_id`) AS `unique_customers_served` FROM (`employee` `e` left join `transaction` `t` on(`e`.`employeeId` = `t`.`employee_id` and `t`.`status` = 'Completed')) GROUP BY `e`.`employeeId`, `e`.`name`, `e`.`position` ORDER BY sum(`t`.`final_amount`) DESC ;

-- --------------------------------------------------------

--
-- Structure for view `view_inventory_status`
--
DROP TABLE IF EXISTS `view_inventory_status`;

CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `view_inventory_status`  AS SELECT `p`.`productCode` AS `productCode`, `p`.`productName` AS `productName`, `p`.`stock` AS `stock`, CASE WHEN `p`.`stock` < 20 THEN 1 ELSE 0 END AS `needs_restock`, coalesce(sum(`t`.`quantity`),0) AS `total_sold_this_month`, CASE WHEN coalesce(sum(`t`.`quantity`),0) = 0 THEN NULL ELSE `p`.`stock`/ coalesce(sum(`t`.`quantity`),1) * 30 END AS `estimated_days_remaining` FROM (`product` `p` left join `transaction` `t` on(`p`.`productCode` = `t`.`product_code` and `t`.`status` = 'Completed' and month(`t`.`created_at`) = month(curdate()))) GROUP BY `p`.`productCode`, `p`.`productName`, `p`.`stock` ;

-- --------------------------------------------------------

--
-- Structure for view `view_top_products`
--
DROP TABLE IF EXISTS `view_top_products`;

CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `view_top_products`  AS SELECT `p`.`productCode` AS `productCode`, `p`.`productName` AS `productName`, `p`.`category` AS `category`, sum(`t`.`quantity`) AS `total_quantity_sold`, sum(`t`.`final_amount`) AS `total_revenue`, count(`t`.`id`) AS `number_of_transactions` FROM (`product` `p` join `transaction` `t` on(`p`.`productCode` = `t`.`product_code`)) WHERE `t`.`status` = 'Completed' GROUP BY `p`.`productCode`, `p`.`productName`, `p`.`category` ORDER BY sum(`t`.`final_amount`) DESC LIMIT 0, 10 ;

--
-- Indexes for dumped tables
--

--
-- Indexes for table `attendance`
--
ALTER TABLE `attendance`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `unique_attendance` (`employee_id`,`attendance_date`),
  ADD KEY `idx_employee` (`employee_id`),
  ADD KEY `idx_date` (`attendance_date`);

--
-- Indexes for table `customer`
--
ALTER TABLE `customer`
  ADD PRIMARY KEY (`customerId`),
  ADD UNIQUE KEY `cardID` (`cardID`),
  ADD UNIQUE KEY `membershipId` (`membershipId`),
  ADD KEY `idx_membershipId` (`membershipId`),
  ADD KEY `idx_name` (`name`),
  ADD KEY `idx_customer_loyalty` (`loyaltyPoints`);

--
-- Indexes for table `discount`
--
ALTER TABLE `discount`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `discount_code` (`discount_code`),
  ADD KEY `idx_code` (`discount_code`),
  ADD KEY `idx_active` (`isActive`);

--
-- Indexes for table `employee`
--
ALTER TABLE `employee`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `cardID` (`cardID`),
  ADD UNIQUE KEY `employeeId` (`employeeId`),
  ADD UNIQUE KEY `username` (`username`),
  ADD KEY `idx_employeeId` (`employeeId`),
  ADD KEY `idx_position` (`position`);

--
-- Indexes for table `feedback`
--
ALTER TABLE `feedback`
  ADD PRIMARY KEY (`id`),
  ADD KEY `transaction_id` (`transaction_id`),
  ADD KEY `idx_customer` (`customer_id`),
  ADD KEY `idx_rating` (`rating`);

--
-- Indexes for table `inventory`
--
ALTER TABLE `inventory`
  ADD PRIMARY KEY (`id`),
  ADD KEY `idx_product` (`product_code`);

--
-- Indexes for table `payment_log`
--
ALTER TABLE `payment_log`
  ADD PRIMARY KEY (`id`),
  ADD KEY `idx_transaction` (`transaction_id`);

--
-- Indexes for table `product`
--
ALTER TABLE `product`
  ADD PRIMARY KEY (`productCode`),
  ADD KEY `idx_category` (`category`),
  ADD KEY `idx_productName` (`productName`),
  ADD KEY `idx_product_stock` (`stock`);

--
-- Indexes for table `product_ingredients`
--
ALTER TABLE `product_ingredients`
  ADD PRIMARY KEY (`id`),
  ADD KEY `inventory_id` (`inventory_id`),
  ADD KEY `idx_product` (`product_code`);

--
-- Indexes for table `shift_schedule`
--
ALTER TABLE `shift_schedule`
  ADD PRIMARY KEY (`id`),
  ADD KEY `idx_employee` (`employee_id`),
  ADD KEY `idx_date` (`shift_date`);

--
-- Indexes for table `transaction`
--
ALTER TABLE `transaction`
  ADD PRIMARY KEY (`id`),
  ADD KEY `idx_customer` (`customer_id`),
  ADD KEY `idx_employee` (`employee_id`),
  ADD KEY `idx_product` (`product_code`),
  ADD KEY `idx_created_at` (`created_at`),
  ADD KEY `idx_status` (`status`),
  ADD KEY `idx_transaction_date` (`created_at`),
  ADD KEY `idx_transaction_customer_status` (`customer_id`,`status`),
  ADD KEY `idx_transaction_employee_status` (`employee_id`,`status`);

--
-- Indexes for table `transaction_detail`
--
ALTER TABLE `transaction_detail`
  ADD PRIMARY KEY (`id`),
  ADD KEY `product_code` (`product_code`),
  ADD KEY `idx_transaction` (`transaction_id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `attendance`
--
ALTER TABLE `attendance`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT for table `customer`
--
ALTER TABLE `customer`
  MODIFY `customerId` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=16;

--
-- AUTO_INCREMENT for table `discount`
--
ALTER TABLE `discount`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT for table `employee`
--
ALTER TABLE `employee`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=10;

--
-- AUTO_INCREMENT for table `feedback`
--
ALTER TABLE `feedback`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT for table `inventory`
--
ALTER TABLE `inventory`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;

--
-- AUTO_INCREMENT for table `payment_log`
--
ALTER TABLE `payment_log`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `product_ingredients`
--
ALTER TABLE `product_ingredients`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `shift_schedule`
--
ALTER TABLE `shift_schedule`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT for table `transaction`
--
ALTER TABLE `transaction`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=12;

--
-- AUTO_INCREMENT for table `transaction_detail`
--
ALTER TABLE `transaction_detail`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `attendance`
--
ALTER TABLE `attendance`
  ADD CONSTRAINT `attendance_ibfk_1` FOREIGN KEY (`employee_id`) REFERENCES `employee` (`employeeId`) ON DELETE CASCADE;

--
-- Constraints for table `feedback`
--
ALTER TABLE `feedback`
  ADD CONSTRAINT `feedback_ibfk_1` FOREIGN KEY (`customer_id`) REFERENCES `customer` (`customerId`) ON DELETE SET NULL,
  ADD CONSTRAINT `feedback_ibfk_2` FOREIGN KEY (`transaction_id`) REFERENCES `transaction` (`id`) ON DELETE CASCADE;

--
-- Constraints for table `inventory`
--
ALTER TABLE `inventory`
  ADD CONSTRAINT `inventory_ibfk_1` FOREIGN KEY (`product_code`) REFERENCES `product` (`productCode`) ON DELETE CASCADE;

--
-- Constraints for table `payment_log`
--
ALTER TABLE `payment_log`
  ADD CONSTRAINT `payment_log_ibfk_1` FOREIGN KEY (`transaction_id`) REFERENCES `transaction` (`id`) ON DELETE CASCADE;

--
-- Constraints for table `product_ingredients`
--
ALTER TABLE `product_ingredients`
  ADD CONSTRAINT `product_ingredients_ibfk_1` FOREIGN KEY (`product_code`) REFERENCES `product` (`productCode`) ON DELETE CASCADE,
  ADD CONSTRAINT `product_ingredients_ibfk_2` FOREIGN KEY (`inventory_id`) REFERENCES `inventory` (`id`) ON DELETE CASCADE;

--
-- Constraints for table `shift_schedule`
--
ALTER TABLE `shift_schedule`
  ADD CONSTRAINT `shift_schedule_ibfk_1` FOREIGN KEY (`employee_id`) REFERENCES `employee` (`employeeId`) ON DELETE CASCADE;

--
-- Constraints for table `transaction`
--
ALTER TABLE `transaction`
  ADD CONSTRAINT `transaction_ibfk_1` FOREIGN KEY (`customer_id`) REFERENCES `customer` (`customerId`) ON DELETE SET NULL,
  ADD CONSTRAINT `transaction_ibfk_2` FOREIGN KEY (`product_code`) REFERENCES `product` (`productCode`) ON DELETE SET NULL,
  ADD CONSTRAINT `transaction_ibfk_3` FOREIGN KEY (`employee_id`) REFERENCES `employee` (`employeeId`) ON DELETE SET NULL;

--
-- Constraints for table `transaction_detail`
--
ALTER TABLE `transaction_detail`
  ADD CONSTRAINT `transaction_detail_ibfk_1` FOREIGN KEY (`transaction_id`) REFERENCES `transaction` (`id`) ON DELETE CASCADE,
  ADD CONSTRAINT `transaction_detail_ibfk_2` FOREIGN KEY (`product_code`) REFERENCES `product` (`productCode`) ON DELETE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
