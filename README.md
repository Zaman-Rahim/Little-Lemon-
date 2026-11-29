# Little Lemon — Android Developer Capstone Project

This repository contains the **Little Lemon** Android application built with **Kotlin** and **Jetpack Compose**, along with the Home screen wireframe (`wireframe.jpg`).

## Features Implemented (Grading Criteria)
- **Wireframe**: `wireframe.jpg` included in the root of the repository.
- **Onboarding Screen**: Shown on first launch; collects First Name, Last Name, and Email, validates input, and persists user details in `SharedPreferences`.
- **Home Screen**:
  - **Navigation Bar**: Little Lemon branding and clickable Profile icon.
  - **Hero Section**: Restaurant title, Chicago subtitle, description, hero image, and a live search bar (`Enter search phrase`).
  - **Menu Breakdown & Food Menu List**: Category filter pills (`Starters`, `Mains`, `Desserts`, `Drinks`) and a vertically scrollable list of dishes with title, description, price, and image.
- **Profile Screen**: Displays persisted user details and a **Log out** button that clears `SharedPreferences` and returns to Onboarding.
- **Stack Navigation**: Uses Jetpack Compose `NavHost` / `NavController` supporting standard Android back-button navigation.

## How to Submit to Coursera
1. Initialize a Git repository and push this folder to GitHub:
   ```bash
   git init
   git add .
   git commit -m "Add Little Lemon Android capstone project and wireframe"
   git branch -M main
   git remote add origin <YOUR_GITHUB_REPO_URL>
   git push -u origin main
   ```
2. On Coursera, open **My submission**, enter a Project Title (e.g. `Android developer capstone project`), and paste your GitHub repository URL.
