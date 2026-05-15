# Namma Railu Buddy 🚆
### Smart Railway Companion Application for Railway & Metro Passengers

---

# 📌 Project Overview

**Namma Railu Buddy** is a smart Android-based railway assistance application designed to improve the travel experience of railway and metro passengers. The application provides timely train information, smart notifications, destination alerts, coach visualization, and platform assistance through an interactive and modern mobile interface.

The main goal of the application is to reduce passenger confusion during railway journeys and provide intelligent travel assistance using real-time-like notification systems and background services.

The application was developed using:

- Kotlin
- Jetpack Compose
- Firebase Firestore
- WorkManager
- AlarmManager
- Broadcast Receivers

---

# 🎯 Problem Statement

Passengers frequently face several challenges during railway and metro travel, including:

- Confusion regarding correct platform information
- Missing train arrival announcements
- Difficulty identifying coach positions
- Missing destination stations during crowded travel
- Lack of a centralized railway assistance application

Most existing systems depend heavily on station announcements and display boards, which may not always be convenient or accessible for every passenger.

To address these challenges, **Namma Railu Buddy** was developed as a smart railway companion application.

---

# 💡 Proposed Solution

The application provides passengers with:

- ✅ Platform confirmation system
- ✅ Smart train arrival notifications
- ✅ Destination proximity alerts
- ✅ Coach layout visualization
- ✅ Multiple train timing support
- ✅ Modern responsive UI/UX

The application works as a personalized railway travel assistant throughout the passenger journey.

---

# ✨ Major Features

---

## 🚉 1. Platform Confirmation System

Users can confirm the platform from which they are travelling.

### Functionality

- Stores platform confirmations in Firebase Firestore
- Displays total confirmation count
- Allows only one active station confirmation at a time
- Provides confirmation cancellation option

### Benefits

- Prevents duplicate notifications
- Helps users manage active journeys effectively

---

## 🔔 2. Smart Train Arrival Notifications

The application automatically sends train arrival notifications to users.

### Features

- Notifications work even when the app is closed
- Alerts are triggered:
  - 10 minutes before arrival
  - Immediately if the train arrives within 10 minutes
- Duplicate notifications are prevented
- Supports multiple train timings per day

### Technologies Used

- AlarmManager
- PendingIntent
- BroadcastReceiver
- Notification Channels

### Example

If a train arrives at **6:00 PM** and the user confirms the platform at **5:55 PM**, the user still receives an immediate notification.

---

## 📍 3. Destination Alert System

This feature helps passengers avoid missing their destination station.

### Working

- Tracks the user’s live location
- Calculates distance between the user and destination station
- Sends an alert when the user is within **5 km** of the destination

### Technologies Used

- Fused Location Provider
- WorkManager
- Background Workers

### Benefits

- Useful for long-distance journeys
- Helps passengers travelling at night or in crowded trains

---

## 🚆 4. Coach Layout Visualization

The application visually displays train coach arrangements.

### Features

- Engine section visualization
- Color-coded coach representation
- Interactive coach layout design

### Supported Coach Types

- Sleeper Coach
- AC Coaches
- Chair Car
- General Compartments
- First AC

### Benefits

- Helps passengers identify coach positions quickly
- Improves boarding convenience

---

## 🕒 5. Multiple Arrival & Departure Timing Support

A train can contain multiple arrival and departure timings during the day.

### Firebase Structure

```json
arrivalTimes: [
  "06:00 PM",
  "09:30 PM"
]

departureTimes: [
  "06:10 PM",
  "09:40 PM"
]
