# SIT305 - Task 2.1P: Travel Companion App

**Author:** Aarnav Anoop  
**Unit:** SIT305 - Mobile Application Development  

## Project Overview
The Travel Companion App is an Android application designed to help international travellers quickly convert essential values while on the go.

## Features
This application supports three main categories of conversions, utilizing fixed rates and standard mathematical formulas as required by the task specifications.

**1.Currency Conversions (Fixed 2026 Rates)**
* USD to AUD (1.55) 
* USD to EUR (0.92)
* USD to JPY (148.50)
* USD to GBP (0.78)

**2.Fuel Efficiency & Distance** 
* Miles per Gallon (mpg) to Kilometers per Liter (km/L) 
* Gallons (US) to Liters
* Nautical Miles to Kilometers

**3.Temperature (Climate Check)** 
* Celsius to Fahrenheit
* Fahrenheit to Celsius
* Celsius to Kelvin

## UI Design
The user interface is designed to be straightforward and intuitive, containing:
* **Spinners:** Two dropdown menus to select the source and destination units.
* **Input Field:** A decimal number input field for the value to be converted.
* **Conversion Button:** Triggers the calculation logic.
* **Result Display:** A clear text view showing the final converted value.

## Technologies Used
* **Language:** Java
* **UI Layout:** XML (`LinearLayout`)
* **IDE:** Android Studio
* **Minimum SDK:** API 24 (Nougat; Android 7.0)

## How to Run the App
1. Clone this repository to your local machine.
2. Open the project folder (`SIT305-Task2.1P`) in Android Studio.
3. Allow Gradle to sync and build the project.
4. Launch an Android Emulator (API 24 or higher recommended).
5. Click the green "Run" (Play) button in the top toolbar.
6. Select your units, enter a value, and press "CONVERT" to see the result.