-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Dec 04, 2026 at 06:17 AM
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
-- Database: `hukum_2410010490`
--
CREATE DATABASE IF NOT EXISTS `hukum_2410010490` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE `hukum_2410010490`;

-- --------------------------------------------------------

--
-- Table structure for table `isi_bab`
--

DROP TABLE IF EXISTS `isi_bab`;
CREATE TABLE `isi_bab` (
  `id` int(11) NOT NULL,
  `pasal` text NOT NULL,
  `isi_pasal` text NOT NULL,
  `bab_id` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `isi_bab`
--

INSERT INTO `isi_bab` (`id`, `pasal`, `isi_pasal`, `bab_id`) VALUES
(1, 'Pasal 22', '(1) Dalam hal ihwal kegentingan yang memaksa, Presiden berhak menetapkan peraturan pemerintah pengganti undang-undang.\n(2) Peraturan pemerintah itu harus mendapat persetujuan Dewan Perwakilan Rakyat dalam persidangan yang berikut.\n(3) Jika tidak mendapat persetujuan, maka peraturan pemerintah itu harus dicabut', 'BAB7_45'),
(22, 'Pasal 22', '(1) Dalam hal ihwal kegentingan yang memaksa, Presiden berhak menetapkan peraturan pemerintah pengganti undang-undang.\n(2) Peraturan pemerintah itu harus mendapat persetujuan Dewan Perwakilan Rakyat dalam persidangan yang berikut.\n(3) Jika tidak mendapat persetujuan, maka peraturan pemerintah itu harus dicabut', 'BAB7_45'),
(23, 'Pasal 1', '(1) Negara Indonesia ialah negara kesatuan yang berbentuk Republik.\n(2) Kedaulatan adalah tangan rakyat, dan dilakukan sepenuhnya oleh Majelis Permusyawaratan Rakyat.', 'BAB1_45');

-- --------------------------------------------------------

--
-- Table structure for table `isi_kitab`
--

DROP TABLE IF EXISTS `isi_kitab`;
CREATE TABLE `isi_kitab` (
  `bab_id` varchar(50) NOT NULL,
  `nama_bab` text NOT NULL,
  `ket_pasal` text NOT NULL,
  `kitab_id` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `isi_kitab`
--

INSERT INTO `isi_kitab` (`bab_id`, `nama_bab`, `ket_pasal`, `kitab_id`) VALUES
('BAB1_45', 'BAB I BENTUK DAN KEDAULATAN', 'Berisikan Pasal tentang Bentuk dan Kedaulatan', 'UUD45'),
('BAB7_45', 'BAB VII DEWAN PERWAKILAN RAKYAT', 'Berisikan Pasal tentang DPR', 'UUD45');

-- --------------------------------------------------------

--
-- Table structure for table `kamus`
--

DROP TABLE IF EXISTS `kamus`;
CREATE TABLE `kamus` (
  `id` int(11) NOT NULL,
  `kata` text NOT NULL,
  `definisi` text NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `kamus`
--

INSERT INTO `kamus` (`id`, `kata`, `definisi`) VALUES
(1, 'Advokat', 'Orang yang berprofesi memberi jasa hukum di dalam maupun di luar pengadilan.');

-- --------------------------------------------------------

--
-- Table structure for table `kitab`
--

DROP TABLE IF EXISTS `kitab`;
CREATE TABLE `kitab` (
  `kitab_id` varchar(50) NOT NULL,
  `nama_kitab` text NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `kitab`
--

INSERT INTO `kitab` (`kitab_id`, `nama_kitab`) VALUES
('UUD45', 'UUD 1945');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `isi_bab`
--
ALTER TABLE `isi_bab`
  ADD PRIMARY KEY (`id`),
  ADD KEY `bab_id` (`bab_id`) USING BTREE;

--
-- Indexes for table `isi_kitab`
--
ALTER TABLE `isi_kitab`
  ADD PRIMARY KEY (`bab_id`),
  ADD KEY `kitab_id` (`kitab_id`) USING BTREE;

--
-- Indexes for table `kamus`
--
ALTER TABLE `kamus`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `kitab`
--
ALTER TABLE `kitab`
  ADD PRIMARY KEY (`kitab_id`);

--
-- Constraints for dumped tables
--

--
-- Constraints for table `isi_bab`
--
ALTER TABLE `isi_bab`
  ADD CONSTRAINT `isi_bab_ibfk_1` FOREIGN KEY (`bab_id`) REFERENCES `isi_kitab` (`bab_id`);

--
-- Constraints for table `isi_kitab`
--
ALTER TABLE `isi_kitab`
  ADD CONSTRAINT `isi_kitab_ibfk_1` FOREIGN KEY (`kitab_id`) REFERENCES `kitab` (`kitab_id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
