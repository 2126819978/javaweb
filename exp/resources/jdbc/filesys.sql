/*
SQLyog Ultimate v11.24 (32 bit)
MySQL - 8.0.29 : Database - filesys
*********************************************************************
*/

/*!40101 SET NAMES utf8 */;

/*!40101 SET SQL_MODE=''*/;

/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
CREATE DATABASE /*!32312 IF NOT EXISTS*/`filesys` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;

USE `filesys`;

/*Table structure for table `filemsg` */

DROP TABLE IF EXISTS `filemsg`;

CREATE TABLE `filemsg` (
  `fileid` int NOT NULL AUTO_INCREMENT,
  `username` varchar(32) NOT NULL,
  `filename` varchar(128) NOT NULL,
  `classification` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `filepath` varchar(128) NOT NULL,
  `releasedate` date NOT NULL,
  `rating` decimal(10,2) NOT NULL,
  `description` text,
  PRIMARY KEY (`fileid`)
) ENGINE=InnoDB AUTO_INCREMENT=55 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `filemsg` */

insert  into `filemsg`(`fileid`,`username`,`filename`,`classification`,`filepath`,`releasedate`,`rating`,`description`) values (1,'zhangsan','电信条例','决定条例','0bf6edde-e9c9-465f-a38c-0944f9e9ef77.pdf','2000-09-25','89.96',''),(2,'zhangsan','电子签名法','法律规定','b2166377-e395-4b44-814b-b9540ba788b7.pdf','2005-04-01','12.17',''),(3,'zhangsan','电子商务法','法律规定','c207093c-66a4-4e6e-aa43-c859d6cc5f88.pdf','2019-01-01','95.67',''),(4,'zhangsan','儿童个人信息网络保护规定','法律规定','e4634132-feb4-463b-8467-2bd7a355063b.pdf','2019-10-01','2.87',''),(5,'zhangsan','非经营性互联网信息服务备案管理办法','管理办法','1902a5e9-98bb-4a80-8eed-d495d8c9014a.pdf','2005-03-20','34.77',''),(6,'兰老师','个人信息安全规范','规范指南','5203d04c-9892-454e-b12a-cb2a9b1e799b.pdf','2020-10-01','89.21','GBT36276-2020'),(7,'zhangsan','个人信息保护法','法律规定','6b138f2a-f49b-439f-b5b6-23925a58f06a.pdf','2021-11-01','54.82',''),(8,'zhangsan','关键信息基础设施安全保护条例','决定条例','9f36dae5-c514-4e35-96d8-0d934c487a5f.pdf','2021-09-01','77.98',''),(9,'zhangsan','互联网IP地址备案管理办法','管理办法','4a660e41-ec49-43ca-b1a7-c093cd6cf8b4.pdf','2005-03-20','63.98',''),(10,'zhangsan','互联网安全保护技术措施规定','法律规定','e87ddd27-5f1b-4ac5-b0c2-fec68d0b03fe.pdf','2006-03-01','43.19',''),(11,'lisi','互联网保险业务监管办法','管理办法','8c0ab30b-3a24-4af6-b9dc-7a1e1b38e327.pdf','2021-02-01','14.84',''),(12,'lisi','互联网出版管理暂行规定','法律规定','8b68957c-e77e-4e99-b2a4-43bad6f46c85.pdf','2002-08-01','85.23',''),(13,'兰老师','互联网弹窗信息推送服务管理规定','法律规定','b29d8e12-eeec-4b93-99c0-cc8938786a84.pdf','2022-09-09','92.02',''),(14,'lisi','互联网电子邮件服务管理办法','管理办法','960eb1de-5233-42a3-b3ea-f512446ca9a1.pdf','2006-03-30','66.97',''),(15,'lisi','互联网广告管理暂行办法','管理办法','e418fc63-e655-488e-b663-8ff7ef6305c9.pdf','2016-09-01','64.08',''),(16,'zhangsan','互联网上网服务营业场所管理条例','决定条例','d5dff9b2-727a-4b32-965b-26eb515d84dd.pdf','2002-11-15','45.40',''),(17,'lisi','互联网视听服务管理规定','法律规定','f9b58f9b-54a7-43df-9fed-c415aec114ad.pdf','2008-01-31','21.80',''),(18,'lisi','互联网新闻信息服务管理规定','法律规定','263c75fb-78b1-4658-9d93-692048efe324.pdf','2017-06-01','97.50',''),(19,'zhangsan','互联网新闻信息服务许可管理实施细则','细则解释','bbcf3f02-e899-4b9e-964a-844f8b4055c1.pdf','2017-06-01','7.57',''),(20,'zhangsan','互联网信息服务管理办法','管理办法','9f403688-d638-4288-b971-1fe341bbd201.pdf','2000-09-25','12.87',''),(21,'lisi','互联网信息服务算法推荐管理规定','法律规定','9ec7f0dd-48d6-4d72-825f-062cc3d37173.pdf','2022-03-01','96.95',''),(22,'zhangsan','互联网信息服务算法推荐管理规定','法律规定','43a6ed38-c78d-48d9-94f5-3cacf636226b.pdf','2022-03-01','45.56',''),(23,'lisi','互联网药品信息服务管理办法','管理办法','5c9cd1d7-14b7-4eb8-9b0c-e2b9c2fdb0b8.pdf','2004-07-08','2.95',''),(24,'wangwu','互联网医疗保健信息服务管理办法','管理办法','bece2890-492b-486a-b3d8-b4ff943a30d8.pdf','2009-07-01','24.52',''),(25,'zhangsan','互联网用户公众账号信息服务管理规定','法律规定','733837e2-a650-4868-9ddc-5fb026cdd119.pdf','2022-08-01','22.39',''),(26,'zhangsan','互联网用户账号信息管理规定','法律规定','3babb1a3-9d5a-43e2-b6b8-9312265d08a0.pdf','2022-08-01','28.23',''),(27,'wangwu','互联网域名管理办法','管理办法','d26284b9-9b49-483b-baf6-0190d6f3727d.pdf','2017-11-01','21.61',''),(28,'wangwu','互联网著作权行政保护办法','管理办法','e09c4c81-a728-4845-93e1-2ae3de316383.pdf','2005-05-30','60.99',''),(29,'wangwu','互联网宗教信息服务管理办法','管理办法','43453c32-26fc-4235-9225-62e3d1674526.pdf','2017-06-01','68.29',''),(30,'wangwu','计算机病毒防治管理办法','管理办法','24ce6417-f4b2-4332-ba47-0a45aef1aba6.pdf','2000-04-26','53.19',''),(31,'zhangsan','计算机软件保护条例','决定条例','7210205f-e187-4cf1-b3d0-880aefa3868d.pdf','2013-03-01','10.70',''),(32,'lisi','计算机软件著作权登记办法','管理办法','475ec909-9f46-410c-aa3b-9676c50aadd1.pdf','2002-02-20','45.22',''),(33,'zhangsan','计算机信息网络国际联网安全保护管理办法','管理办法','29df0990-670c-474c-ab2b-fcad92ff7432.pdf','1997-12-30','22.12',''),(34,'lisi','计算机信息系统保密管理暂行规定','法律规定','e1a2a1a0-dfe0-4093-91fb-1beee0d040bf.pdf','1998-02-26','71.08',''),(35,'lisi','区块链信息服务管理规定','法律规定','eadfaa8c-e2c1-42d5-ba36-2495d459ecac.pdf','2019-02-15','4.57',''),(36,'zhangsan','全国人大常委会关于维护互联网安全的决定','决定条例','78a37844-9bce-47da-a44b-41b9d5e16d26.pdf','2000-12-28','20.91',''),(37,'zhangsan','全国人民代表大会常务委员会关于加强网络信息保护的决定','决定条例','171a1b0e-1823-4d47-83af-ea73114df731.pdf','2012-12-28','39.74',''),(38,'zhangsan','数据安全法','法律规定','fdb03899-1371-43de-a94c-17c5324a7cbf.pdf','2021-09-01','12.73',''),(39,'lisi','通信短信息服务管理规定','法律规定','800cb1e3-d573-42f9-aec9-261afd7505bc.pdf','2015-06-30','55.61',''),(40,'zhangsan','网络安全法','法律规定','018b3973-4270-4954-b6c2-531b39102434.pdf','2017-06-01','95.29',''),(41,'lisi','网络安全审查办法','管理办法','0477d815-39b3-4aed-acc8-e644d6f39677.pdf','2022-02-15','76.22',''),(42,'lisi','网络发票管理办法','管理办法','1506d1a4-e9fc-49de-bb70-e8e15d6c00b2.pdf','2013-04-01','47.68',''),(43,'zhangsan','网络数据安全管理条例-意见稿','决定条例','d82005b0-bbdd-429e-8b26-535f4d919d95.pdf','2021-11-14','43.68',''),(44,'zhangsan','网络信息内容生态治理规定','法律规定','2d1f8071-7abd-49a5-9a10-e1ed0c18c759.pdf','2020-03-01','98.99',''),(45,'zhangsan','信息网络传播权保护条例','决定条例','79b5d4bf-2d43-4515-9b7a-14919a39dd55.pdf','2006-07-01','34.27',''),(46,'兰老师','应用软件安全编程指南','规范指南','0f6ffe17-33c2-4740-a596-4f01916065b9.pdf','2020-11-01','63.15','GBT38674-2020'),(47,'zhangsan','中华人民共和国计算机信息系统安全保护条例','决定条例','7cadc9cf-53f9-4283-8004-8b2018365d99.pdf','1994-02-18','58.24',''),(48,'zhangsan','最高人民法院、最高人民检察院关于办理利用信息网络实施诽谤等刑事案件适用法律若干问题的解释','细则解释','bd840773-18e2-43e3-be7d-4f2688aeb30e.pdf','2020-12-23','58.01',''),(49,'zhangsan','最高人民法院、最高人民检察院关于办理侵犯公民个人信息刑事案件适用法律若干问题的解释','细则解释','75d2b905-25a3-477f-8431-946cf5444cfa.pdf','2013-09-10','64.53',''),(50,'兰老师','最高人民法院、最高人民检察院关于办理危害计算机信息系统安全刑事案件应用法律若干问题的解释','细则解释','ab88eed5-890b-4adc-bb4d-5494e454af38.pdf','2011-09-01','50.20',''),(51,'zhangsan','最高人民法院关于审理涉及计算机网络域名民事纠纷案件适用法律若干问题的解释','细则解释','59027a1d-f566-48d7-b5f2-87ebf85f9f8b.pdf','2020-12-23','66.79',''),(52,'兰老师','阿里巴巴Java开发手册','规范指南','a569029e-fd7c-422e-9b55-2300fee4142c.pdf','2017-09-25','100.00','');

/*Table structure for table `user` */

DROP TABLE IF EXISTS `user`;

CREATE TABLE `user` (
  `username` varchar(32) NOT NULL,
  `password` varchar(64) NOT NULL,
  `status` int NOT NULL DEFAULT '1',
  PRIMARY KEY (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `user` */

insert  into `user`(`username`,`password`,`status`) values ('1','1',0),('lisi','0DF2732E14AA5293599313872D5FCA20C094F1263ADEB0C1485E06CD489B5665',1),('wangwu','3E896BC202C1AC3354E12571E36D12D2443EFAFD56B3F252B3C4161300974E2C',1),('zhangsan','D6E8C8236D9576C5E06B617F58F80872E518AEBF98D681B832891D8DE7B59F45',1),('兰老师','0BCE0ACA240D36D9EA17F8AB62B4A25BEC68E706E0878DD455B08CBA2908D844',1);

/*Table structure for table `userinfo` */

DROP TABLE IF EXISTS `userinfo`;

CREATE TABLE `userinfo` (
  `username` varchar(32) NOT NULL,
  `email` varchar(128) NOT NULL,
  `gender` int NOT NULL DEFAULT '1',
  `type` json DEFAULT NULL,
  PRIMARY KEY (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `userinfo` */

insert  into `userinfo`(`username`,`email`,`gender`,`type`) values ('1','1',1,'[\"法律规定\"]'),('lisi','pzhlan@qq.com',1,'[\"法律规定\", \"管理办法\", \"决定条例\"]'),('wangwu','497620334@qq.com',1,'[\"法律规定\", \"管理办法\", \"决定条例\", \"细则解释\", \"规范指南\"]'),('zhangsan','1805566505@qq.com',0,'[\"法律规定\", \"管理办法\", \"规范指南\"]'),('兰老师','lanquanxiang@gmail.com',1,'[\"法律规定\", \"管理办法\"]');

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;
