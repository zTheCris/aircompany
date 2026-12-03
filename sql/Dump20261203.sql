-- MySQL dump 10.13  Distrib 8.0.38, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: aircompany
-- ------------------------------------------------------
-- Server version	26.10.0

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
SET @MYSQLDUMP_TEMP_LOG_BIN = @@SESSION.SQL_LOG_BIN;
SET @@SESSION.SQL_LOG_BIN= 0;

--
-- GTID state at the beginning of the backup 
--

SET @@GLOBAL.GTID_PURGED=/*!80000 '+'*/ 'd28c7cf5-e00f-11f1-85f9-7ec9ca87bd2a:1-26';

--
-- Table structure for table `aerei`
--

DROP TABLE IF EXISTS `aerei`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `aerei` (
  `id` int NOT NULL AUTO_INCREMENT,
  `produttore` varchar(255) NOT NULL,
  `nome` varchar(255) NOT NULL,
  `peso` bigint NOT NULL,
  `numero_posti` int NOT NULL,
  `codice_registrazione` varchar(6) NOT NULL,
  `autonomia` int NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `codice_registrazione` (`codice_registrazione`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `aerei`
--

LOCK TABLES `aerei` WRITE;
/*!40000 ALTER TABLE `aerei` DISABLE KEYS */;
/*!40000 ALTER TABLE `aerei` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `aeroporti`
--

DROP TABLE IF EXISTS `aeroporti`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `aeroporti` (
  `codice_aeroporto` varchar(3) NOT NULL,
  `nome` varchar(255) NOT NULL,
  `citta` varchar(255) NOT NULL,
  `piste` int NOT NULL,
  PRIMARY KEY (`codice_aeroporto`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `aeroporti`
--

LOCK TABLES `aeroporti` WRITE;
/*!40000 ALTER TABLE `aeroporti` DISABLE KEYS */;
/*!40000 ALTER TABLE `aeroporti` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `bagagli`
--

DROP TABLE IF EXISTS `bagagli`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `bagagli` (
  `id` int NOT NULL AUTO_INCREMENT,
  `fk_bigliettoimbarco` int NOT NULL,
  `peso_bagaglio` int DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `fk_bigliettoimbarco` (`fk_bigliettoimbarco`),
  CONSTRAINT `bagagli_ibfk_1` FOREIGN KEY (`fk_bigliettoimbarco`) REFERENCES `biglietti_imbarco` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `bagagli`
--

LOCK TABLES `bagagli` WRITE;
/*!40000 ALTER TABLE `bagagli` DISABLE KEYS */;
/*!40000 ALTER TABLE `bagagli` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `biglietti_imbarco`
--

DROP TABLE IF EXISTS `biglietti_imbarco`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `biglietti_imbarco` (
  `id` int NOT NULL AUTO_INCREMENT,
  `fk_prenotazione` int NOT NULL,
  `fk_volo` int NOT NULL,
  `numero_biglietto` varchar(20) NOT NULL,
  `fk_cf` varchar(16) NOT NULL,
  `fk_stato` int NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `numero_biglietto` (`numero_biglietto`),
  UNIQUE KEY `fk_cf` (`fk_cf`,`fk_volo`),
  UNIQUE KEY `id` (`id`,`fk_volo`),
  KEY `fk_prenotazione` (`fk_prenotazione`,`fk_cf`),
  KEY `fk_volo` (`fk_volo`),
  KEY `fk_stato` (`fk_stato`),
  CONSTRAINT `biglietti_imbarco_ibfk_1` FOREIGN KEY (`fk_prenotazione`, `fk_cf`) REFERENCES `prenotazioni_clienti` (`fk_prenotazione`, `fk_cf`),
  CONSTRAINT `biglietti_imbarco_ibfk_2` FOREIGN KEY (`fk_volo`) REFERENCES `voli` (`id`),
  CONSTRAINT `biglietti_imbarco_ibfk_3` FOREIGN KEY (`fk_stato`) REFERENCES `statibiglietti_imbarco` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `biglietti_imbarco`
--

LOCK TABLES `biglietti_imbarco` WRITE;
/*!40000 ALTER TABLE `biglietti_imbarco` DISABLE KEYS */;
/*!40000 ALTER TABLE `biglietti_imbarco` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `clienti`
--

DROP TABLE IF EXISTS `clienti`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `clienti` (
  `cf` varchar(16) NOT NULL,
  `nome` varchar(255) NOT NULL,
  `cognome` varchar(255) NOT NULL,
  `data` date NOT NULL,
  PRIMARY KEY (`cf`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `clienti`
--

LOCK TABLES `clienti` WRITE;
/*!40000 ALTER TABLE `clienti` DISABLE KEYS */;
/*!40000 ALTER TABLE `clienti` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `pagamenti`
--

DROP TABLE IF EXISTS `pagamenti`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `pagamenti` (
  `id` int NOT NULL AUTO_INCREMENT,
  `importo` decimal(10,2) NOT NULL,
  `valuta` varchar(3) NOT NULL,
  `metodo` varchar(50) DEFAULT NULL,
  `codice_transazione` varchar(255) DEFAULT NULL,
  `data_pagamento` datetime DEFAULT NULL,
  `fk_stato` int NOT NULL,
  `fk_prenotazione` int NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `codice_transazione` (`codice_transazione`),
  KEY `fk_prenotazione` (`fk_prenotazione`),
  KEY `pagamenti_ibfk_1` (`fk_stato`),
  CONSTRAINT `pagamenti_ibfk_1` FOREIGN KEY (`fk_stato`) REFERENCES `statipagamenti` (`id`),
  CONSTRAINT `pagamenti_ibfk_2` FOREIGN KEY (`fk_prenotazione`) REFERENCES `prenotazioni` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `pagamenti`
--

LOCK TABLES `pagamenti` WRITE;
/*!40000 ALTER TABLE `pagamenti` DISABLE KEYS */;
/*!40000 ALTER TABLE `pagamenti` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `posti`
--

DROP TABLE IF EXISTS `posti`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `posti` (
  `id` int NOT NULL AUTO_INCREMENT,
  `fk_bigliettoimbarco` int NOT NULL,
  `fk_volo` int NOT NULL,
  `posto` varchar(3) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `fk_volo` (`fk_volo`,`posto`),
  UNIQUE KEY `uq_posto_biglietto` (`fk_bigliettoimbarco`),
  KEY `fk_bigliettoimbarco` (`fk_bigliettoimbarco`,`fk_volo`),
  CONSTRAINT `posti_ibfk_1` FOREIGN KEY (`fk_bigliettoimbarco`, `fk_volo`) REFERENCES `biglietti_imbarco` (`id`, `fk_volo`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `posti`
--

LOCK TABLES `posti` WRITE;
/*!40000 ALTER TABLE `posti` DISABLE KEYS */;
/*!40000 ALTER TABLE `posti` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `prenotazioni`
--

DROP TABLE IF EXISTS `prenotazioni`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `prenotazioni` (
  `id` int NOT NULL AUTO_INCREMENT,
  `data_prenotazione` datetime NOT NULL,
  `fk_stato` int NOT NULL,
  PRIMARY KEY (`id`),
  KEY `fk_stato` (`fk_stato`),
  CONSTRAINT `prenotazioni_ibfk_1` FOREIGN KEY (`fk_stato`) REFERENCES `statiprenotazioni` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `prenotazioni`
--

LOCK TABLES `prenotazioni` WRITE;
/*!40000 ALTER TABLE `prenotazioni` DISABLE KEYS */;
/*!40000 ALTER TABLE `prenotazioni` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `prenotazioni_clienti`
--

DROP TABLE IF EXISTS `prenotazioni_clienti`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `prenotazioni_clienti` (
  `fk_prenotazione` int NOT NULL,
  `fk_cf` varchar(16) NOT NULL,
  PRIMARY KEY (`fk_prenotazione`,`fk_cf`),
  KEY `fk_cf` (`fk_cf`),
  CONSTRAINT `prenotazioni_clienti_ibfk_1` FOREIGN KEY (`fk_prenotazione`) REFERENCES `prenotazioni` (`id`),
  CONSTRAINT `prenotazioni_clienti_ibfk_2` FOREIGN KEY (`fk_cf`) REFERENCES `clienti` (`cf`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `prenotazioni_clienti`
--

LOCK TABLES `prenotazioni_clienti` WRITE;
/*!40000 ALTER TABLE `prenotazioni_clienti` DISABLE KEYS */;
/*!40000 ALTER TABLE `prenotazioni_clienti` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `stati_voli`
--

DROP TABLE IF EXISTS `stati_voli`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `stati_voli` (
  `id` int NOT NULL,
  `nome` varchar(255) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `nome` (`nome`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `stati_voli`
--

LOCK TABLES `stati_voli` WRITE;
/*!40000 ALTER TABLE `stati_voli` DISABLE KEYS */;
/*!40000 ALTER TABLE `stati_voli` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `statibiglietti_imbarco`
--

DROP TABLE IF EXISTS `statibiglietti_imbarco`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `statibiglietti_imbarco` (
  `id` int NOT NULL AUTO_INCREMENT,
  `nome` varchar(50) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `nome` (`nome`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `statibiglietti_imbarco`
--

LOCK TABLES `statibiglietti_imbarco` WRITE;
/*!40000 ALTER TABLE `statibiglietti_imbarco` DISABLE KEYS */;
/*!40000 ALTER TABLE `statibiglietti_imbarco` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `statipagamenti`
--

DROP TABLE IF EXISTS `statipagamenti`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `statipagamenti` (
  `id` int NOT NULL AUTO_INCREMENT,
  `nome` varchar(50) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `nome` (`nome`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `statipagamenti`
--

LOCK TABLES `statipagamenti` WRITE;
/*!40000 ALTER TABLE `statipagamenti` DISABLE KEYS */;
/*!40000 ALTER TABLE `statipagamenti` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `statiprenotazioni`
--

DROP TABLE IF EXISTS `statiprenotazioni`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `statiprenotazioni` (
  `id` int NOT NULL,
  `nome` varchar(255) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `nome` (`nome`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `statiprenotazioni`
--

LOCK TABLES `statiprenotazioni` WRITE;
/*!40000 ALTER TABLE `statiprenotazioni` DISABLE KEYS */;
/*!40000 ALTER TABLE `statiprenotazioni` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `voli`
--

DROP TABLE IF EXISTS `voli`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `voli` (
  `id` int NOT NULL AUTO_INCREMENT,
  `numero_volo` varchar(6) NOT NULL,
  `fk_aeroporto_partenza` varchar(3) NOT NULL,
  `fk_aeroporto_destinazione` varchar(3) NOT NULL,
  `fk_stato` int NOT NULL,
  `fk_aereo` int NOT NULL,
  `orario_partenza` datetime NOT NULL,
  `orario_arrivo` datetime NOT NULL,
  PRIMARY KEY (`id`),
  KEY `fk_stato` (`fk_stato`),
  KEY `fk_aeroporto_partenza` (`fk_aeroporto_partenza`),
  KEY `fk_aeroporto_destinazione` (`fk_aeroporto_destinazione`),
  KEY `fk_aereo` (`fk_aereo`),
  CONSTRAINT `voli_ibfk_1` FOREIGN KEY (`fk_stato`) REFERENCES `stati_voli` (`id`),
  CONSTRAINT `voli_ibfk_2` FOREIGN KEY (`fk_aeroporto_partenza`) REFERENCES `aeroporti` (`codice_aeroporto`),
  CONSTRAINT `voli_ibfk_3` FOREIGN KEY (`fk_aeroporto_destinazione`) REFERENCES `aeroporti` (`codice_aeroporto`),
  CONSTRAINT `voli_ibfk_4` FOREIGN KEY (`fk_aereo`) REFERENCES `aerei` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `voli`
--

LOCK TABLES `voli` WRITE;
/*!40000 ALTER TABLE `voli` DISABLE KEYS */;
/*!40000 ALTER TABLE `voli` ENABLE KEYS */;
UNLOCK TABLES;
SET @@SESSION.SQL_LOG_BIN = @MYSQLDUMP_TEMP_LOG_BIN;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-03 15:13:35
