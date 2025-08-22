# 🎬 Movie App (Jetpack Compose)

**Movie App** یک اپلیکیشن اندرویدی نوشته‌شده با **Kotlin** و **Jetpack Compose** است که لیست فیلم‌ها را از API دریافت می‌کند و اطلاعات جزئی هر فیلم را نمایش می‌دهد. این پروژه شامل **Navigation Compose**، **Pagination** و معماری **MVVM** است.

---

## ✅ ویژگی‌ها
- نمایش لیست فیلم‌ها به صورت **Grid**  
- صفحه جزئیات فیلم با پوستر، بازیگران، امتیاز و عکس‌ها  
- **Pagination** برای لود داده‌ها به صورت تدریجی  
- استفاده از **Retrofit** برای ارتباط با API  
- طراحی مدرن با **Jetpack Compose**  
- Navigation بین صفحات با **NavHost**  

---

## 🛠️ تکنولوژی‌ها
- **Kotlin**
- **Jetpack Compose**
- **Navigation Component (Compose)**
- **Retrofit**
- **ViewModel**
- **State Management با Compose**

---

## 📂 ساختار پروژه
```
.
├── MainActivity.kt
├── navigation/
│   └── NavGraph.kt
├── ui/
│   ├── BannerScreen.kt
│   ├── HomeScreen.kt
│   ├── DetailScreen.kt
├── data/
│   ├── Repository.kt
│   ├── ApiService.kt
│   └── models/
│       ├── MoviesList.kt
│       └── Details.kt
└── viewmodel/
    └── MovieViewModel.kt
```

---

## ▶️ نحوه اجرا
1. پروژه را کلون کنید:
   ```bash
   git clone https://github.com/username/MovieApp.git
   ```
2. Android Studio را باز کرده و پروژه را ایمپورت کنید.
3. `Gradle Sync` را اجرا کنید.
4. پروژه را روی شبیه‌ساز یا دستگاه اجرا کنید.

---

## 📸 اسکرین‌شات‌ها

### Banner Screen
![Banner Screen](screenshots/banner_screen.png)

### Home Screen
![Home Screen](screenshots/home_screen.png)

### Detail Screen
![Detail Screen](screenshots/detail_screen.png)

یا نمایش در یک ردیف:
<p align="center">
  <img src="screenshots/banner_screen.png" width="250"/>
  <img src="screenshots/home_screen.png" width="250"/>
  <img src="screenshots/detail_screen.png" width="250"/>
</p>

---

## 📄 لایسنس
این پروژه تحت لایسنس MIT ارائه می‌شود.
