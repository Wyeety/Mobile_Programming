# Lifecycle

## Overview
This Android app demonstrates **two-way messaging between two activities** using the package `com.example.lifecycle`.

- **MainActivity** (First Activity) sends a message to **SecondActivity**.
- **SecondActivity** (Second Activity) receives the message, allows the user to type a reply, and sends it back to **MainActivity**.

Both activities have their UI elements **centered vertically and horizontally**.

---

## Project Folder Structure
Lifecycle/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/lifecycle/
│   │   │   │   ├── MainActivity.java       # First activity
│   │   │   │   └── SecondActivity.java     # Second activity
│   │   │   ├── res/
│   │   │   │   ├── layout/
│   │   │   │   │   ├── activity_main.xml   # Layout for MainActivity
│   │   │   │   │   └── activity_second.xml # Layout for SecondActivity
│   │   │   │   └── values/
│   │   │   │       └── strings.xml        # App strings
│   │   │   └── AndroidManifest.xml        # Manifest file declaring activities
├── build.gradle                             # Project Gradle build file
└── README.md                                # Project README


## How the App Works

### **MainActivity**
1. User types a message in the EditText.
2. User clicks the "Send Message" button.
3. The message is sent to `SecondActivity` via **Intent**.
4. `MainActivity` waits for a reply from `SecondActivity`.

### **SecondActivity**
1. Receives the message sent from `MainActivity` and displays it in a TextView.
2. User types a reply in the EditText.
3. Clicking the "Send Reply" button sends the reply back to `MainActivity` using **setResult()**.
4. `SecondActivity` closes after sending the reply.

### **Returning the Reply**
- `MainActivity` receives the reply in `onActivityResult()` and updates a TextView to display it.




