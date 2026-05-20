# Intent Recovery System

AI-assisted Android productivity system that detects distractions, tracks user intent, and helps users recover their original task using smart contextual recovery popups.

---

# Problem Statement

Users often lose focus after opening distracting apps like Instagram, YouTube, Chrome, or WhatsApp.  
After short distractions, they frequently forget their original productive task.

There is currently no intelligent system that helps users recover their previous intent automatically.

Intent Recovery System solves this problem.

---

# Features

## Current Features
- Detect distracting apps
- Accessibility Service monitoring
- Smart popup recovery system
- Continue Anyway option
- Go Back to Previous Task
- Productive app tracking
- Session memory system
- Focus interruption detection

---

# Future Features

- AI-based intent detection
- Chrome content analysis
- Study mode
- Productivity analytics dashboard
- ML-based distraction prediction
- Adaptive popup timing
- Voice assistant integration
- Cloud sync
- Cross-device focus tracking

---

# Tech Stack

- Java
- Android Studio
- Accessibility Service
- SharedPreferences
- Android Overlay System
- Firebase (planned)
- TensorFlow Lite (planned)

---

# How It Works

1. User starts a productive task
2. System tracks current productive app
3. User opens distracting app
4. Accessibility Service detects distraction
5. Popup asks:
   - Go Back
   - Continue Anyway
6. User can instantly recover previous intent

---

# Architecture

```text
MainActivity
    ↓
Accessibility Service
    ↓
App Detection Engine
    ↓
Intent Recovery Logic
    ↓
Popup System
    ↓
User Decision
```

---

# Project Structure

```text
intent-recovery-system/
│
├── app/
│   ├── accessibility/
│   ├── popup/
│   ├── ai/
│   ├── database/
│   ├── ui/
│   └── utils/
│
├── docs/
├── assets/
├── research/
└── README.md
```

---

# Screenshots

Coming Soon...

---

# Installation

## Clone Repository

```bash
git clone https://github.com/YashviG99/intent-recovery-system.git
```

---

## Open Project

Open project in Android Studio.

---

## Run App

Connect Android device and run application.

---

# Permissions Required

- Accessibility Service
- Usage Access
- Overlay Permission
- Notification Permission

---

# Use Cases

- Students
- Developers
- Remote workers
- Productivity enthusiasts
- ADHD support assistance
- Digital wellbeing improvement

---

# Challenges

- Detecting real distraction vs productive usage
- Chrome content understanding
- Android background restrictions
- Accessibility limitations
- Popup timing optimization

---

# Future Research Areas

- Behavioral AI
- Context understanding
- Attention prediction
- Intent classification
- Human focus modeling

---

# Resume Description

Developed an Android-based intelligent productivity assistant that detects distractions using Accessibility Services and helps users recover their original intent through contextual recovery prompts and behavior analysis.

---

# Repository Topics

```text
android
java
productivity
focus
accessibility-service
intent-recovery
ai
machine-learning
attention-management
smart-popup
```

---

# Contributors

## Yashvi Gheewala
Developer & Project Creator

---

# License

MIT License

---

# Status

Currently under active development.
