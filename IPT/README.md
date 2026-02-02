## MVVM List Demo (Android)

This is a simple Android app built with **MVVM** and **RecyclerView** that shows a mixed list of **users** and **products** with a custom, card‑based design.

### Structure
- **`app/`**: Android application module  
  - `ui/` – `MainActivity`, `MainViewModel`, `MixedListAdapter`  
  - `data/` – `FakeRepository` providing sample users/products  
  - `model/` – `User`, `Product` data classes  

The list is driven by `MainViewModel`, which exposes LiveData of a combined list of users/products and supports filtering via three chips: **All**, **Users**, **Products**.

### Open and run in Android Studio
1. Open **Android Studio**.
2. Click **“Open”** and select this folder: `IPT` (the root that contains `settings.gradle`).
3. Let Gradle sync finish.
4. Select the **app** run configuration.
5. Choose an emulator or connected Android device (API 24+).
6. Press **Run** ▶.


