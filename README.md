# PeerLearn 🎓  
## Intelligent Study Partner Recommendation System

PeerLearn is a Java-based academic collaboration platform designed to help students
connect with suitable study partners based on shared subject interests and
complementary skill levels. The system supports multiple users simultaneously and
ensures that updates such as match requests and notifications are reflected in
real time using a centralized MySQL database.

---

## 🚀 Key Features

- Student registration and login system  
- Subject-wise skill and interest rating  
- Intelligent peer matching using a stored procedure  
- Match request workflow (send, accept, decline)  
- Automatic notifications using database triggers  
- Study session scheduling and tracking  
- Real-time UI updates using auto-refresh  
- Multi-user access across different systems  

---

## 🛠️ Technologies Used

### Frontend
- JavaFX  
- FXML  

### Backend
- Java  
- JDBC  

### Database
- MySQL  

### Database Concepts Applied
- ER Modeling  
- Normalization up to 3NF  
- Stored Procedures  
- Triggers  
- Foreign Key Constraints  

---

## 🗂️ Database Design

### Tables
- **Students** – stores student details and login credentials  
- **Subjects** – maintains academic subjects and categories  
- **SkillRatings** – records skill and interest levels per subject  
- **MatchRequests** – manages peer match requests  
- **StudySessions** – stores scheduled study sessions  
- **Notifications** – stores system-generated alerts  

### Stored Procedure
- **FindTopMatches(student_id, subject_id)**  
  - Returns top peer matches based on skill complement and interest similarity  

### Trigger
- Automatically inserts notifications when a match request is accepted  

---

## ▶️ How to Run the Project

### Step 1: Navigate to Project Directory
### Step 2: Compile the Project
javac --module-path "lib/javafx/lib" --add-modules javafx.controls,javafx.fxml -cp "lib/*;src" src/*.java

### Step 3: Run the Application
java --module-path "lib/javafx/lib" --add-modules javafx.controls,javafx.fxml -cp "lib/*;src" App

## 👥 Multi-User Testing

The system supports multiple users simultaneously.
### To test real-time behavior:

- Open two command prompts

- Run the application in both

- Login using different student accounts

- Send and accept match requests to observe live notifications

## 📌 Project Highlights

- Demonstrates practical use of DBMS concepts in a real-world application

- Ensures data consistency and automation through triggers and procedures

- Designed with a modular DAO-based architecture

- Suitable for academic evaluation and real-time demonstrations

## 📚 Academic Use

This project was developed as part of a Database Management Systems (DBMS) course
to demonstrate the application of database design, normalization, and Java-based
frontend integration in a multi-user environment.
