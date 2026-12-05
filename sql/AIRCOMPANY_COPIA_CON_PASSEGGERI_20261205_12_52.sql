-- MySQL dump 10.13  Distrib 8.0.38, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: aircompany_backup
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

SET @@GLOBAL.GTID_PURGED=/*!80000 '+'*/ 'd28c7cf5-e00f-11f1-85f9-7ec9ca87bd2a:1-51';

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
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `aerei`
--

LOCK TABLES `aerei` WRITE;
/*!40000 ALTER TABLE `aerei` DISABLE KEYS */;
INSERT INTO `aerei` VALUES (1,'Airbus','A320',42000,180,'ITA001',6100),(2,'Airbus','A321',48000,220,'ITA002',5900),(3,'Boeing','737-800',41413,189,'ITA003',5765),(4,'Boeing','737 MAX 8',45070,178,'ITA004',6570),(5,'Airbus','A350-900',142000,300,'ITA005',15000),(6,'Boeing','787-9',128850,290,'ITA006',14140),(7,'Embraer','E190',28080,100,'ITA007',4500),(8,'Airbus','A220-300',37400,130,'ITA008',6200),(9,'Boeing','777-300ER',167800,350,'ITA009',13650),(10,'Airbus','A330-300',124500,277,'ITA010',11750),(11,'FoxFlyer','F0X',47128,200,'FOX67',6000);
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
INSERT INTO `aeroporti` VALUES ('BLQ','Guglielmo Marconi','Bologna',1),('BRI','Karol Wojtyla','Bari',1),('CTA','Fontanarossa','Catania',2),('FCO','Leonardo da Vinci','Roma',4),('FLR','Amerigo Vespucci','Firenze',1),('LAX','Los Angeles International Airport','Los Angeles',4),('LIN','Linate','Milano',2),('MXP','Malpensa','Milano',2),('NAP','Capodichino','Napoli',1),('PMO','Falcone Borsellino','Palermo',2),('VCE','Marco Polo','Venezia',2);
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
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `bagagli`
--

LOCK TABLES `bagagli` WRITE;
/*!40000 ALTER TABLE `bagagli` DISABLE KEYS */;
INSERT INTO `bagagli` VALUES (1,1,15),(2,2,20),(3,3,12),(4,4,18),(5,5,23),(6,6,10),(7,7,17),(8,8,14),(9,9,25),(10,10,19);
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
  `fk_volo` int NOT NULL,
  `numero_biglietto` varchar(20) NOT NULL,
  `fk_stato` int NOT NULL,
  `fk_passeggero` int NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `numero_biglietto` (`numero_biglietto`),
  UNIQUE KEY `id` (`id`,`fk_volo`),
  UNIQUE KEY `uq_biglietto_passeggero_volo` (`fk_passeggero`,`fk_volo`),
  KEY `fk_volo` (`fk_volo`),
  KEY `fk_stato` (`fk_stato`),
  CONSTRAINT `biglietti_imbarco_ibfk_2` FOREIGN KEY (`fk_volo`) REFERENCES `voli` (`id`),
  CONSTRAINT `biglietti_imbarco_ibfk_3` FOREIGN KEY (`fk_stato`) REFERENCES `statibiglietti_imbarco` (`id`),
  CONSTRAINT `fk_biglietti_imbarco_passeggeri1` FOREIGN KEY (`fk_passeggero`) REFERENCES `passeggeri` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `biglietti_imbarco`
--

LOCK TABLES `biglietti_imbarco` WRITE;
/*!40000 ALTER TABLE `biglietti_imbarco` DISABLE KEYS */;
INSERT INTO `biglietti_imbarco` VALUES (1,1,'TICKET000001',1,9),(2,2,'TICKET000002',1,1),(3,3,'TICKET000003',2,10),(4,4,'TICKET000004',1,7),(5,5,'TICKET000005',2,5),(6,6,'TICKET000006',1,2),(7,7,'TICKET000007',1,4),(8,8,'TICKET000008',1,6),(9,9,'TICKET000009',1,8),(10,10,'TICKET000010',1,3);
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
  `password` varchar(255) NOT NULL,
  PRIMARY KEY (`cf`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `clienti`
--

LOCK TABLES `clienti` WRITE;
/*!40000 ALTER TABLE `clienti` DISABLE KEYS */;
INSERT INTO `clienti` VALUES ('BNCLGU85B12F205B','Luca','Bianchi','1985-02-12',''),('CNTLRA92F26L219F','Laura','Conti','1992-06-26',''),('FERRSA91M10H501J','Sara','Ferrari','1991-10-10',''),('FNTGNN78G07H501G','Giovanni','Fontana','1978-07-07',''),('GLLMRC88E15F205E','Marco','Galli','1988-05-15',''),('MRTPAO95H18F205H','Paola','Martini','1995-08-18',''),('NRIFNC75D04H501D','Francesca','Neri','1975-04-04',''),('PRZCST06P21H501E','Cristian','Perozzi','2006-09-21','$2a$10$yEniMXlYNUoDNIzmjvdnhew.V1qtT4WVfnT5kmVGb7ZgEAIGj7EOm'),('RSSLNZ83L29L219I','Lorenzo','Russo','1983-09-29',''),('RSSMRA80A01H501A','Mario','Rossi','1980-01-01',''),('RSSMRA80A01H501U','Mario','Rossi','1980-01-01','$2a$10$cAiTY9wvvhUisk/RM85.ZeYUC4tT2C084d3EsNU8aPqAbIJssSdAe'),('VRDGLI90C23L219C','Giulia','Verdi','1990-03-23','');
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
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `pagamenti`
--

LOCK TABLES `pagamenti` WRITE;
/*!40000 ALTER TABLE `pagamenti` DISABLE KEYS */;
INSERT INTO `pagamenti` VALUES (1,120.00,'EUR','CARTA','TRX000001','2026-12-01 10:05:00',3,1),(2,150.00,'EUR','PAYPAL','TRX000002','2026-12-01 11:05:00',3,2),(3,95.50,'EUR','CARTA','TRX000003','2026-12-01 12:05:00',2,3),(4,200.00,'EUR','BONIFICO','TRX000004','2026-12-02 09:05:00',3,4),(5,80.00,'EUR','CARTA','TRX000005','2026-12-02 10:05:00',1,5),(6,175.00,'EUR','PAYPAL','TRX000006','2026-12-02 11:05:00',3,6),(7,110.00,'EUR','CARTA','TRX000007',NULL,1,7),(8,220.00,'EUR','CARTA','TRX000008','2026-12-03 09:05:00',2,8),(9,130.00,'EUR','PAYPAL','TRX000009','2026-12-03 10:05:00',3,9),(10,90.00,'EUR','CARTA','TRX000010','2026-12-03 11:05:00',2,10);
/*!40000 ALTER TABLE `pagamenti` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `passeggeri`
--

DROP TABLE IF EXISTS `passeggeri`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `passeggeri` (
  `id` int NOT NULL AUTO_INCREMENT,
  `cf` varchar(16) NOT NULL,
  `nome` varchar(255) NOT NULL,
  `cognome` varchar(255) NOT NULL,
  `data` date NOT NULL,
  `fk_prenotazione` int NOT NULL,
  PRIMARY KEY (`id`),
  KEY `fk_passeggeri_prenotazioni1_idx` (`fk_prenotazione`),
  CONSTRAINT `fk_passeggeri_prenotazioni1` FOREIGN KEY (`fk_prenotazione`) REFERENCES `prenotazioni` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `passeggeri`
--

LOCK TABLES `passeggeri` WRITE;
/*!40000 ALTER TABLE `passeggeri` DISABLE KEYS */;
INSERT INTO `passeggeri` VALUES (1,'BNCLGU85B12F205B','Luca','Bianchi','1985-02-12',2),(2,'CNTLRA92F26L219F','Laura','Conti','1992-06-26',6),(3,'FERRSA91M10H501J','Sara','Ferrari','1991-10-10',10),(4,'FNTGNN78G07H501G','Giovanni','Fontana','1978-07-07',7),(5,'GLLMRC88E15F205E','Marco','Galli','1988-05-15',5),(6,'MRTPAO95H18F205H','Paola','Martini','1995-08-18',8),(7,'NRIFNC75D04H501D','Francesca','Neri','1975-04-04',4),(8,'RSSLNZ83L29L219I','Lorenzo','Russo','1983-09-29',9),(9,'RSSMRA80A01H501A','Mario','Rossi','1980-01-01',1),(10,'VRDGLI90C23L219C','Giulia','Verdi','1990-03-23',3);
/*!40000 ALTER TABLE `passeggeri` ENABLE KEYS */;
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
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `posti`
--

LOCK TABLES `posti` WRITE;
/*!40000 ALTER TABLE `posti` DISABLE KEYS */;
INSERT INTO `posti` VALUES (1,1,1,'1A'),(2,2,2,'2A'),(3,3,3,'3A'),(4,4,4,'4A'),(5,5,5,'5A'),(6,6,6,'6A'),(7,7,7,'7A'),(8,8,8,'8A'),(9,9,9,'9A'),(10,10,10,'10A');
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
  `fk_cliente_creatore` varchar(16) NOT NULL,
  `fk_volo` int NOT NULL,
  PRIMARY KEY (`id`),
  KEY `fk_stato` (`fk_stato`),
  KEY `fk_prenotazioni_clienti1_idx` (`fk_cliente_creatore`),
  KEY `fk_prenotazioni_voli1_idx` (`fk_volo`),
  CONSTRAINT `fk_prenotazioni_clienti1` FOREIGN KEY (`fk_cliente_creatore`) REFERENCES `clienti` (`cf`),
  CONSTRAINT `fk_prenotazioni_voli1` FOREIGN KEY (`fk_volo`) REFERENCES `voli` (`id`),
  CONSTRAINT `prenotazioni_ibfk_1` FOREIGN KEY (`fk_stato`) REFERENCES `statiprenotazioni` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `prenotazioni`
--

LOCK TABLES `prenotazioni` WRITE;
/*!40000 ALTER TABLE `prenotazioni` DISABLE KEYS */;
INSERT INTO `prenotazioni` VALUES (1,'2026-12-01 10:00:00',3,'RSSMRA80A01H501A',1),(2,'2026-12-01 11:00:00',3,'BNCLGU85B12F205B',2),(3,'2026-12-01 12:00:00',2,'VRDGLI90C23L219C',3),(4,'2026-12-02 09:00:00',3,'NRIFNC75D04H501D',4),(5,'2026-12-02 10:00:00',2,'GLLMRC88E15F205E',5),(6,'2026-12-02 11:00:00',3,'CNTLRA92F26L219F',6),(7,'2026-12-02 12:00:00',1,'FNTGNN78G07H501G',7),(8,'2026-12-03 09:00:00',2,'MRTPAO95H18F205H',8),(9,'2026-12-03 10:00:00',3,'RSSLNZ83L29L219I',9),(10,'2026-12-03 11:00:00',2,'FERRSA91M10H501J',10);
/*!40000 ALTER TABLE `prenotazioni` ENABLE KEYS */;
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
INSERT INTO `stati_voli` VALUES (5,'ATTERRATO'),(7,'CANCELLATO'),(2,'CHECK_IN_APERTO'),(10,'COMPLETATO'),(8,'DIROTTATO'),(3,'IMBARCO'),(6,'IN_RITARDO'),(4,'IN_VOLO'),(1,'PROGRAMMATO'),(9,'SOSPESO');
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
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `statibiglietti_imbarco`
--

LOCK TABLES `statibiglietti_imbarco` WRITE;
/*!40000 ALTER TABLE `statibiglietti_imbarco` DISABLE KEYS */;
INSERT INTO `statibiglietti_imbarco` VALUES (6,'ANNULLATO'),(2,'CHECK_IN_APERTO'),(3,'CHECK_IN_COMPLETATO'),(1,'EMESSO'),(4,'IMBARCATO'),(8,'NON_PRESENTATO'),(7,'RIMBORSATO'),(10,'SCADUTO'),(9,'SOSPESO'),(5,'UTILIZZATO');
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
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `statipagamenti`
--

LOCK TABLES `statipagamenti` WRITE;
/*!40000 ALTER TABLE `statipagamenti` DISABLE KEYS */;
INSERT INTO `statipagamenti` VALUES (5,'ANNULLATO'),(2,'AUTORIZZATO'),(3,'COMPLETATO'),(1,'IN_ATTESA'),(8,'IN_VERIFICA'),(7,'PARZIALMENTE_RIMBORSATO'),(4,'RIFIUTATO'),(6,'RIMBORSATO'),(9,'SCADUTO'),(10,'STORNATO');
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
INSERT INTO `statiprenotazioni` VALUES (4,'ANNULLATA'),(10,'COMPLETATA'),(2,'CONFERMATA'),(1,'IN_ATTESA'),(8,'MODIFICATA'),(3,'PAGATA'),(7,'PARZIALMENTE_RIMBORSATA'),(6,'RIMBORSATA'),(5,'SCADUTA'),(9,'SOSPESA');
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
) ENGINE=InnoDB AUTO_INCREMENT=14 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `voli`
--

LOCK TABLES `voli` WRITE;
/*!40000 ALTER TABLE `voli` DISABLE KEYS */;
INSERT INTO `voli` VALUES (1,'AZ100','FCO','MXP',1,1,'2027-01-10 08:00:00','2027-01-10 09:15:00'),(2,'AZ101','MXP','FCO',1,2,'2027-01-10 10:00:00','2027-01-10 11:15:00'),(3,'AZ200','FCO','NAP',2,3,'2027-01-11 09:00:00','2027-01-11 10:00:00'),(4,'AZ201','NAP','FCO',1,4,'2027-01-11 12:00:00','2027-01-11 13:00:00'),(5,'AZ300','FCO','VCE',1,5,'2027-01-12 07:30:00','2027-01-12 08:40:00'),(6,'AZ301','VCE','FCO',1,6,'2027-01-12 10:00:00','2027-01-12 11:10:00'),(7,'AZ400','FCO','BLQ',6,7,'2027-01-13 14:00:00','2027-01-13 15:00:00'),(8,'AZ500','FCO','CTA',1,8,'2027-01-14 08:30:00','2027-01-14 10:00:00'),(9,'AZ600','FCO','PMO',1,9,'2027-01-15 11:00:00','2027-01-15 12:15:00'),(10,'AZ700','FCO','BRI',1,10,'2027-01-16 16:00:00','2027-01-16 17:10:00'),(11,'AZ100','FCO','MXP',1,1,'2027-01-10 08:00:00','2027-01-10 09:15:00'),(12,'AZ100','FCO','MXP',1,1,'2027-09-22 05:00:00','2027-09-22 07:15:00'),(13,'W6600','FCO','BLQ',1,1,'2027-09-22 05:00:00','2027-09-22 07:15:00');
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

-- Dump completed on 2026-12-05 12:52:49
