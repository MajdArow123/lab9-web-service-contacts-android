# COMP3074 Lab: Consuming an External Web Service with Jetpack Compose

## About the App

A simple Contact List app built with Kotlin and Jetpack Compose. It loads users from the
[JSONPlaceholder](https://jsonplaceholder.typicode.com/) REST service using Retrofit and Gson.

- **Contacts screen**: lists every contact by name (with a ☘ before each name) and email.
  Shows a loading spinner while data loads, and an error message with a Retry button if the request fails.
- **Contact Details screen**: shows the full user record: ID, username, email, phone, website,
  address (street, suite, city, zip code, latitude, longitude) and company (name, catch phrase, business).
  Tapping the phone number opens the Android dialer with the number filled in.

## Endpoints Used

Base URL: `https://jsonplaceholder.typicode.com/`

| Method | Endpoint      | Purpose                     |
|--------|---------------|-----------------------------|
| GET    | `/users`      | Load the list of contacts   |
| GET    | `/users/{id}` | Load a single contact by ID |

## Project Structure

```
com.example.cagbclabex9
├── MainActivity.kt              // Sets the theme and shows ContactApp
├── ContactApp.kt                // Navigation (contacts -> details/{userId})
├── model/
│   └── User.kt                  // User, Address, Geo, Company data classes
├── network/
│   ├── JsonPlaceholderApi.kt    // Retrofit API interface
│   └── RetrofitInstance.kt      // Retrofit setup with Gson converter
└── ui/
    ├── ContactListScreen.kt     // Contact list with loading/error/success states
    └── ContactDetailsScreen.kt  // Contact details and dialer intent
```

## Libraries

- Jetpack Compose (Material 3)
- Navigation Compose
- Retrofit + Gson converter

## How to Run

1. Open the project in Android Studio.
2. Let Gradle sync finish.
3. Start an emulator (or connect a device) with internet access.
4. Click **Run** or use `./gradlew installDebug`.

The app requires the `INTERNET` permission, which is declared in `AndroidManifest.xml`.
