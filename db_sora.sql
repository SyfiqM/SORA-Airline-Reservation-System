-- phpMyAdmin SQL Dump
-- version 5.2.0
-- https://www.phpmyadmin.net/
--
-- Host: localhost:3306
-- Generation Time: Jun 16, 2026 at 02:22 PM
-- Server version: 8.0.30
-- PHP Version: 8.1.10

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `db_sora`
--

-- --------------------------------------------------------

--
-- Table structure for table `bandara`
--

CREATE TABLE `bandara` (
  `ID_Bandara` int NOT NULL,
  `Kode_IATA` varchar(3) NOT NULL,
  `Nama_Bandara` varchar(100) NOT NULL,
  `Kota` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `bandara`
--

INSERT INTO `bandara` (`ID_Bandara`, `Kode_IATA`, `Nama_Bandara`, `Kota`) VALUES
(1, 'CGK', 'Soekarno-Hatta', 'Jakarta'),
(2, 'DPS', 'Ngurah Rai', 'Bali'),
(3, 'SUB', 'Juanda', 'Surabaya'),
(4, 'KNO', 'Kualanamu', 'Medan'),
(5, 'YIA', 'Yogyakarta International', 'Yogyakarta'),
(6, 'HLP', 'Halim Perdanakusuma', 'Jakarta Timur'),
(7, 'BPN', 'Sepinggan', 'Balikpapan'),
(8, 'UPG', 'Sultan Hasanuddin', 'Makassar'),
(9, 'BTH', 'Hang Nadim', 'Batam'),
(10, 'PLM', 'Sultan Mahmud Badaruddin II', 'Palembang'),
(11, 'SRG', 'Ahmad Yani', 'Semarang'),
(12, 'PDG', 'Minangkabau', 'Padang'),
(13, 'PKU', 'Sultan Syarif Kasim II', 'Pekanbaru'),
(14, 'LOP', 'Zainuddin Abdul Madjid', 'Lombok'),
(15, 'MDC', 'Sam Ratulangi', 'Manado');

-- --------------------------------------------------------

--
-- Table structure for table `jadwal_penerbangan`
--

CREATE TABLE `jadwal_penerbangan` (
  `ID_Jadwal` int NOT NULL,
  `Kode_Penerbangan` varchar(10) NOT NULL,
  `ID_Pesawat` int DEFAULT NULL,
  `ID_Bandara_Asal` int DEFAULT NULL,
  `ID_Bandara_Tujuan` int DEFAULT NULL,
  `Waktu_Berangkat` timestamp NOT NULL,
  `Status` varchar(30) NOT NULL,
  `Harga_Ekonomi` int NOT NULL,
  `Harga_Bisnis` int NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `jadwal_penerbangan`
--

INSERT INTO `jadwal_penerbangan` (`ID_Jadwal`, `Kode_Penerbangan`, `ID_Pesawat`, `ID_Bandara_Asal`, `ID_Bandara_Tujuan`, `Waktu_Berangkat`, `Status`, `Harga_Ekonomi`, `Harga_Bisnis`) VALUES
(1, '1A0T', 2, 10, 2, '2026-06-18 08:41:49', 'Dijadwalkan', 2000000, 12000000),
(2, '1TTT', 1, 3, 4, '2026-06-08 08:08:02', 'Dijadwalkan', 32563266, 32772377);

-- --------------------------------------------------------

--
-- Table structure for table `kru`
--

CREATE TABLE `kru` (
  `ID_Kru` int NOT NULL,
  `Nama` varchar(100) NOT NULL,
  `Jabatan` varchar(50) NOT NULL,
  `Lisensi` varchar(50) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `kru`
--

INSERT INTO `kru` (`ID_Kru`, `Nama`, `Jabatan`, `Lisensi`) VALUES
(1, 'Budi', 'Pilot', 'ATPL-10293'),
(2, 'Siti Aminah', 'Co-Pilot', 'CPL-48572'),
(3, 'Andi Wijaya', 'Pramugara', 'FAC-99210'),
(4, 'Rina Permata', 'Pramugari', 'FAC-99211'),
(5, 'Joko Susilo', 'Teknisi', 'AME-55643'),
(6, 'Ahmad Fauzi', 'Pilot', 'ATPL-10294'),
(7, 'Ratna Sari', 'Pramugari', 'FAC-99212'),
(8, 'Deni Saputra', 'Teknisi', 'AME-55644'),
(9, 'Maya Indah', 'Co-Pilot', 'CPL-48573'),
(10, 'Reza Pahlevi', 'Pramugara', 'FAC-99213'),
(11, 'Nina Marlina', 'Pramugari', 'FAC-99214'),
(12, 'Hadi Gunawan', 'Pilot', 'ATPL-10295'),
(13, 'Siska Amelia', 'Pramugari', 'FAC-99215'),
(14, 'Rizky Maulana', 'Co-Pilot', 'CPL-48574'),
(15, 'Tari Lestari', 'Pramugari', 'FAC-99216'),
(16, 'Bagus Prasetyo', 'Teknisi', 'AME-55645'),
(17, 'Anita Kusuma', 'Co-Pilot', 'CPL-48575'),
(18, 'Fajar Nugroho', 'Pramugara', 'FAC-99217'),
(19, 'Putri Wulandari', 'Pramugari', 'FAC-99218'),
(20, 'Eko Wahyudi', 'Pilot', 'ATPL-10296'),
(21, 'Lina Fitriani', 'Pramugari', 'FAC-99219'),
(22, 'Dimas Anggara', 'Teknisi', 'AME-55646'),
(23, 'Rina Setiawati', 'Co-Pilot', 'CPL-48576'),
(24, 'Surya Darma', 'Pilot', 'ATPL-10297'),
(25, 'Vina Panduwinata', 'Pramugari', 'FAC-99220'),
(26, 'Yudi Hermawan', 'Pramugara', 'FAC-99221'),
(27, 'Dita Karang', 'Pramugari', 'FAC-99222'),
(28, 'Arif Hidayat', 'Teknisi', 'AME-55647'),
(29, 'Gita Gutawa', 'Co-Pilot', 'CPL-48577'),
(30, 'Hendra Wijaya', 'Pilot', 'ATPL-10298'),
(31, 'Sari Nila', 'Pramugari', 'FAC-99223'),
(32, 'Iwan Fals', 'Teknisi', 'AME-55648'),
(33, 'Rossa Roslaina', 'Co-Pilot', 'CPL-48578'),
(34, 'Gilang Dirga', 'Pramugara', 'FAC-99224'),
(35, 'Raisa Andriana', 'Pramugari', 'FAC-99225'),
(36, 'Rio Dewanto', 'Pilot', 'ATPL-10299'),
(37, 'Maudy Ayunda', 'Pramugari', 'FAC-99226'),
(38, 'Chico Jericho', 'Co-Pilot', 'CPL-48579'),
(39, 'Tara Basro', 'Pramugari', 'FAC-99227'),
(40, 'Vino Bastian', 'Pilot', 'ATPL-10300'),
(41, 'Chelsea Islan', 'Pramugari', 'FAC-99228'),
(42, 'Lukman Sardi', 'Teknisi', 'AME-55649'),
(43, 'Dian Sastro', 'Co-Pilot', 'CPL-48580'),
(44, 'Abimana Aryasatya', 'Pilot', 'ATPL-10301'),
(45, 'Acha Septriasa', 'Pramugari', 'FAC-99229'),
(46, 'Joe Taslim', 'Pramugara', 'FAC-99230'),
(47, 'Pevita Pearce', 'Pramugari', 'FAC-99231'),
(48, 'Iko Uwais', 'Teknisi', 'AME-55650'),
(49, 'Bunga Citra', 'Co-Pilot', 'CPL-48581'),
(50, 'Reza Rahadian', 'Pilot', 'ATPL-10302'),
(51, 'Nirina Zubir', 'Pramugari', 'FAC-99232'),
(52, 'Ringgo Agus', 'Pramugara', 'FAC-99233'),
(53, 'Marsha Timothy', 'Pramugari', 'FAC-99234');

-- --------------------------------------------------------

--
-- Table structure for table `pembayaran`
--

CREATE TABLE `pembayaran` (
  `ID_Pembayaran` int NOT NULL,
  `ID_Reservasi` int DEFAULT NULL,
  `Tgl_Bayar` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `Metode_Bayar` varchar(50) NOT NULL,
  `ID_User` int DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `pembayaran`
--

INSERT INTO `pembayaran` (`ID_Pembayaran`, `ID_Reservasi`, `Tgl_Bayar`, `Metode_Bayar`, `ID_User`) VALUES
(1, 29, '2026-06-04 14:08:33', 'Tunai', 2),
(2, 8, '2026-06-24 14:16:40', 'Tunai', 3);

-- --------------------------------------------------------

--
-- Table structure for table `pengguna_sistem`
--

CREATE TABLE `pengguna_sistem` (
  `ID_User` int NOT NULL,
  `Username` varchar(50) NOT NULL,
  `Password` varchar(255) NOT NULL,
  `Nama_Pegawai` varchar(100) NOT NULL,
  `Role` varchar(30) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `pengguna_sistem`
--

INSERT INTO `pengguna_sistem` (`ID_User`, `Username`, `Password`, `Nama_Pegawai`, `Role`) VALUES
(2, 'admin1', 'admin123', 'Budi Santoso', 'Administrator'),
(3, 'admin2', 'admin123', 'Siti Aminah', 'Administrator'),
(4, 'kasir1', 'kasir123', 'Andi Pratama', 'Kasir'),
(5, 'kasir2', 'kasir123', 'Rina Melati', 'Kasir'),
(6, 'kasir3', 'kasir123', 'Eko Saputra', 'Kasir'),
(7, 'kasir4', 'kasir123', 'Dewi Lestari', 'Kasir'),
(8, 'kasir5', 'kasir123', 'Fajar Nugroho', 'Kasir'),
(9, 'kasir6', 'kasir123', 'Ayu Wulandari', 'Kasir'),
(10, 'kasir7', 'kasir123', 'Rudi Hermawan', 'Kasir'),
(11, 'kasir8', 'kasir123', 'Maya Sari', 'Kasir');

-- --------------------------------------------------------

--
-- Table structure for table `penugasan_kru`
--

CREATE TABLE `penugasan_kru` (
  `ID_Tugas` int NOT NULL,
  `ID_Jadwal` int DEFAULT NULL,
  `ID_Kru` int DEFAULT NULL,
  `Peran_Tugas` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- --------------------------------------------------------

--
-- Table structure for table `pesawat`
--

CREATE TABLE `pesawat` (
  `ID_Pesawat` int NOT NULL,
  `Kode_Ekor` varchar(20) NOT NULL,
  `Tipe` varchar(50) NOT NULL,
  `Kapasitas_Ekonomi` int NOT NULL,
  `Kapasitas_Bisnis` int NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `pesawat`
--

INSERT INTO `pesawat` (`ID_Pesawat`, `Kode_Ekor`, `Tipe`, `Kapasitas_Ekonomi`, `Kapasitas_Bisnis`) VALUES
(1, 'PK-SRA', 'Boeing 737-800', 150, 12),
(2, 'PK-SRB', 'Airbus A320-200', 144, 12),
(3, 'PK-SRC', 'ATR 72-600', 72, 0),
(4, 'PK-SRD', 'Boeing 777-300ER', 268, 46),
(5, 'PK-SRE', 'Airbus A330-300', 251, 36),
(6, 'PK-SRF', 'Boeing 737-900ER', 180, 10),
(7, 'PK-SRG', 'Airbus A350-900', 261, 42),
(8, 'PK-SRH', 'ATR 72-600', 72, 0),
(9, 'PK-SRI', 'Boeing 737-800', 150, 12),
(10, 'PK-SRJ', 'Airbus A320-200', 144, 12);

-- --------------------------------------------------------

--
-- Table structure for table `reservasi`
--

CREATE TABLE `reservasi` (
  `ID_Reservasi` int NOT NULL,
  `Kode_Booking` varchar(10) NOT NULL,
  `Email_Pemesan` varchar(100) NOT NULL,
  `Waktu_Pesan` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `Total_Harga` int NOT NULL,
  `Status_Pembayaran` varchar(30) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `reservasi`
--

INSERT INTO `reservasi` (`ID_Reservasi`, `Kode_Booking`, `Email_Pemesan`, `Waktu_Pesan`, `Total_Harga`, `Status_Pembayaran`) VALUES
(1, 'BKG001', 'user1@email.com', '2026-06-01 01:15:00', 800000, 'Lunas'),
(2, 'BKG002', 'user2@email.com', '2026-06-01 02:30:00', 1500000, 'Lunas'),
(3, 'BKG003', 'user3@email.com', '2026-06-01 03:45:00', 2500000, 'Pending'),
(4, 'BKG004', 'user4@email.com', '2026-06-01 04:20:00', 750000, 'Lunas'),
(5, 'BKG005', 'user5@email.com', '2026-06-01 06:00:00', 1800000, 'Batal'),
(6, 'BKG006', 'user6@email.com', '2026-06-01 07:10:00', 3200000, 'Lunas'),
(7, 'BKG007', 'user7@email.com', '2026-06-01 08:45:00', 850000, 'Lunas'),
(8, 'BKG008', 'user8@email.com', '2026-06-01 09:30:00', 2100000, 'Lunas'),
(9, 'BKG009', 'user9@email.com', '2026-06-01 10:15:00', 1600000, 'Lunas'),
(10, 'BKG010', 'user10@email.com', '2026-06-01 12:00:00', 950000, 'Lunas'),
(11, 'BKG011', 'user11@email.com', '2026-06-02 00:20:00', 1200000, 'Pending'),
(12, 'BKG012', 'user12@email.com', '2026-06-02 01:50:00', 2400000, 'Lunas'),
(13, 'BKG013', 'user13@email.com', '2026-06-02 02:10:00', 800000, 'Batal'),
(14, 'BKG014', 'user14@email.com', '2026-06-02 03:35:00', 1550000, 'Lunas'),
(15, 'BKG015', 'user15@email.com', '2026-06-02 04:40:00', 2100000, 'Lunas'),
(16, 'BKG016', 'user16@email.com', '2026-06-02 05:25:00', 3000000, 'Lunas'),
(17, 'BKG017', 'user17@email.com', '2026-06-02 07:00:00', 700000, 'Pending'),
(18, 'BKG018', 'user18@email.com', '2026-06-02 08:15:00', 1850000, 'Lunas'),
(19, 'BKG019', 'user19@email.com', '2026-06-02 09:50:00', 1100000, 'Batal'),
(20, 'BKG020', 'user20@email.com', '2026-06-02 11:30:00', 2750000, 'Lunas'),
(21, 'BKG021', 'user21@email.com', '2026-06-02 23:45:00', 800000, 'Lunas'),
(22, 'BKG022', 'user22@email.com', '2026-06-03 01:10:00', 1400000, 'Lunas'),
(23, 'BKG023', 'user23@email.com', '2026-06-03 02:30:00', 2600000, 'Pending'),
(24, 'BKG024', 'user24@email.com', '2026-06-03 03:15:00', 950000, 'Lunas'),
(25, 'BKG025', 'user25@email.com', '2026-06-03 04:55:00', 1700000, 'Lunas'),
(26, 'BKG026', 'user26@email.com', '2026-06-03 06:20:00', 3100000, 'Batal'),
(27, 'BKG027', 'user27@email.com', '2026-06-03 07:40:00', 850000, 'Lunas'),
(28, 'BKG028', 'user28@email.com', '2026-06-03 09:05:00', 2200000, 'Lunas'),
(29, 'BKG029', 'user29@email.com', '2026-06-03 10:30:00', 1500000, 'Lunas'),
(30, 'BKG030', 'user30@email.com', '2026-06-03 12:15:00', 1000000, 'Lunas'),
(31, 'BKG031', 'user31@email.com', '2026-06-04 00:00:00', 1250000, 'Lunas'),
(32, 'BKG032', 'user32@email.com', '2026-06-04 01:35:00', 2450000, 'Batal'),
(33, 'BKG033', 'user33@email.com', '2026-06-04 02:50:00', 750000, 'Lunas'),
(34, 'BKG034', 'user34@email.com', '2026-06-04 04:10:00', 1600000, 'Lunas'),
(35, 'BKG035', 'user35@email.com', '2026-06-04 05:45:00', 2050000, 'Pending'),
(36, 'BKG036', 'user36@email.com', '2026-06-04 07:20:00', 2900000, 'Lunas'),
(37, 'BKG037', 'user37@email.com', '2026-06-04 08:30:00', 650000, 'Lunas'),
(38, 'BKG038', 'user38@email.com', '2026-06-04 10:00:00', 1900000, 'Batal'),
(39, 'BKG039', 'user39@email.com', '2026-06-04 11:25:00', 1150000, 'Lunas'),
(40, 'BKG040', 'user40@email.com', '2026-06-04 13:10:00', 2800000, 'Lunas'),
(41, 'BKG041', 'user41@email.com', '2026-06-04 23:30:00', 800000, 'Pending'),
(42, 'BKG042', 'user42@email.com', '2026-06-05 01:00:00', 1450000, 'Lunas'),
(43, 'BKG043', 'user43@email.com', '2026-06-05 02:20:00', 2650000, 'Lunas'),
(44, 'BKG044', 'user44@email.com', '2026-06-05 03:45:00', 900000, 'Lunas'),
(45, 'BKG045', 'user45@email.com', '2026-06-05 05:15:00', 1750000, 'Batal'),
(46, 'BKG046', 'user46@email.com', '2026-06-05 06:50:00', 3150000, 'Lunas'),
(47, 'BKG047', 'user47@email.com', '2026-06-05 08:10:00', 850000, 'Pending'),
(48, 'BKG048', 'user48@email.com', '2026-06-05 09:40:00', 2250000, 'Lunas'),
(49, 'BKG049', 'user49@email.com', '2026-06-05 11:05:00', 1550000, 'Lunas'),
(50, 'BKG050', 'user50@email.com', '2026-06-05 12:30:00', 1050000, 'Lunas'),
(51, 'BKG051', 'user51@email.com', '2026-06-06 00:15:00', 1300000, 'Batal'),
(52, 'BKG052', 'user52@email.com', '2026-06-06 01:45:00', 2500000, 'Lunas'),
(53, 'BKG053', 'user53@email.com', '2026-06-06 03:05:00', 700000, 'Lunas'),
(54, 'BKG054', 'user54@email.com', '2026-06-06 04:30:00', 1650000, 'Pending'),
(55, 'BKG055', 'user55@email.com', '2026-06-06 05:55:00', 2000000, 'Lunas'),
(56, 'BKG056', 'user56@email.com', '2026-06-06 07:25:00', 2950000, 'Lunas'),
(57, 'BKG057', 'user57@email.com', '2026-06-06 08:50:00', 600000, 'Lunas'),
(58, 'BKG058', 'user58@email.com', '2026-06-06 10:15:00', 1950000, 'Batal'),
(59, 'BKG059', 'user59@email.com', '2026-06-06 11:40:00', 1200000, 'Lunas'),
(60, 'BKG060', 'user60@email.com', '2026-06-06 13:20:00', 2850000, 'Pending'),
(61, 'BKG061', 'user61@email.com', '2026-06-06 23:50:00', 850000, 'Lunas'),
(62, 'BKG062', 'user62@email.com', '2026-06-07 01:20:00', 1500000, 'Lunas'),
(63, 'BKG063', 'user63@email.com', '2026-06-07 02:40:00', 2700000, 'Lunas'),
(64, 'BKG064', 'user64@email.com', '2026-06-07 04:00:00', 950000, 'Batal'),
(65, 'BKG065', 'user65@email.com', '2026-06-07 05:35:00', 1800000, 'Lunas'),
(66, 'BKG066', 'user66@email.com', '2026-06-07 07:10:00', 3200000, 'Lunas'),
(67, 'BKG067', 'user67@email.com', '2026-06-07 08:30:00', 900000, 'Pending'),
(68, 'BKG068', 'user68@email.com', '2026-06-07 09:55:00', 2300000, 'Lunas'),
(69, 'BKG069', 'user69@email.com', '2026-06-07 11:20:00', 1600000, 'Lunas'),
(70, 'BKG070', 'user70@email.com', '2026-06-07 12:45:00', 1100000, 'Lunas'),
(71, 'BKG071', 'user71@email.com', '2026-06-08 00:30:00', 1350000, 'Batal'),
(72, 'BKG072', 'user72@email.com', '2026-06-08 02:00:00', 2550000, 'Lunas'),
(73, 'BKG073', 'user73@email.com', '2026-06-08 03:20:00', 750000, 'Lunas'),
(74, 'BKG074', 'user74@email.com', '2026-06-08 04:45:00', 1700000, 'Pending'),
(75, 'BKG075', 'user75@email.com', '2026-06-08 06:10:00', 2100000, 'Lunas'),
(76, 'BKG076', 'user76@email.com', '2026-06-08 07:40:00', 3050000, 'Lunas'),
(77, 'BKG077', 'user77@email.com', '2026-06-08 09:05:00', 650000, 'Lunas'),
(78, 'BKG078', 'user78@email.com', '2026-06-08 10:30:00', 2000000, 'Batal'),
(79, 'BKG079', 'user79@email.com', '2026-06-08 11:55:00', 1250000, 'Lunas'),
(80, 'BKG080', 'user80@email.com', '2026-06-08 13:30:00', 2900000, 'Pending'),
(81, 'BKG081', 'user81@email.com', '2026-06-09 00:00:00', 800000, 'Lunas'),
(82, 'BKG082', 'user82@email.com', '2026-06-09 01:25:00', 1550000, 'Lunas'),
(83, 'BKG083', 'user83@email.com', '2026-06-09 02:50:00', 2750000, 'Lunas'),
(84, 'BKG084', 'user84@email.com', '2026-06-09 04:15:00', 1000000, 'Batal'),
(85, 'BKG085', 'user85@email.com', '2026-06-09 05:40:00', 1850000, 'Lunas'),
(86, 'BKG086', 'user86@email.com', '2026-06-09 07:15:00', 3250000, 'Lunas'),
(87, 'BKG087', 'user87@email.com', '2026-06-09 08:40:00', 950000, 'Pending'),
(88, 'BKG088', 'user88@email.com', '2026-06-09 10:05:00', 2350000, 'Lunas'),
(89, 'BKG089', 'user89@email.com', '2026-06-09 11:30:00', 1650000, 'Lunas'),
(90, 'BKG090', 'user90@email.com', '2026-06-09 12:55:00', 1150000, 'Lunas'),
(91, 'BKG091', 'user91@email.com', '2026-06-10 00:45:00', 1400000, 'Batal'),
(92, 'BKG092', 'user92@email.com', '2026-06-10 02:10:00', 2600000, 'Lunas'),
(93, 'BKG093', 'user93@email.com', '2026-06-10 03:35:00', 800000, 'Lunas'),
(94, 'BKG094', 'user94@email.com', '2026-06-10 05:00:00', 1750000, 'Pending'),
(95, 'BKG095', 'user95@email.com', '2026-06-10 06:25:00', 2150000, 'Lunas'),
(96, 'BKG096', 'user96@email.com', '2026-06-10 07:50:00', 3100000, 'Lunas'),
(97, 'BKG097', 'user97@email.com', '2026-06-10 09:15:00', 700000, 'Lunas'),
(98, 'BKG098', 'user98@email.com', '2026-06-10 10:40:00', 2050000, 'Batal'),
(99, 'BKG099', 'user99@email.com', '2026-06-10 12:05:00', 1300000, 'Belum Bayar');

-- --------------------------------------------------------

--
-- Table structure for table `tiket_detail`
--

CREATE TABLE `tiket_detail` (
  `ID_Tiket` int NOT NULL,
  `ID_Reservasi` int DEFAULT NULL,
  `ID_Jadwal` int DEFAULT NULL,
  `Nama_Penumpang` varchar(100) NOT NULL,
  `Nomor_Identitas` varchar(50) NOT NULL,
  `Kelas` varchar(20) NOT NULL,
  `Nomor_Kursi` varchar(10) NOT NULL,
  `Berat_Bagasi` int DEFAULT '0',
  `Biaya_Bagasi` int DEFAULT '0'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `tiket_detail`
--

INSERT INTO `tiket_detail` (`ID_Tiket`, `ID_Reservasi`, `ID_Jadwal`, `Nama_Penumpang`, `Nomor_Identitas`, `Kelas`, `Nomor_Kursi`, `Berat_Bagasi`, `Biaya_Bagasi`) VALUES
(1, 3, 2, 'awratg', '13f', 'Ekonomi', '12', 2, 30000),
(2, 1, 1, 'awgagaw', '1212', 'Ekonomi', '23', 2, 30000);

--
-- Indexes for dumped tables
--

--
-- Indexes for table `bandara`
--
ALTER TABLE `bandara`
  ADD PRIMARY KEY (`ID_Bandara`),
  ADD UNIQUE KEY `Kode_IATA` (`Kode_IATA`);

--
-- Indexes for table `jadwal_penerbangan`
--
ALTER TABLE `jadwal_penerbangan`
  ADD PRIMARY KEY (`ID_Jadwal`),
  ADD KEY `ID_Pesawat` (`ID_Pesawat`),
  ADD KEY `ID_Bandara_Asal` (`ID_Bandara_Asal`),
  ADD KEY `ID_Bandara_Tujuan` (`ID_Bandara_Tujuan`);

--
-- Indexes for table `kru`
--
ALTER TABLE `kru`
  ADD PRIMARY KEY (`ID_Kru`);

--
-- Indexes for table `pembayaran`
--
ALTER TABLE `pembayaran`
  ADD PRIMARY KEY (`ID_Pembayaran`),
  ADD KEY `ID_Reservasi` (`ID_Reservasi`),
  ADD KEY `ID_User_Kasir` (`ID_User`);

--
-- Indexes for table `pengguna_sistem`
--
ALTER TABLE `pengguna_sistem`
  ADD PRIMARY KEY (`ID_User`),
  ADD UNIQUE KEY `Username` (`Username`);

--
-- Indexes for table `penugasan_kru`
--
ALTER TABLE `penugasan_kru`
  ADD PRIMARY KEY (`ID_Tugas`),
  ADD KEY `ID_Jadwal` (`ID_Jadwal`),
  ADD KEY `ID_Kru` (`ID_Kru`);

--
-- Indexes for table `pesawat`
--
ALTER TABLE `pesawat`
  ADD PRIMARY KEY (`ID_Pesawat`),
  ADD UNIQUE KEY `Kode_Ekor` (`Kode_Ekor`);

--
-- Indexes for table `reservasi`
--
ALTER TABLE `reservasi`
  ADD PRIMARY KEY (`ID_Reservasi`),
  ADD UNIQUE KEY `Kode_Booking` (`Kode_Booking`);

--
-- Indexes for table `tiket_detail`
--
ALTER TABLE `tiket_detail`
  ADD PRIMARY KEY (`ID_Tiket`),
  ADD KEY `ID_Reservasi` (`ID_Reservasi`),
  ADD KEY `ID_Jadwal` (`ID_Jadwal`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `bandara`
--
ALTER TABLE `bandara`
  MODIFY `ID_Bandara` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=21;

--
-- AUTO_INCREMENT for table `jadwal_penerbangan`
--
ALTER TABLE `jadwal_penerbangan`
  MODIFY `ID_Jadwal` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT for table `kru`
--
ALTER TABLE `kru`
  MODIFY `ID_Kru` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=56;

--
-- AUTO_INCREMENT for table `pembayaran`
--
ALTER TABLE `pembayaran`
  MODIFY `ID_Pembayaran` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT for table `pengguna_sistem`
--
ALTER TABLE `pengguna_sistem`
  MODIFY `ID_User` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=12;

--
-- AUTO_INCREMENT for table `penugasan_kru`
--
ALTER TABLE `penugasan_kru`
  MODIFY `ID_Tugas` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT for table `pesawat`
--
ALTER TABLE `pesawat`
  MODIFY `ID_Pesawat` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=12;

--
-- AUTO_INCREMENT for table `reservasi`
--
ALTER TABLE `reservasi`
  MODIFY `ID_Reservasi` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=101;

--
-- AUTO_INCREMENT for table `tiket_detail`
--
ALTER TABLE `tiket_detail`
  MODIFY `ID_Tiket` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `jadwal_penerbangan`
--
ALTER TABLE `jadwal_penerbangan`
  ADD CONSTRAINT `jadwal_penerbangan_ibfk_1` FOREIGN KEY (`ID_Pesawat`) REFERENCES `pesawat` (`ID_Pesawat`) ON DELETE SET NULL ON UPDATE CASCADE,
  ADD CONSTRAINT `jadwal_penerbangan_ibfk_2` FOREIGN KEY (`ID_Bandara_Asal`) REFERENCES `bandara` (`ID_Bandara`) ON DELETE SET NULL ON UPDATE CASCADE,
  ADD CONSTRAINT `jadwal_penerbangan_ibfk_3` FOREIGN KEY (`ID_Bandara_Tujuan`) REFERENCES `bandara` (`ID_Bandara`) ON DELETE SET NULL ON UPDATE CASCADE;

--
-- Constraints for table `pembayaran`
--
ALTER TABLE `pembayaran`
  ADD CONSTRAINT `pembayaran_ibfk_1` FOREIGN KEY (`ID_Reservasi`) REFERENCES `reservasi` (`ID_Reservasi`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `pembayaran_ibfk_2` FOREIGN KEY (`ID_User`) REFERENCES `pengguna_sistem` (`ID_User`) ON DELETE SET NULL ON UPDATE CASCADE;

--
-- Constraints for table `penugasan_kru`
--
ALTER TABLE `penugasan_kru`
  ADD CONSTRAINT `penugasan_kru_ibfk_1` FOREIGN KEY (`ID_Jadwal`) REFERENCES `jadwal_penerbangan` (`ID_Jadwal`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `penugasan_kru_ibfk_2` FOREIGN KEY (`ID_Kru`) REFERENCES `kru` (`ID_Kru`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `tiket_detail`
--
ALTER TABLE `tiket_detail`
  ADD CONSTRAINT `tiket_detail_ibfk_1` FOREIGN KEY (`ID_Reservasi`) REFERENCES `reservasi` (`ID_Reservasi`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `tiket_detail_ibfk_2` FOREIGN KEY (`ID_Jadwal`) REFERENCES `jadwal_penerbangan` (`ID_Jadwal`) ON DELETE CASCADE ON UPDATE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
