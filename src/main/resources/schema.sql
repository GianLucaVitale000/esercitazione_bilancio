CREATE TABLE `operazioni` (
  `id` int NOT NULL AUTO_INCREMENT,
  `data` date NOT NULL,
  `descrizione` varchar(255) NOT NULL,
  `importo` double NOT NULL,
  `tipo` enum('ENTRATA','USCITA') NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
