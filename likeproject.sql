-- MySQL dump 10.13  Distrib 8.0.36, for Win64 (x86_64)
--
-- Host: localhost    Database: likeproject
-- ------------------------------------------------------
-- Server version	8.0.36

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `article`
--

DROP TABLE IF EXISTS `article`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `article` (
  `article_id` bigint NOT NULL AUTO_INCREMENT,
  `user_id` bigint DEFAULT NULL COMMENT '对应用户id',
  `content` varchar(300) DEFAULT NULL COMMENT '文章内容',
  `timestamp` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '发布文章当前的时间戳',
  PRIMARY KEY (`article_id`),
  KEY `user_id` (`user_id`),
  CONSTRAINT `article_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `user` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `article`
--

LOCK TABLES `article` WRITE;
/*!40000 ALTER TABLE `article` DISABLE KEYS */;
INSERT INTO `article` VALUES (1,1001,'MySQL 外键使用技巧，新手必看！','2026-03-11 15:50:37'),(2,1001,'触发器实战：自动更新文章点赞数','2026-03-11 15:50:37'),(3,1002,'Python 操作MySQL数据库教程','2026-03-11 15:50:37'),(4,1003,'SQL 性能优化的3个小技巧','2026-03-11 15:50:37'),(5,1001,'自己测试的插入文章数据','2026-03-11 16:12:31');
/*!40000 ALTER TABLE `article` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `article_browse`
--

DROP TABLE IF EXISTS `article_browse`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `article_browse` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `uid` bigint NOT NULL COMMENT '用户ID',
  `aid` bigint NOT NULL COMMENT '文章ID',
  `browse_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '浏览时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `idx_uid_aid` (`uid`,`aid`),
  KEY `idx_uid` (`uid`),
  KEY `idx_aid` (`aid`),
  CONSTRAINT `article_browse_ibfk_1` FOREIGN KEY (`uid`) REFERENCES `user` (`id`),
  CONSTRAINT `article_browse_ibfk_2` FOREIGN KEY (`aid`) REFERENCES `article` (`article_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='用户浏览文章记录表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `article_browse`
--

LOCK TABLES `article_browse` WRITE;
/*!40000 ALTER TABLE `article_browse` DISABLE KEYS */;
/*!40000 ALTER TABLE `article_browse` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `article_collection`
--

DROP TABLE IF EXISTS `article_collection`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `article_collection` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `uid` bigint NOT NULL COMMENT '用户ID',
  `aid` bigint NOT NULL COMMENT '文章ID',
  `collection_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '收藏时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `idx_uid_aid` (`uid`,`aid`),
  KEY `idx_uid` (`uid`),
  KEY `idx_aid` (`aid`),
  CONSTRAINT `article_collection_ibfk_1` FOREIGN KEY (`uid`) REFERENCES `user` (`id`),
  CONSTRAINT `article_collection_ibfk_2` FOREIGN KEY (`aid`) REFERENCES `article` (`article_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='用户文章收藏表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `article_collection`
--

LOCK TABLES `article_collection` WRITE;
/*!40000 ALTER TABLE `article_collection` DISABLE KEYS */;
/*!40000 ALTER TABLE `article_collection` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `article_comment`
--

DROP TABLE IF EXISTS `article_comment`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `article_comment` (
  `article_id` bigint NOT NULL COMMENT '文章ID',
  `user_id` bigint NOT NULL COMMENT '评论用户ID',
  `content` varchar(500) NOT NULL COMMENT '评论内容',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '评论时间',
  PRIMARY KEY (`article_id`,`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `article_comment`
--

LOCK TABLES `article_comment` WRITE;
/*!40000 ALTER TABLE `article_comment` DISABLE KEYS */;
INSERT INTO `article_comment` VALUES (1,1001,'学习了，感谢博主分享！','2026-03-19 20:34:20'),(1,1002,'这个MySQL外键技巧太实用了！收藏了','2026-03-19 20:33:45'),(1,1003,'看完明白了，之前一直没搞懂触发器','2026-03-19 20:33:45'),(1,1004,'外键约束这块终于搞懂了','2026-03-19 20:34:20'),(2,1001,'感谢分享Python操作MySQL的实战经验！','2026-03-19 20:33:45'),(2,1002,'Python操作MySQL讲得很详细','2026-03-19 20:34:20'),(2,1003,'代码示例很清晰，直接能用','2026-03-19 20:34:20'),(2,1004,'跟着教程成功跑通了','2026-03-19 20:34:20'),(3,1001,'SQL优化确实很关键','2026-03-19 20:34:20'),(3,1002,'SQL优化的那3个小技巧很受用，谢谢分享！','2026-03-19 20:33:45'),(3,1003,'索引那部分讲得很好','2026-03-19 20:34:20'),(3,1004,'学到了很多实用技巧','2026-03-19 20:34:20');
/*!40000 ALTER TABLE `article_comment` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `article_like`
--

DROP TABLE IF EXISTS `article_like`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `article_like` (
  `article_id` bigint NOT NULL COMMENT '文章id',
  `user_id` bigint NOT NULL COMMENT 'user表用户id',
  `good` int DEFAULT NULL COMMENT '1代表已经点赞，若用户取消点赞则直接删除整条数据',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`article_id`,`user_id`),
  KEY `user_id` (`user_id`),
  CONSTRAINT `article_like_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `user` (`id`),
  CONSTRAINT `article_like_ibfk_2` FOREIGN KEY (`article_id`) REFERENCES `article` (`article_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `article_like`
--

LOCK TABLES `article_like` WRITE;
/*!40000 ALTER TABLE `article_like` DISABLE KEYS */;
INSERT INTO `article_like` VALUES (1,1001,1,'2026-03-19 20:05:01'),(1,1002,1,'2026-03-19 20:05:01'),(3,1001,1,'2026-03-19 20:05:01'),(3,1003,1,'2026-03-19 20:05:01'),(5,1002,1,'2026-03-19 20:05:01');
/*!40000 ALTER TABLE `article_like` ENABLE KEYS */;
UNLOCK TABLES;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb3 */ ;
/*!50003 SET character_set_results = utf8mb3 */ ;
/*!50003 SET collation_connection  = utf8mb3_general_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
/*!50003 CREATE*/ /*!50017 DEFINER=`root`@`localhost`*/ /*!50003 TRIGGER `likecount_up` AFTER INSERT ON `article_like` FOR EACH ROW BEGIN
    UPDATE article
    SET like_count = like_count + 1
    WHERE article.article_id = NEW.article_id;
END */;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb3 */ ;
/*!50003 SET character_set_results = utf8mb3 */ ;
/*!50003 SET collation_connection  = utf8mb3_general_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
/*!50003 CREATE*/ /*!50017 DEFINER=`root`@`localhost`*/ /*!50003 TRIGGER `likecount_down` AFTER DELETE ON `article_like` FOR EACH ROW BEGIN
    UPDATE article
    SET like_count = like_count - 1
    WHERE article.article_id = OLD.article_id;
END */;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;

--
-- Table structure for table `blog`
--

DROP TABLE IF EXISTS `blog`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `blog` (
  `user_id` bigint NOT NULL COMMENT '代表用户表id',
  `fans_count` bigint DEFAULT NULL COMMENT '代表总粉丝数',
  `like_count` bigint DEFAULT NULL COMMENT '代表总获赞数',
  PRIMARY KEY (`user_id`),
  CONSTRAINT `blog_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `user` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `blog`
--

LOCK TABLES `blog` WRITE;
/*!40000 ALTER TABLE `blog` DISABLE KEYS */;
INSERT INTO `blog` VALUES (1001,0,0),(1002,0,0),(1003,0,0);
/*!40000 ALTER TABLE `blog` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `fans`
--

DROP TABLE IF EXISTS `fans`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `fans` (
  `follower` bigint NOT NULL COMMENT '关注人',
  `followee` bigint NOT NULL COMMENT '被关注人',
  PRIMARY KEY (`follower`,`followee`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `fans`
--

LOCK TABLES `fans` WRITE;
/*!40000 ALTER TABLE `fans` DISABLE KEYS */;
INSERT INTO `fans` VALUES (1002,1001),(1003,1001),(1004,1002);
/*!40000 ALTER TABLE `fans` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `permission`
--

DROP TABLE IF EXISTS `permission`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `permission` (
  `pid` bigint NOT NULL AUTO_INCREMENT COMMENT '权限id',
  `pname` varchar(20) DEFAULT NULL COMMENT '权限名',
  `code` varchar(100) NOT NULL DEFAULT '' COMMENT '权限标识，如 article:add',
  PRIMARY KEY (`pid`)
) ENGINE=InnoDB AUTO_INCREMENT=22 DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `permission`
--

LOCK TABLES `permission` WRITE;
/*!40000 ALTER TABLE `permission` DISABLE KEYS */;
INSERT INTO `permission` VALUES (1,'文章基础点赞','article:like'),(2,'文章评论','article:comment'),(3,'文章浏览','article:view'),(4,'文章收藏','article:collect'),(5,'查看审核通过的内容','content:audit:passed'),(6,'内容创作','article:create'),(7,'编辑文章','article:edit'),(8,'删除文章','article:delete'),(9,'互动管理','interaction:manage'),(10,'查看自身内容审核进度','audit:progress:view'),(11,'批量创造','article:batch:create'),(12,'员工管理','staff:manage'),(13,'商业变现','merchant:monetize'),(14,'查看企业内容审核统计','enterprise:audit:stats'),(15,'管控用户','user:control'),(16,'管控内容','content:control'),(17,'系统配置','system:config'),(18,'分配审核员权限','auditor:assign'),(19,'内容审核','content:audit:internal'),(20,'审核日志查询权限','audit:log:query'),(21,'查看AI审核辅助结果','audit:ai:assist');
/*!40000 ALTER TABLE `permission` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `role`
--

DROP TABLE IF EXISTS `role`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `role` (
  `rid` bigint NOT NULL AUTO_INCREMENT,
  `rname` varchar(20) DEFAULT NULL COMMENT '角色名称',
  `rcode` varchar(50) NOT NULL COMMENT '角色英文标识',
  PRIMARY KEY (`rid`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `role`
--

LOCK TABLES `role` WRITE;
/*!40000 ALTER TABLE `role` DISABLE KEYS */;
INSERT INTO `role` VALUES (1,'普通用户','USER'),(2,'创作者','CREATOR'),(3,'企业用户','ENTERPRISE'),(4,'管理员','ADMIN'),(5,'内容审核员','AUDITOR');
/*!40000 ALTER TABLE `role` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `role_permission`
--

DROP TABLE IF EXISTS `role_permission`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `role_permission` (
  `rid` bigint DEFAULT NULL,
  `pid` bigint DEFAULT NULL,
  KEY `f1_role_permission` (`rid`),
  KEY `f2_role_permission` (`pid`),
  CONSTRAINT `f1_role_permission` FOREIGN KEY (`rid`) REFERENCES `role` (`rid`),
  CONSTRAINT `f2_role_permission` FOREIGN KEY (`pid`) REFERENCES `permission` (`pid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `role_permission`
--

LOCK TABLES `role_permission` WRITE;
/*!40000 ALTER TABLE `role_permission` DISABLE KEYS */;
INSERT INTO `role_permission` VALUES (2,6),(2,7),(2,8),(2,9),(2,10),(3,11),(3,12),(3,13),(3,14),(4,1),(4,2),(4,3),(4,4),(4,5),(4,6),(4,7),(4,8),(4,9),(4,10),(4,11),(4,12),(4,13),(4,14),(4,15),(4,16),(4,17),(4,18),(5,19),(5,20),(5,21),(1,1),(1,2),(1,3),(1,4),(1,5);
/*!40000 ALTER TABLE `role_permission` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `user`
--

DROP TABLE IF EXISTS `user`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `user` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `name` varchar(30) DEFAULT NULL,
  `phone` bigint DEFAULT NULL,
  `email` varchar(30) DEFAULT NULL,
  `password` varchar(300) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `number` (`phone`),
  UNIQUE KEY `phone` (`phone`)
) ENGINE=InnoDB AUTO_INCREMENT=1009 DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user`
--

LOCK TABLES `user` WRITE;
/*!40000 ALTER TABLE `user` DISABLE KEYS */;
INSERT INTO `user` VALUES (1001,'张三',19874839087,NULL,'$2a$10$T0ahAwPArtptJaqaoTfuUeV2Ev.DbjyxLsYGNaNxdeTQkK0Ax6NUi'),(1002,'李四',17382929192,NULL,'$2a$10$V2ECiB6o/PRGyLYC516lhuhsvw5joz7YnNzOBNdk6.dqbB92iYzaO'),(1003,'王五',13234829091,NULL,'$2a$10$mOzNgJdeh3VAJIPa5QlSseOhBGAFfCZesZh6wiwfMii2CsZ4WUZtW'),(1004,'赵六',17899883723,NULL,'$2a$10$v1B9e0.cyXVBO451uhHwau79skNO7qKkvkHMvxvd9WVbhRUMaW26S'),(1005,'赵云',17899821833,NULL,'$2a$10$spxEHc6D6yJTeV1dBB64/.TufZfCDtzbswFaYw1PqsA0e7am1Gq5O'),(1006,'小明',NULL,'10032934@qq.com','$2a$10$6P1/dZy7YxvkHef3vEDvoOqAqWBGB6UJPJp8bB6Q1g3fDBqGTm6Im'),(1007,'李白',13249876543,NULL,'$2a$10$mHE91w.1bfp6uxn3OT.bcODab4ty1/tCqEBs6VJY.xh.IObANTDsC'),(1008,'老老李',12312313225,NULL,'$2a$10$vUfmdC207GWDidhlJR/9d.zZwoguevTulDxgm9p1h6GKezxcoVJhG');
/*!40000 ALTER TABLE `user` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `user_collections`
--

DROP TABLE IF EXISTS `user_collections`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `user_collections` (
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `article_id` bigint NOT NULL COMMENT '文章ID',
  `created_at` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '收藏时间',
  PRIMARY KEY (`user_id`,`article_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user_collections`
--

LOCK TABLES `user_collections` WRITE;
/*!40000 ALTER TABLE `user_collections` DISABLE KEYS */;
/*!40000 ALTER TABLE `user_collections` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `user_role`
--

DROP TABLE IF EXISTS `user_role`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `user_role` (
  `uid` bigint DEFAULT NULL,
  `rid` bigint DEFAULT NULL,
  KEY `f_user_role` (`uid`),
  KEY `fe_user_role` (`rid`),
  CONSTRAINT `f_user_role` FOREIGN KEY (`uid`) REFERENCES `user` (`id`),
  CONSTRAINT `fe_user_role` FOREIGN KEY (`rid`) REFERENCES `role` (`rid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user_role`
--

LOCK TABLES `user_role` WRITE;
/*!40000 ALTER TABLE `user_role` DISABLE KEYS */;
INSERT INTO `user_role` VALUES (1001,1),(1002,2),(1003,3),(1004,1),(1005,4),(1006,5),(1007,2);
/*!40000 ALTER TABLE `user_role` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-03-25 21:31:04
