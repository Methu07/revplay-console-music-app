# RevPlay – Console Music Streaming App 🎵

RevPlay is a Java-based console music streaming application that allows users to explore a library of songs, artists, albums, playlists, and podcasts. Users can register, search content, manage playlists, mark favorites, and simulate music playback. Artists can create profiles, upload songs, and manage albums.

The application is built using a clean MVC architecture and JDBC for database interaction, making it modular and scalable for future enhancements such as web or mobile applications.

---

## 🚀 Features

### 👤 User (Listener)
- Register and login  
- Search songs, artists, albums, playlists, and podcasts  
- Browse by genre, artist, and album  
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
- View, update, and delete uploaded songs and albums  
- View play count and engagement statistics  
- See which users added their songs to favorites  

### 🔐 Common
- Change password  
- Forgot password recovery using security questions  

---

## 🧱 Tech Stack

- **Language:** Java  
- **Architecture:** MVC (Model–View–Controller)  
- **Database:** MySQL  
- **Connectivity:** JDBC  
- **Tools:** Eclipse, Git, GitHub  

---

## 🗂️ Project Structure

src/com/revplay
├── main → Application entry point
├── controller → Handles user interactions
├── service → Business logic
├── dao → Database access layer
├── model → Entity classes
└── util → DB connection & utilities

 ▶️ How to Run

1. Clone the repository:
   ```bash
   git clone https://github.com/Methu07/revplay-console-music-app.git
Import the project into Eclipse

Setup MySQL database and update credentials in DBConnection.java

Run RevPlayApp.java

🧠 What I Worked On
Designed ER diagram and database schema

Implemented DAO and Service layers using JDBC

Built authentication flow for users and artists

Implemented playlist management, favorites, and listening history

Followed clean coding practices and modular design

Handled validations and error scenarios

