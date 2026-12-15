# JEE Focus Widget

A native Android home-screen widget with a dark, futuristic study-focus style.

## Features
- Live 24-hour IST clock (updates on the clock itself)
- Countdown to 21 January 2027
- Daily rotating motivational quote
- Tap the study-goal line to cycle Physics, Chemistry, and Mathematics
- Resizable medium-sized widget

## Build
Open this repository's root folder in Android Studio with JDK 17 and Android SDK 35, then build the app debug variant. The GitHub Actions workflow also builds and uploads a debug APK automatically on pushes to main.

The target date is currently defined in app/src/main/java/com/example/jeefocuswidget/JeeWidgetProvider.kt.
