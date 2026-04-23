# Electronics Shopping Application Kotlin

A complete Kotlin Android electronics shopping app using MVVM, Jetpack Compose, Firebase Auth, Firebase Firestore, StateFlow, and Hilt.

## Open in Android Studio

1. Open Android Studio.
2. Choose **Open** and select this folder: `C:\Users\amrit\OneDrive\Documents\Electronics Shopping Application Kotlin`
3. Let Gradle sync finish.
4. Replace `app/google-services.json` with the real file from your Firebase project before production use.
5. Run the `app` configuration on an emulator or Android device.

## Firebase Setup Steps

1. Go to the Firebase Console and create a project.
2. Add an Android app with package name `com.example.electronicsshop`.
3. Download `google-services.json` and place it in `app/google-services.json`.
4. Enable Authentication > Email/Password.
5. Enable Firestore Database.
6. Create `products` and `orders` collections, or login and use Profile > Admin > Seed sample data.

## Firestore Product Schema

```json
{
  "id": "phone_pixel_9",
  "name": "Pixel 9 Pro",
  "category": "Phones",
  "description": "Flagship Android phone with a bright OLED display and powerful AI camera tools.",
  "imageUrl": "https://images.unsplash.com/photo-1598327105666-5b89351aff97?w=900",
  "price": 999.0,
  "stock": 20
}
```

## Included Features

- Email/password sign up, login, logout, and validation
- Home product list with images, price, search, and category filters
- Product details with add to cart
- Cart add/remove/update quantity with total
- Checkout order confirmation stored in Firestore
- Profile with Firebase user info and order history
- Admin screen to seed, add, and delete products
- Loading states and error messages

The included `app/google-services.json` is only a placeholder for Gradle sync. Replace it with your real Firebase config for live Firebase access.
