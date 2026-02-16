# 🎵 RevPlay – Console-Based Music Streaming Application

RevPlay is a modular, console-based music streaming application built using **Core Java** and **JDBC**, following the **MVC (Model–View–Controller)** architectural pattern.  
It simulates the core functionalities of modern music streaming platforms by allowing users to explore, organize, and interact with **songs, artists, albums, playlists, and podcasts**.

The system supports **role-based access** for both **Listeners (Users)** and **Musicians (Artists)** and is designed with **clean coding practices, layered architecture, and scalability** in mind.  
The project can be extended in the future into a **web or mobile application** using frameworks like **Spring Boot**.

---

## 🚀 Features

### 👤 Listener (User)
- Secure registration and login  
- Search songs, artists, albums, playlists, and podcasts  
- Browse content by genre, artist, and album  
- Create, update, and delete playlists (public/private)  
- Add and remove songs from playlists  
- Mark songs as favorites and view favorite list  
- Simulate music player controls (play, pause, skip, repeat)  
- View recently played songs and listening history  

### 🎤 Artist (Musician)
- Register and login as artist  
- Create and manage artist profile (bio, genre, social links)  
- Upload songs with metadata (title, album, genre, duration, release date)  
- Create albums and add songs to albums  
- Update and delete uploaded songs and albums  
- View play count and engagement statistics  
- See which users added their songs to favorites  

### 🔐 Common
- Change password  
- Forgot password recovery using security questions  
- Input validation and meaningful error handling  

---

## 🧱 Tech Stack

- **Language:** Java  
- **Architecture:** MVC (Model–View–Controller)  
- **Database:** MySQL  
- **Connectivity:** JDBC  
- **Tools:** Eclipse IDE, Git, GitHub  

---

## 🗂️ Project Structure

```
src/com/revplay
│
├── main        → Application entry point (RevPlayApp.java)
├── controller  → Handles user interactions
├── service     → Business logic layer
├── dao         → Database access using JDBC
├── model       → Entity classes (User, Artist, Song, Playlist, Album)
└── util        → DB connection and utility classes

```
---

## ▶️ How to Run

1️⃣ Clone the repository

```bash
git clone https://github.com/Methu07/revplay-console-music-app.git
```

2️⃣ Import into Eclipse

Open Eclipse

Go to File → Import → Existing Projects into Workspace

Select the cloned project folder

3️⃣ Setup MySQL Database

Create the required database and tables

Update database credentials in DBConnection.java

4️⃣ Run the Application

Run RevPlayApp.java as a Java Application

---

## 🧠 My Contributions

- Designed and normalized the ER diagram and relational database schema

- Implemented DAO and Service layers using JDBC

- Built secure authentication and role-based access control

- Developed playlist management, favorites system, and listening history tracking

- Followed clean coding practices and maintained readable, well-structured code to support future enhancements and scalability

- Implemented robust validations and exception handling

- Ensured adherence to OOP principles and MVC best practices
