CREATE DATABASE IF NOT EXISTS bloodbank_db; USE bloodbank_db;
CREATE TABLE IF NOT EXISTS users(id INT AUTO_INCREMENT PRIMARY KEY,username VARCHAR(50),password VARCHAR(50));
INSERT INTO users(username,password) VALUES('admin','admin123');
CREATE TABLE IF NOT EXISTS donors(id INT AUTO_INCREMENT PRIMARY KEY,name VARCHAR(100),email VARCHAR(100),blood_group VARCHAR(5),age INT,phone VARCHAR(15),donate_date DATE);
INSERT INTO donors(name,email,blood_group,age,phone,donate_date) VALUES('Rahul Verma','rahul@gmail.com','O+',25,'9876543210','2024-01-15'),('Priya Nair','priya@gmail.com','A+',30,'9123456789','2024-02-20'),('Arjun Mehta','arjun@gmail.com','B+',22,'9988776655','2024-03-10'),('Sneha Roy','sneha@gmail.com','AB-',35,'9765432109','2024-04-05');
