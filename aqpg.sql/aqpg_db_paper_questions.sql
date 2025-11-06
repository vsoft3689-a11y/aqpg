-- MySQL dump 10.13  Distrib 8.0.44, for Win64 (x86_64)
--
-- Host: localhost    Database: aqpg_db
-- ------------------------------------------------------
-- Server version	8.0.44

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

--
-- Table structure for table `paper_questions`
--

DROP TABLE IF EXISTS `paper_questions`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `paper_questions` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `sequence_no` int DEFAULT NULL,
  `paper_id` bigint DEFAULT NULL,
  `question_id` bigint DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKi9r7tupkli9axmayx7s5jgtt5` (`paper_id`),
  KEY `FKie1rdvgocdlp1w33sh2xdr6sr` (`question_id`),
  CONSTRAINT `FKi9r7tupkli9axmayx7s5jgtt5` FOREIGN KEY (`paper_id`) REFERENCES `papers` (`paper_id`),
  CONSTRAINT `FKie1rdvgocdlp1w33sh2xdr6sr` FOREIGN KEY (`question_id`) REFERENCES `questions` (`question_id`)
) ENGINE=InnoDB AUTO_INCREMENT=36 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `paper_questions`
--

LOCK TABLES `paper_questions` WRITE;
/*!40000 ALTER TABLE `paper_questions` DISABLE KEYS */;
INSERT INTO `paper_questions` VALUES (1,NULL,1,2),(2,NULL,2,2),(3,NULL,3,2),(4,NULL,5,2),(5,NULL,6,6),(6,NULL,7,2),(7,NULL,7,6),(8,NULL,8,2),(9,NULL,8,6),(10,NULL,9,2),(11,NULL,9,6),(12,NULL,10,2),(13,NULL,10,6),(14,NULL,11,2),(15,NULL,11,6),(16,NULL,12,1),(17,NULL,13,1),(18,NULL,14,1),(19,NULL,15,1),(20,NULL,17,1),(21,NULL,18,2),(22,NULL,18,6),(23,NULL,18,17),(24,NULL,18,19),(25,NULL,18,27),(26,NULL,20,37),(27,NULL,23,40),(28,NULL,24,41),(29,NULL,25,2),(30,NULL,25,6),(31,NULL,25,17),(32,NULL,25,19),(33,NULL,25,27),(34,NULL,26,40),(35,NULL,26,41);
/*!40000 ALTER TABLE `paper_questions` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-11-06 17:13:00
