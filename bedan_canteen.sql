-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1:3306
-- Generation Time: May 18, 2025 at 07:54 AM
-- Server version: 8.3.0
-- PHP Version: 8.2.18

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `bedan_canteen`
--

-- --------------------------------------------------------

--
-- Table structure for table `orders`
--

DROP TABLE IF EXISTS `orders`;
CREATE TABLE IF NOT EXISTS `orders` (
  `order_number` varchar(50) NOT NULL,
  `order_details` json NOT NULL,
  `seller_id` int NOT NULL,
  `store_id` int NOT NULL,
  `order_datetime` datetime NOT NULL,
  `status` varchar(50) DEFAULT 'Pending',
  PRIMARY KEY (`order_number`),
  KEY `store_id` (`store_id`),
  KEY `seller_id` (`seller_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `orders`
--

INSERT INTO `orders` (`order_number`, `order_details`, `seller_id`, `store_id`, `order_datetime`, `status`) VALUES
('1354', '{\"items\": [{\"price\": 55, \"quantity\": 3, \"product_details\": \"Chocolate Waffle - ₱55.0\"}, {\"price\": 55, \"quantity\": 1, \"product_details\": \"Caramel Waffle - ₱55.0\"}]}', 2, 2, '2025-05-13 12:53:54', 'Completed'),
('4579', '{\"items\": [{\"price\": 65, \"quantity\": 3, \"product_details\": \"Siomai (4pcs) - ₱65.0\"}, {\"price\": 75, \"quantity\": 1, \"product_details\": \"Wanton - ₱75.0\"}]}', 1, 1, '2025-05-15 15:38:20', 'Completed'),
('5581', '{\"items\": [{\"price\": 65, \"quantity\": 3, \"product_details\": \"Siomai (4pcs) - ₱65.0\"}, {\"price\": 75, \"quantity\": 3, \"product_details\": \"Beef Siomai (4pcs) - ₱75.0\"}]}', 1, 1, '2025-05-12 01:43:31', 'Completed'),
('7123', '{\"items\": [{\"price\": 69, \"quantity\": 3, \"product_details\": \"Special Siopao (Asado/Bola Bola) - ₱69.0\"}, {\"price\": 75, \"quantity\": 2, \"product_details\": \"Wanton - ₱75.0\"}]}', 1, 1, '2025-05-12 00:57:34', 'Completed'),
('9997', '{\"items\": [{\"price\": 70, \"quantity\": 4, \"product_details\": \"Special Siopao (Asado/Bola Bola) - ₱70.0\"}, {\"price\": 65, \"quantity\": 2, \"product_details\": \"Siomai (4pcs) - ₱65.0\"}]}', 1, 1, '2025-05-18 00:18:02', 'Completed');

-- --------------------------------------------------------

--
-- Table structure for table `products`
--

DROP TABLE IF EXISTS `products`;
CREATE TABLE IF NOT EXISTS `products` (
  `product_id` int NOT NULL AUTO_INCREMENT,
  `store_id` int NOT NULL,
  `product_details` json DEFAULT NULL,
  `price` decimal(8,2) NOT NULL,
  `inventory_qty` int NOT NULL,
  PRIMARY KEY (`product_id`),
  KEY `store_id` (`store_id`)
) ENGINE=InnoDB AUTO_INCREMENT=32 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `products`
--

INSERT INTO `products` (`product_id`, `store_id`, `product_details`, `price`, `inventory_qty`) VALUES
(1, 1, '{\"Details\": \"Soft steamed bun with sweet pork or meatball filling.\", \"Product\": \"Special Siopao (Asado/Bola Bola)\"}', 70.00, 100),
(2, 1, '{\"Details\": \"Steamed pork dumplings.\", \"Product\": \"Siomai (4pcs)\"}', 65.00, 100),
(3, 1, '{\"Details\": \"Steamed pork dumplings.\", \"Product\": \"Siomai (6pcs)\"}', 97.00, 100),
(4, 1, '{\"Details\": \"Juicy beef dumplings for a bolder taste.\", \"Product\": \"Beef Siomai (4pcs)\"}', 75.00, 100),
(5, 1, '{\"Details\": \"Juicy beef dumplings for a bolder taste.\", \"Product\": \"Beef Siomai (6pcs)\"}', 120.00, 100),
(6, 1, '{\"Details\": \"Tender pork spareribs in a flavorful, savory sauce.\", \"Product\": \"Spareribs\"}', 120.00, 100),
(7, 1, '{\"Details\": \"Soft dumplings with savory meat filling.\", \"Product\": \"Wanton\"}', 75.00, 100),
(8, 2, '{\"Details\": \"Light and fluffy waffle with no toppings.\", \"Product\": \"Plain Waffle\"}', 40.00, 100),
(9, 2, '{\"Details\": \"Waffle with rich chocolate spread.\", \"Product\": \"Chocolate Waffle\"}', 55.00, 100),
(10, 2, '{\"Details\": \"Waffle filled with creamy cheese spread.\", \"Product\": \"Cheese Spread Waffle\"}', 55.00, 100),
(11, 2, '{\"Details\": \"Waffle topped with sweet caramel goodness.\", \"Product\": \"Caramel Waffle\"}', 55.00, 100),
(12, 2, '{\"Details\": \"Waffle topped with smooth and nutty hazelnut spread.\", \"Product\": \"Hazelnut Waffle\"}', 65.00, 100),
(13, 3, '{\"Details\": \"Breaded pork cutlet with egg over rice.\", \"Product\": \"Pork Katsudon Saver\'s Meal\"}', 110.00, 100),
(14, 3, '{\"Details\": \"Crispy chicken fillet with savory sauce and egg.\", \"Product\": \"Chicken Katsudon Saver\'s Meal\"}', 110.00, 100),
(15, 3, '{\"Details\": \"Fried shrimp with katsudon-style sauce.\", \"Product\": \"Shrimp Katsudon Saver\'s Meal\"}', 135.00, 100),
(16, 3, '{\"Details\": \"Crispy pork spring rolls with rice and side dish.\", \"Product\": \"Lumpiang Shanghai Saver\'s Meal\"}', 145.00, 100),
(17, 3, '{\"Details\": \"Juicy pork cutlet served with rice, miso soup, and veggies.\", \"Product\": \"Pork Tonkatsu Japanalo Meal\"}', 195.00, 100),
(29, 1, '{\"Details\": \"yes\", \"Product\": \"yes\"}', 10.00, 100),
(30, 1, '{\"Details\": \"no\", \"Product\": \"no\"}', 100.00, 100),
(31, 1, '{\"Details\": \"Bihon na may pansit\", \"Product\": \"Pansit Bihon 2\"}', 100.00, 100);

-- --------------------------------------------------------

--
-- Table structure for table `sellers`
--

DROP TABLE IF EXISTS `sellers`;
CREATE TABLE IF NOT EXISTS `sellers` (
  `seller_id` int NOT NULL AUTO_INCREMENT,
  `store_id` int NOT NULL,
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `password` varchar(255) NOT NULL,
  PRIMARY KEY (`seller_id`),
  KEY `store_id` (`store_id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `sellers`
--

INSERT INTO `sellers` (`seller_id`, `store_id`, `username`, `password`) VALUES
(1, 1, 'HenlinSBU', 'a6f2f068e22afb3f2f7b8ae295e20d7198cf285239239525126d7b1af44a8bc9'),
(2, 2, 'BelgianSBU', '58e44ffbed32ef1b6ee6a9b1775e624cd8e543fdd0445d072bc8133233318ab4'),
(3, 3, 'KarateSBU', 'f238da0efdabe1105b683d2d29f2782504704a6a9b4764bb9c336eec918633ed');

-- --------------------------------------------------------

--
-- Table structure for table `store`
--

DROP TABLE IF EXISTS `store`;
CREATE TABLE IF NOT EXISTS `store` (
  `store_id` int NOT NULL,
  `store_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  PRIMARY KEY (`store_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `store`
--

INSERT INTO `store` (`store_id`, `store_name`) VALUES
(1, 'Hen Lin'),
(2, 'Famous Belgian Waffles'),
(3, 'Karate Kid');

-- --------------------------------------------------------

--
-- Table structure for table `transactions`
--

DROP TABLE IF EXISTS `transactions`;
CREATE TABLE IF NOT EXISTS `transactions` (
  `transaction_id` int NOT NULL AUTO_INCREMENT,
  `order_number` varchar(50) NOT NULL,
  `store_id` int NOT NULL,
  `seller_id` int NOT NULL,
  `transaction_datetime` datetime NOT NULL,
  `mode_of_payment` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT 'Cash',
  PRIMARY KEY (`transaction_id`),
  KEY `store_id` (`store_id`),
  KEY `seller_id` (`seller_id`),
  KEY `order_number` (`order_number`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `transactions`
--

INSERT INTO `transactions` (`transaction_id`, `order_number`, `store_id`, `seller_id`, `transaction_datetime`, `mode_of_payment`) VALUES
(1, '5581', 1, 1, '2025-05-12 12:13:08', 'Cash'),
(2, '7123', 1, 1, '2025-05-12 12:13:20', 'Cash'),
(3, '1354', 2, 2, '2025-05-13 12:57:44', 'Cash'),
(4, '4579', 1, 1, '2025-05-15 15:39:30', 'Cash'),
(5, '9997', 1, 1, '2025-05-18 00:18:41', 'Cash');

--
-- Constraints for dumped tables
--

--
-- Constraints for table `orders`
--
ALTER TABLE `orders`
  ADD CONSTRAINT `orders_ibfk_1` FOREIGN KEY (`store_id`) REFERENCES `store` (`store_id`),
  ADD CONSTRAINT `orders_ibfk_2` FOREIGN KEY (`seller_id`) REFERENCES `sellers` (`seller_id`);

--
-- Constraints for table `products`
--
ALTER TABLE `products`
  ADD CONSTRAINT `products_ibfk_1` FOREIGN KEY (`store_id`) REFERENCES `store` (`store_id`);

--
-- Constraints for table `sellers`
--
ALTER TABLE `sellers`
  ADD CONSTRAINT `sellers_ibfk_1` FOREIGN KEY (`store_id`) REFERENCES `store` (`store_id`);

--
-- Constraints for table `transactions`
--
ALTER TABLE `transactions`
  ADD CONSTRAINT `transactions_ibfk_1` FOREIGN KEY (`store_id`) REFERENCES `store` (`store_id`),
  ADD CONSTRAINT `transactions_ibfk_2` FOREIGN KEY (`seller_id`) REFERENCES `sellers` (`seller_id`),
  ADD CONSTRAINT `transactions_ibfk_3` FOREIGN KEY (`order_number`) REFERENCES `orders` (`order_number`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
