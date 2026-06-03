-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Jun 03, 2026 at 03:15 PM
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
-- Database: `ghads1`
--

-- --------------------------------------------------------

--
-- Table structure for table `aid_distribution`
--

CREATE TABLE `aid_distribution` (
  `id` int(11) NOT NULL,
  `family_id` int(11) DEFAULT NULL,
  `organization_id` int(11) DEFAULT NULL,
  `coordinator_id` int(11) DEFAULT NULL,
  `aid_type` varchar(100) DEFAULT NULL,
  `distribution_date` date DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `aid_distribution`
--

INSERT INTO `aid_distribution` (`id`, `family_id`, `organization_id`, `coordinator_id`, `aid_type`, `distribution_date`) VALUES
(1, 1, 1, 2, 'Food Package', '2026-05-24'),
(2, 2, 2, 2, 'Cash Assistance', '2026-05-05'),
(3, 3, 1, 2, 'Shopping voucher', '2026-05-27');

-- --------------------------------------------------------

--
-- Table structure for table `families`
--

CREATE TABLE `families` (
  `id` int(11) NOT NULL,
  `name` varchar(100) DEFAULT NULL,
  `national_id` varchar(50) DEFAULT NULL,
  `vulnerability_level` varchar(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `families`
--

INSERT INTO `families` (`id`, `name`, `national_id`, `vulnerability_level`) VALUES
(1, 'Ahmad Ali', '930602874', 'HIGH'),
(2, 'Omar Ahmed ', '404251596', 'MEDIUM'),
(3, 'Ali Omar', '456287129', 'LOW');

-- --------------------------------------------------------

--
-- Table structure for table `organization`
--

CREATE TABLE `organization` (
  `org_id` int(11) NOT NULL,
  `name` varchar(100) NOT NULL,
  `type` varchar(50) DEFAULT NULL,
  `contact_info` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `organization`
--

INSERT INTO `organization` (`org_id`, `name`, `type`, `contact_info`) VALUES
(1, 'Palestine Red Crescent ', 'NGO ', '0599555587'),
(2, 'UNRWA', 'International', '0599777410'),
(3, 'Islamic Relief', 'NGO', '0597805341');

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `id` int(11) NOT NULL,
  `full_name` varchar(100) NOT NULL,
  `username` varchar(50) NOT NULL,
  `password` varchar(255) NOT NULL,
  `email` varchar(100) NOT NULL,
  `role` varchar(20) NOT NULL,
  `organization_id` int(11) DEFAULT NULL,
  `photo` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`id`, `full_name`, `username`, `password`, `email`, `role`, `organization_id`, `photo`) VALUES
(1, 'System Admin', 'admin', '12345678', 'admin2000@gmail.com', 'ADMIN', 1, NULL),
(2, 'Ahmad Coordinator', 'ahmad', '20250149', 'ahmed@gmail.com', 'COORDINATOR', 1, NULL),
(3, 'Ali Coordinator', 'ali', '12345679', 'ali1000@gmail.com', 'COORDINATOR', 2, NULL),
(4, 'Mohammed Saleh', 'admin2', '11111111', 'mohammed@gmail.com', 'ADMIN', 2, NULL);

--
-- Indexes for dumped tables
--

--
-- Indexes for table `aid_distribution`
--
ALTER TABLE `aid_distribution`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `families`
--
ALTER TABLE `families`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `national_id` (`national_id`);

--
-- Indexes for table `organization`
--
ALTER TABLE `organization`
  ADD PRIMARY KEY (`org_id`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `username` (`username`),
  ADD UNIQUE KEY `email` (`email`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `aid_distribution`
--
ALTER TABLE `aid_distribution`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT for table `families`
--
ALTER TABLE `families`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT for table `organization`
--
ALTER TABLE `organization`
  MODIFY `org_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
