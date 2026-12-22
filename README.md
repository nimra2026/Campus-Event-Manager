# Campus Event Manager

## Project Overview
Campus Event Manager is an Android application developed using Java and Android Studio. The application is designed to help manage campus events through separate interfaces for administrators and students.

## Features

- User Login and Signup
- Admin Dashboard
- Student Dashboard
- Add and Manage Events
- User Role-Based Access
- Simple and User-Friendly Interface

## Technologies Used

- **Programming Language:** Java
- **Development Environment:** Android Studio
- **UI Design:** XML
- **Build System:** Gradle
- **Platform:** Android

## Application Modules

### 1. Login Module
Allows users to access the application through the login screen.

### 2. Signup Module
Provides a registration interface for new users.

### 3. Admin Dashboard
Provides the administrator interface for managing campus events.

### 4. Student Dashboard
Provides students with access to the student section of the application.

### 5. Add Event Module
Provides an interface for entering event information, including event title, description, venue, date, time, and capacity.

## Project Structure

```text
CampusEventManager/
│
├── app/
│   └── src/
│       └── main/
│           ├── java/
│           │   └── com/example/campuseventmanager/
│           │       ├── MainActivity.java
│           │       ├── LoginActivity.java
│           │       ├── SignupActivity.java
│           │       ├── AdminDashboardActivity.java
│           │       ├── StudentDashboardActivity.java
│           │       └── AddEventActivity.java
│           │
│           ├── res/
│           │   └── layout/
│           └── AndroidManifest.xml
│
├── gradle/
├── build.gradle.kts
└── settings.gradle.kts
```

## Installation and Setup

1. Clone this repository.
2. Open Android Studio.
3. Select Open Project.
4. Choose the CampusEventManager folder.
5. Allow Gradle to sync.
6. Run the application on an Android emulator or compatible device.

## Project Purpose

The main purpose of this project is to provide a simple digital platform for organizing and managing campus events and supporting interaction between administrators and students.

## Author

**BS Computer Science Student**

## License

This project is developed for academic and educational purposes.
