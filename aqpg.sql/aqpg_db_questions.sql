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
-- Table structure for table `questions`
--

DROP TABLE IF EXISTS `questions`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `questions` (
  `question_id` bigint NOT NULL AUTO_INCREMENT,
  `correct_answer` varchar(255) DEFAULT NULL,
  `created_at` datetime(6) DEFAULT NULL,
  `difficulty` enum('EASY','HARD','MEDIUM') NOT NULL,
  `marks` int NOT NULL,
  `optiona` varchar(255) DEFAULT NULL,
  `optionb` varchar(255) DEFAULT NULL,
  `optionc` varchar(255) DEFAULT NULL,
  `optiond` varchar(255) DEFAULT NULL,
  `question_text` text NOT NULL,
  `question_type` enum('BOTH','DESCRIPTIVE','MCQ') NOT NULL,
  `added_by` bigint NOT NULL,
  `faculty_id` bigint DEFAULT NULL,
  `subject_id` bigint NOT NULL,
  PRIMARY KEY (`question_id`),
  KEY `FKcxj02rmbs7ra6i5dq4k00tq7k` (`added_by`),
  KEY `FKtp8s36r70sokbkmpii742q6l1` (`faculty_id`),
  KEY `FK_question_subject` (`subject_id`),
  CONSTRAINT `FK_question_subject` FOREIGN KEY (`subject_id`) REFERENCES `subject` (`subject_id`),
  CONSTRAINT `FKcxj02rmbs7ra6i5dq4k00tq7k` FOREIGN KEY (`added_by`) REFERENCES `users` (`user_id`),
  CONSTRAINT `FKo206dvvrqo8k1ujx32g1os6q3` FOREIGN KEY (`subject_id`) REFERENCES `subject` (`subject_id`),
  CONSTRAINT `FKtp8s36r70sokbkmpii742q6l1` FOREIGN KEY (`faculty_id`) REFERENCES `faculty` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=44 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `questions`
--

LOCK TABLES `questions` WRITE;
/*!40000 ALTER TABLE `questions` DISABLE KEYS */;
INSERT INTO `questions` VALUES (1,'Red','2025-11-05 13:40:16.036952','EASY',5,'Red','Blue','Yellow','None','nncn','MCQ',1,NULL,4),(2,'Red','2025-11-05 13:41:25.239020','MEDIUM',5,'Red','Blue','Yellow','None','what is the colour of apple','MCQ',1,NULL,5),(3,'E','2025-11-05 13:44:51.403416','EASY',5,'B','E','D','C','Which of these is a vowel?','BOTH',1,NULL,5),(4,'','2025-11-05 13:45:20.711870','EASY',5,'','','','','Write the first 5 letters of the alphabet.','BOTH',1,NULL,5),(5,'','2025-11-05 13:46:00.930759','EASY',5,'','','','','Write the opposite of “big”.','BOTH',1,NULL,5),(6,NULL,'2025-11-05 13:53:54.405953','EASY',10,NULL,NULL,NULL,NULL,'What do you see in the sky during the day?','DESCRIPTIVE',1,NULL,5),(7,'','2025-11-05 13:59:17.780769','EASY',5,'','','','','Write the opposite of “big”.','BOTH',1,NULL,5),(8,'Dogs','2025-11-05 14:00:41.991373','EASY',5,'Dog','Dogs','Cat','Book','Which of these is a plural word?','BOTH',1,NULL,5),(9,'D','2025-11-05 17:34:22.306156','EASY',5,'Sensors ','Actuators ',' Network Connectivity','All of the above Answer','Which of the following is a key component of IoT?','BOTH',1,NULL,4),(10,'','2025-11-05 17:34:56.642429','EASY',5,'','','','','Define IoT in your own words.','BOTH',1,NULL,4),(17,NULL,'2025-11-05 17:44:05.498372','EASY',5,NULL,NULL,NULL,NULL,'hgcc','DESCRIPTIVE',1,NULL,5),(19,'a','2025-11-05 17:45:15.703491','EASY',5,'a','b','c','d','ncncm','MCQ',1,NULL,5),(22,'B','2025-11-05 17:53:42.008883','EASY',5,'Queue ',' Stack','Linked List ','Tree Answer','Which data structure uses LIFO (Last In First Out) principle?','MCQ',1,NULL,6),(27,'a','2025-11-05 18:00:17.913152','EASY',5,'Red','b','c','d','lbcklsbc','MCQ',1,NULL,5),(28,'a','2025-11-05 18:06:56.315923','EASY',5,'Red','b','c','d','jfgfxfgxn','MCQ',1,NULL,4),(29,'a','2025-11-05 18:07:14.233012','EASY',5,'Red','b','c','d','gcmgcm','BOTH',1,NULL,4),(37,NULL,'2025-11-06 13:18:39.269166','EASY',10,NULL,NULL,NULL,NULL,'cghcgh?','DESCRIPTIVE',1,NULL,13),(38,'4','2025-11-06 13:52:18.083587','EASY',5,'Sensors ','Blue','Yellow','4','hsvcjhvjc \\','BOTH',1,NULL,14),(39,'','2025-11-06 13:53:34.392680','EASY',5,'','','','','shvmsvmn\\zv','BOTH',1,NULL,14),(40,'Red','2025-11-06 13:54:37.139122','EASY',5,'Red','Blue','Yellow','None','mn mnz cmzn ','MCQ',1,NULL,14),(41,NULL,'2025-11-06 13:55:54.561023','EASY',10,NULL,NULL,NULL,NULL,'what is ds?','DESCRIPTIVE',1,NULL,14),(42,'A','2025-11-06 13:57:54.366627','EASY',5,'data structure','data science','data scientis','none','what is ds','BOTH',1,NULL,14),(43,'','2025-11-06 13:58:33.379825','EASY',5,'','','','','what is data structure?','BOTH',1,NULL,14);
/*!40000 ALTER TABLE `questions` ENABLE KEYS */;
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
