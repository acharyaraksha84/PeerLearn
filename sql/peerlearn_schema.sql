-- peerlearn_schema.sql
-- Creates database, tables, and sample data for the Peer Learning System
-- Run this as a single script after connecting to MySQL.

-- 0. Optional: drop existing DB if you re-run during development
DROP DATABASE IF EXISTS peerlearn;

-- 1. Create database
CREATE DATABASE peerlearn
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;
USE peerlearn;

-- 2. Students table
CREATE TABLE Students (
  student_id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  email VARCHAR(100) NOT NULL UNIQUE,
  dept VARCHAR(50) NOT NULL,
  year INT CHECK (year BETWEEN 1 AND 4),
  overall_rating FLOAT DEFAULT 0
) ENGINE=InnoDB;

-- 3. Subjects table
CREATE TABLE Subjects (
  subject_id INT AUTO_INCREMENT PRIMARY KEY,
  subject_name VARCHAR(100) NOT NULL,
  category VARCHAR(50) NOT NULL
) ENGINE=InnoDB;

-- 4. SkillRatings table
CREATE TABLE SkillRatings (
  skill_id INT AUTO_INCREMENT PRIMARY KEY,
  student_id INT NOT NULL,
  subject_id INT NOT NULL,
  skill_level INT CHECK (skill_level BETWEEN 1 AND 10),
  interest_level INT CHECK (interest_level BETWEEN 1 AND 10),
  UNIQUE (student_id, subject_id),
  FOREIGN KEY (student_id) REFERENCES Students(student_id) ON DELETE CASCADE ON UPDATE CASCADE,
  FOREIGN KEY (subject_id) REFERENCES Subjects(subject_id) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB;

-- 5. MatchRequests table
CREATE TABLE MatchRequests (
  request_id INT AUTO_INCREMENT PRIMARY KEY,
  requester_id INT NOT NULL,
  receiver_id INT NOT NULL,
  status ENUM('Pending','Accepted','Declined') DEFAULT 'Pending',
  match_score FLOAT NOT NULL,
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  FOREIGN KEY (requester_id) REFERENCES Students(student_id) ON DELETE CASCADE ON UPDATE CASCADE,
  FOREIGN KEY (receiver_id) REFERENCES Students(student_id) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB;

-- 6. StudySessions table
CREATE TABLE StudySessions (
  session_id INT AUTO_INCREMENT PRIMARY KEY,
  student1_id INT NOT NULL,
  student2_id INT NOT NULL,
  subject_id INT NOT NULL,
  session_date DATE NOT NULL,
  feedback_score FLOAT DEFAULT NULL,
  FOREIGN KEY (student1_id) REFERENCES Students(student_id) ON DELETE CASCADE ON UPDATE CASCADE,
  FOREIGN KEY (student2_id) REFERENCES Students(student_id) ON DELETE CASCADE ON UPDATE CASCADE,
  FOREIGN KEY (subject_id) REFERENCES Subjects(subject_id) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB;

-- 7. Notifications table
CREATE TABLE Notifications (
  notif_id INT AUTO_INCREMENT PRIMARY KEY,
  student_id INT NOT NULL,
  message VARCHAR(255) NOT NULL,
  notif_date DATETIME DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (student_id) REFERENCES Students(student_id) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB;

-- 8. Small sample data to test connectivity and relationships
INSERT INTO Students (name, email, dept, year) VALUES
('Manasvi B M','manasvi@example.com','CSE',3),
('Navami Bhat','navami@example.com','CSE',3),
('Manvith Kumar','manvith@example.com','ECE',4),
('Abhishek Bhat','abhi@example.com','CSE',2);

INSERT INTO Subjects (subject_name, category) VALUES
('Data Structures','CS'),
('Probability & Statistics','Math'),
('Machine Learning','CS');

INSERT INTO SkillRatings (student_id, subject_id, skill_level, interest_level) VALUES
(1,1,8,7),
(1,3,6,9),
(2,1,5,8),
(2,3,9,7),
(3,2,7,6),
(4,1,4,9);

-- Done. You can now SELECT from tables to verify.
