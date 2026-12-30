# ProductsList - Android Application

## Project Overview
ProductsList is an Android application developed using Java. The application allows users to manage a list of products through a simple and user-friendly interface.

Users can add new products, view product details, edit existing products, delete products, and share product information.

## Features
- Display products using RecyclerView.
- Switch between List View and Grid View.
- Add new products.
- View detailed product information.
- Edit existing products.
- Delete products.
- Share product details using Android Share.
- Store product data locally using Room Database.
- Save the selected layout preference using SharedPreferences.
- Display product images.

## Technologies Used
- Java
- Android Studio
- XML
- RecyclerView
- Room Database
- ViewModel
- LiveData
- Repository Pattern
- SharedPreferences
- Explicit and Implicit Intents
- Material Design Components

## Project Architecture

The application follows a layered architecture:

1. **Entity:** Defines the Product data model.
2. **DAO:** Contains database operations such as Insert, Update, Delete, and Retrieve.
3. **Database:** Manages the Room database.
4. **Repository:** Handles data operations.
5. **ViewModel:** Connects the repository with the user interface.
6. **Activities:** Manage the application screens and user interactions.
7. **Adapter:** Displays products inside RecyclerView.

## Screenshots
The application includes:
- Main Products Screen
- Add/Edit Product Screen
- Product Details Screen
- List View and Grid View

## Installation and Setup
1. Clone or download this repository.
2. Open the project using Android Studio.
3. Allow Gradle to sync.
4. Run the application on an Android emulator or physical device.

## Developer
Developed as a final project for the Mobile Application Programming course.

**Project Name:** ProductsList  
**Platform:** Android  
**Programming Language:** Java
