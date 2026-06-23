CREATE DATABASE IF NOT EXISTS inventoryproject;
USE inventoryproject;

CREATE TABLE IF NOT EXISTS suppliers(
  supplier_code INT PRIMARY KEY NOT NULL,
  supplier_name NVARCHAR(50) NOT NULL
);

CREATE TABLE IF NOT EXISTS product_category(
  category_name NVARCHAR(50) NOT NULL,
  category_code INT PRIMARY KEY NOT NULL,
  supplier_id INT,
  FOREIGN KEY(supplier_id) REFERENCES suppliers(supplier_code) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS product_admin(
  product_name NVARCHAR(50) NOT NULL,
  product_code INT PRIMARY KEY NOT NULL,
  quantity INT NOT NULL,
  discount DOUBLE,
  price DOUBLE NOT NULL,
  pro_date DATE NOT NULL,
  exp_date DATE NOT NULL,
  category_id INT,
  FOREIGN KEY(category_id) REFERENCES product_category(category_code) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS product_client(
  category_name NVARCHAR(50) NOT NULL,
  product_name NVARCHAR(50) NOT NULL,
  discount DOUBLE,
  price DOUBLE NOT NULL,
  product_id INT,
  price_after_discount INT,
  FOREIGN KEY(product_id) REFERENCES product_admin(product_code) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS login(
  username NVARCHAR(50) NOT NULL UNIQUE,
  user_pass NVARCHAR(50) NOT NULL,
  user_type NVARCHAR(50) NOT NULL
);

CREATE TABLE IF NOT EXISTS cart (
  product_code INT,
  product_price INT NOT NULL,
  product_name NVARCHAR(50)
);

CREATE TABLE IF NOT EXISTS offer (
  product_name NVARCHAR(50),
  start_interval DATE,
  end_interval DATE,
  discount DOUBLE
);

INSERT INTO suppliers VALUES
(1,'Juhyna'),(2,'Edita'),(3,'Domty'),(4,'Egypt Foods'),
(5,'El-Rashidi el-mezan'),(6,'Arma Foods'),(7,'Pepsi'),(8,'Raw Salt'),(9,'Dream Food'),
(10,'Obour Land');

INSERT INTO product_category VALUES
('Food',1001,3),
('Backery',1002,2),
('Fruit and Vegetables',1003,10);

INSERT INTO product_admin VALUES
('Masrya Chicken',2001,100,0.5,100,'2022-12-14','2022-12-23',1001),
('Nasr City Meats',2002,105,0.3,105,'2022-12-14','2022-12-24',1001),
('Donna Apple pie',2003,109,0.2,20,'2022-12-14','2023-01-30',1002),
('Allam backeries',2004,1000,NULL,200,'2022-12-14','2023-02-12',1002),
('Apples',2005,320,NULL,100.5,'2022-12-14','2022-12-30',1003),
('Mango',2006,300,0.4,10,'2022-12-14','2023-03-30',1003);

INSERT INTO product_client (category_name,product_name,discount,price,product_id) VALUES
('Food','Masrya Chicken',NULL,100.5,2001),
('Food','Nasr City Meats',0.5,100,2002),
('Backery','Donna Apple Pie',0.3,105,2003),
('Backery','Allam backeries',0.2,20,2004),
('Fruit and Vegetables','Apples',NULL,200,2005),
('Fruit and Vegetables','Mango',NULL,100.5,2006);

INSERT INTO login VALUES
('Abdelwahed','1234','Admin'),
('Abdelrahman','1234','Admin'),
('Omar','1234','Admin'),
('Essam','1234','Admin'),
('Ahmed','1234','Admin'),
('Client','3456','Client');

INSERT INTO cart VALUES
(2001,100,'Masrya Chicken'),
(2002,105,'Nasr City Meats'),
(2003,20,'Donna Apple pie'),
(2004,200,'Allam backeries'),
(2005,100.5,'Apples'),
(2006,10,'Mango');

INSERT INTO offer VALUES
('Masrya Chicken','2022-12-14','2022-12-21',0.5),
('Nasr City Meats','2022-12-14','2023-01-01',0.3),
('Donna Apple pie','2022-12-14','2022-12-30',0.2),
('Mango','2022-12-14','2023-01-01',0.4);
