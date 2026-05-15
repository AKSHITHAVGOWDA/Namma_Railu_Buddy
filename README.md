# Namma Railu Buddy 🚆

### Smart Railway Companion Application for Railway & Metro Passengers

---

# 📌 Project Overview

**Namma Railu Buddy** is a smart Android-based railway assistance application designed to improve the travel experience of railway and metro passengers. The application provides timely train information, smart notifications, destination alerts, coach visualization, and platform assistance through an interactive and modern mobile interface.

The main goal of the application is to reduce passenger confusion during railway journeys and provide intelligent travel assistance using real-time-like notification systems and background services.

The application was developed using:

* Kotlin
* Jetpack Compose
* Firebase Firestore
* WorkManager
* AlarmManager
* Broadcast Receivers

---

# 🎯 Problem Statement

Passengers frequently face several challenges during railway and metro travel, including:

* Confusion regarding correct platform information
* Missing train arrival announcements
* Difficulty identifying coach positions
* Missing destination stations during crowded travel
* Lack of a centralized railway assistance application

Most existing systems depend heavily on station announcements and display boards, which may not always be convenient or accessible for every passenger.

To address these challenges, **Namma Railu Buddy** was developed as a smart railway companion application.

---

# 💡 Proposed Solution

The application provides passengers with:

* ✅ Platform confirmation system
* ✅ Smart train arrival notifications
* ✅ Destination proximity alerts
* ✅ Coach layout visualization
* ✅ Multiple train timing support
* ✅ Modern responsive UI/UX

The application works as a personalized railway travel assistant throughout the passenger journey.

---

# ✨ Major Features

## 🚉 1. Platform Confirmation System

### Functionality

* Stores platform confirmations in Firebase Firestore
* Displays total confirmation count
* Allows only one active station confirmation at a time
* Provides confirmation cancellation option

### Benefits

* Prevents duplicate notifications
* Helps users manage active journeys effectively

---

## 🔔 2. Smart Train Arrival Notifications

### Features

* Notifications work even when the app is closed
* Alerts are triggered:

  * 10 minutes before arrival
  * Immediately if the train arrives within 10 minutes
* Duplicate notifications are prevented
* Supports multiple train timings per day

### Technologies Used

* AlarmManager
* PendingIntent
* BroadcastReceiver
* Notification Channels

---

## 📍 3. Destination Alert System

### Working

* Tracks the user’s live location
* Calculates distance between the user and destination station
* Sends an alert when the user is within **5 km** of the destination

### Technologies Used

* Fused Location Provider
* WorkManager
* Background Workers

---

## 🚆 4. Coach Layout Visualization

### Features

* Engine section visualization
* Color-coded coach representation
* Interactive coach layout design

### Supported Coach Types

* Sleeper Coach
* AC Coaches
* Chair Car
* General Compartments
* First AC

---

## 🕒 5. Multiple Arrival & Departure Timing Support

```json
arrivalTimes: [
  "06:00 PM",
  "09:30 PM"
]

departureTimes: [
  "06:10 PM",
  "09:40 PM"
]
```

### Advantages

* Supports repeated train schedules
* Provides better timetable flexibility

---

## 🎨 6. Modern User Interface

### UI Features

* Gradient backgrounds
* Material 3 components
* Interactive cards
* Responsive layouts
* High-contrast design
* Smooth user experience

---

# 🛠️ Technologies Used

| Technology              | Purpose                         |
| ----------------------- | ------------------------------- |
| Kotlin                  | Android Development             |
| Jetpack Compose         | Modern UI Design                |
| Firebase Firestore      | Cloud Database                  |
| Firebase Authentication | User Authentication             |
| AlarmManager            | Train Notification Scheduling   |
| BroadcastReceiver       | Background Notifications        |
| WorkManager             | Background Destination Tracking |
| Fused Location Provider | Live Location Services          |
| Material 3              | UI Components                   |
| Android Studio          | Development Environment         |

---

# 📂 Firebase Database Structure

```text
cities
 └── cityName
      └── stations
           └── stationId
                └── platforms
                     └── platformId
                          ├── confirmationCount
                          └── trains
                               └── trainId
                                    ├── trainName
                                    ├── trainNumber
                                    ├── arrivalTimes[]
                                    ├── departureTimes[]
                                    └── coachLayout[]
```

---

# 📁 Project Structure

```text
Namma_Railu_Buddy
│
├── app
│   ├── src
│   │   ├── main
│   │   │   ├── java
│   │   │   │   └── com.example.nammarailubuddy
│   │   │   │       ├── data
│   │   │   │       ├── navigation
│   │   │   │       ├── ui
│   │   │   │       └── utils
│   │   │   ├── res
│   │   │   └── AndroidManifest.xml
│   ├── build.gradle.kts
│   └── google-services.json
│
├── gradle
│   └── wrapper
│
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── gradlew
├── gradlew.bat
└── README.md
```

---

# 📌 Folder Description

| Folder       | Purpose                                                     |
| ------------ | ----------------------------------------------------------- |
| `data`       | Firebase handling, workers, and notification scheduling     |
| `navigation` | App navigation routes                                       |
| `ui`         | All UI screens developed using Jetpack Compose              |
| `utils`      | Notification helper classes and background receivers        |
| `res`        | App resources such as icons, themes, strings, and drawables |
| `theme`      | App color schemes and typography                            |
| `platform`   | Platform confirmation and train details screens             |
| `alert`      | Destination and notification alert screens                  |
| `profile`    | User profile and settings screens                           |

---

# 🧩 Architecture Pattern

The project follows a modular Android architecture using:

* Jetpack Compose UI
* Firebase Cloud Backend
* WorkManager Background Tasks
* AlarmManager Notification Scheduling
* Broadcast Receivers for Background Alerts

---

# 📱 Application Modules

## 🏠 Home Module

* Dashboard navigation
* Access to all features

## 🚉 Station Module

* Station and platform selection

## 🚆 Train Details Module

* Train timings
* Coach layout display

## 🔔 Notification Module

* Background train alerts
* Notification scheduling

## 📍 Destination Alert Module

* Live distance tracking
* Destination notifications

## 👤 Profile Module

* User information
* About Us section
* Logout functionality

---

# 🔐 Authentication System

Firebase Authentication is used for secure user login and registration.

### Features

* Email-based authentication
* User session management
* Secure login handling

---

# ⚙️ System Architecture

```text
User
   ↓
Jetpack Compose UI
   ↓
Firebase Firestore Database
   ↓
Notification & Background Services
   ↓
Train Alerts / Destination Alerts
```

---

# 📈 Project Outcomes

### Achievements

* Improved passenger convenience
* Smart notification system
* Real-time-like travel assistance
* Enhanced coach management visualization
* Improved user experience

### Skills Gained

* Android App Development
* Firebase Integration
* Background Services
* UI/UX Design
* Notification Systems
* Location-Based Services

---

# 🚀 Future Enhancements

* Real-time railway API integration
* AI-based crowd prediction
* Live train delay tracking
* GPS-based automatic platform detection
* Voice assistant support
* Seat occupancy prediction
* Smart route recommendations

---

# 👩‍💻 Developed By

## Akshitha V

Computer Science Engineering Student

### Interests

* Android Development
* Full Stack Development
* Machine Learning
* UI/UX Design
* Intelligent Transportation Systems

---

# 🚀 LinkedIn Project Description

🚆 Proud to present **Namma Railu Buddy** — a smart railway companion Android application developed using Kotlin, Jetpack Compose, Firebase, WorkManager, and modern Android architecture.

### ✨ Key Features

* ✅ Platform confirmation system
* ✅ Smart train arrival notifications
* ✅ Destination proximity alerts
* ✅ Coach layout visualization
* ✅ Multiple train timing support
* ✅ Modern responsive UI/UX

### 📱 Technologies Used

Kotlin • Jetpack Compose • Firebase Firestore • WorkManager • AlarmManager • Broadcast Receivers • Material 3

### 📚 Skills & Experience Gained

* Android App Development
* Firebase Integration
* Background Services
* Notification Systems
* Location Tracking
* UI/UX Design

This project strengthened my understanding of building scalable and user-friendly Android applications focused on intelligent transportation assistance.

#AndroidDevelopment #Kotlin #JetpackCompose #Firebase #MobileAppDevelopment #AndroidStudio #UIUX #RailwayTech #StudentProject
