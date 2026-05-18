# Namma Haadi – Community Shortcut Guide

## Overview

Namma Haadi is an Android-based community navigation application designed to help users discover and share local shortcut routes, rural pathways, village roads, and community-accessible travel paths that are often missing from traditional navigation systems.

The application focuses on improving local accessibility by enabling users to:

* Discover nearby community paths
* Share newly identified shortcuts
* Navigate through rural and less-mapped areas
* Report path conditions and accessibility status
* Contribute to a community-driven navigation ecosystem

This project was developed using Android Studio with Firebase integration and Google Maps services.

---

# Problem Statement

Most modern navigation systems primarily focus on highways and major roads, often ignoring local community paths, walkable shortcuts, village roads, and alternative rural routes that residents commonly use.

As a result:

* Daily commuters lose time using longer routes
* Rural and semi-urban users face accessibility challenges
* Delivery agents and emergency responders may miss faster paths
* Community knowledge remains undocumented

Namma Haadi solves this problem by creating a collaborative platform where users can contribute and access verified shortcut routes and local navigation information.

---

# Objectives

* Build a community-driven navigation platform
* Improve accessibility in rural and semi-urban areas
* Allow users to contribute local path information
* Provide real-time route and status updates
* Support role-based user interaction
* Integrate Google Maps for path visualization and navigation

---

# Features

## User Authentication

* User Registration
* User Login
* OTP Login Support
* Firebase Authentication Integration

## Community Navigation

* View community routes on map
* Explore shortcut paths
* Draw and submit new paths
* Access rural path navigation

## Path Management

* Add new shortcut routes
* View detailed path information
* Update path status
* Report blocked or damaged paths

## User Contributions

* Contribution dashboard
* Community mapping participation
* Leaderboard system for contributors

## Alerts & Notifications

* Route alerts
* Status notifications
* Community updates

## Dashboard

* Personalized dashboard
* Navigation access
* Contribution overview

---

# Technologies Used

## Frontend

* Android Studio
* Kotlin
* XML Layouts
* View Binding

## Backend & Cloud

* Firebase Authentication
* Firebase Realtime Database
* Firebase Analytics

## APIs & Services

* Google Maps SDK
* Google Play Services Location API

## Architecture

* MVVM-inspired Android structure
* Activity-based navigation

---

# Project Structure

```plaintext
NammaHaadi/
│
├── app/
│   ├── src/main/java/com/bhoomi/nammahaadi/
│   │   ├── LoginActivity.kt
│   │   ├── RegisterActivity.kt
│   │   ├── DashboardActivity.kt
│   │   ├── DrawPathActivity.kt
│   │   ├── PathDetailsActivity.kt
│   │   ├── UpdateStatusActivity.kt
│   │   ├── LeaderboardActivity.kt
│   │   ├── FirebaseHelper.kt
│   │   └── Models.kt
│   │
│   ├── res/
│   └── AndroidManifest.xml
│
├── gradle/
├── build.gradle.kts
└── README.md
```

---

# Major Modules

## Authentication Module

Handles user registration, login, and OTP verification using Firebase Authentication.

## Navigation Module

Displays routes using Google Maps and helps users explore local shortcuts.

## Community Contribution Module

Allows users to add and share community paths.

## Status Update Module

Enables users to report path conditions and accessibility updates.

## Leaderboard Module

Tracks user contributions and promotes active participation.

---

# Screens Included

* Splash Screen
* Login Screen
* OTP Login Screen
* Dashboard
* Role Selection
* Community Mapper Dashboard
* Rural Path Navigation
* Draw Path Screen
* Path Status Reporting
* Path Details Overview
* User Contribution Screen
* Leaderboard Screen

---

# Software Requirements

* Android Studio Hedgehog or later
* JDK 11+
* Gradle 8+
* Android SDK 35
* Firebase Project Configuration
* Google Maps API Key

---

# Hardware Requirements

* Minimum 4 GB RAM
* Android Device or Emulator
* Internet Connection

---

# Installation Steps

## Step 1: Clone the Repository

```bash
git clone https://github.com/your-username/NammaHaadi.git
```

## Step 2: Open in Android Studio

* Open Android Studio
* Select "Open Existing Project"
* Choose the NammaHaadi folder

## Step 3: Configure Firebase

* Create a Firebase project
* Enable Authentication and Realtime Database
* Download `google-services.json`
* Place it inside:

```plaintext
app/google-services.json
```

## Step 4: Add Google Maps API Key

Add your API key inside `AndroidManifest.xml`:

```xml
<meta-data
    android:name="com.google.android.geo.API_KEY"
    android:value="YOUR_API_KEY" />
```

## Step 5: Sync Gradle

Click:

```plaintext
Sync Project with Gradle Files
```

## Step 6: Run the Application

Connect an emulator or Android device and run the app.

---

# Firebase Services Used

* Firebase Authentication
* Firebase Realtime Database
* Firebase Analytics

---

# Future Enhancements

* AI-based shortcut recommendations
* Offline map support
* Voice navigation assistance
* Community verification system
* Real-time traffic updates
* Emergency route assistance
* Multi-language support
* AI-powered path safety analysis

---

# Advantages

* Community-driven navigation
* Supports rural accessibility
* Reduces travel time
* Encourages local participation
* Improves route discovery
* Lightweight and user-friendly

---

# Limitations

* Requires internet connection
* Depends on community contributions
* Limited offline functionality
* Route accuracy depends on user updates

---

# Testing

The application was tested for:

* User Authentication
* Route Navigation
* Firebase Connectivity
* Path Submission
* Status Reporting
* UI Responsiveness
* Google Maps Integration

---

# Learning Outcomes

Through this project, the following skills were developed:

* Android App Development
* Firebase Integration
* Google Maps API Integration
* Kotlin Programming
* Real-Time Database Management
* Mobile UI/UX Design
* Community-Based System Design

---

# Conclusion

Namma Haadi provides a practical and community-oriented navigation solution that helps users discover and share local shortcut routes often ignored by traditional navigation systems. The application demonstrates how community participation, Google Maps integration, and Firebase cloud services can work together to improve accessibility and navigation efficiency.

This project also highlights the importance of collaborative mapping and intelligent route-sharing systems for future smart mobility solutions.

---
