# 🌤️ Weather Information App

## Overview

The **Weather Information App** is a JavaFX desktop application that provides real-time weather information and a 5-day weather forecast for cities around the world. The application retrieves live weather data from the OpenWeatherMap API and presents it through an intuitive, modern graphical user interface with dynamic backgrounds, weather icons, search history, and temperature unit conversion.

This project demonstrates object-oriented programming principles, JavaFX GUI development, REST API integration, JSON parsing, file handling, and modular software design.

---

## Features

* Search weather by city name
* Display current weather information
* 5-day weather forecast
* Dynamic backgrounds based on time of day
* Weather icons representing current conditions
* Celsius and Fahrenheit temperature conversion
* Search history tracking
* User-friendly JavaFX graphical interface
* Real-time weather data using OpenWeatherMap API
* Error handling for invalid city names and connection issues

---

## Technologies Used

* Java 17
* JavaFX
* Eclipse IDE
* Gson Library
* OpenWeatherMap API
* HTTP Client (Java HttpClient)
* Object-Oriented Programming (OOP)

---

## Project Structure

```
WeatherInformationApp
│
├── src
│   ├── application
│   │     └── WeatherApp.java
│   │
│   ├── controller
│   │     └── WeatherController.java
│   │
│   ├── model
│   │     ├── WeatherData.java
│   │     └── ForecastData.java
│   │
│   ├── service
│   │     ├── WeatherService.java
│   │     └── ForecastService.java
│   │
│   ├── util
│   │     ├── BackgroundManager.java
│   │     ├── HistoryManager.java
│   │     ├── UnitConverter.java
│   │     └── WeatherIconManager.java
│   │
│   └── view
│         └── WeatherGUI.java
│
├── resources
│   └── backgrounds
│         ├── morning.jpg
│         ├── afternoon.jpg
│         ├── evening.jpg
│         └── night.jpg
│
│
└── README.md
```

---

## Requirements

Before running the application, ensure the following software is installed:

* Java Development Kit (JDK) 17 or later
* JavaFX SDK
* Eclipse IDE (or another Java IDE)
* Internet connection

---

## Required Libraries

This project uses the following external library:

* Gson

Add the Gson JAR to your project's Build Path if it is not already included.

---

## OpenWeatherMap API Setup

1. Create a free account at OpenWeatherMap.
2. Generate an API key.
3. Open the `WeatherService.java` file.
4. Replace the placeholder API key with your own:

```java
private static final String API_KEY = "YOUR_API_KEY";
```

If the project also uses a forecast service, update the API key there as well.

---

## How to Run the Application in Eclipse

1. Open Eclipse.
2. Select **File → Open Projects from File System** (or import the existing project).
3. Import the WeatherInformationApp project.
4. Add the JavaFX SDK to the project's Build Path if required.
5. Add the VM arguments for JavaFX:

```
--module-path "PATH_TO_JAVAFX_LIB" --add-modules javafx.controls,javafx.graphics
```

Replace `PATH_TO_JAVAFX_LIB` with the location of your JavaFX SDK.

6. Ensure the Gson library is included.
7. Run `WeatherApp.java`.

---

## How to Use

1. Launch the application.
2. Enter the name of a city.
3. Click the **Search** button.
4. View:

* Current temperature
* Weather condition
* Humidity
* Wind speed
* Pressure
* Visibility
* Five-day forecast

5. Switch between Celsius and Fahrenheit when needed.
6. View previously searched cities in the search history.

