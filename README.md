# 🐄 Gokula-Health

**Digital Cattle Health & Milk Yield Management for Indian Dairy Farmers**

Gokula-Health is a modern, offline-first Android application built with Kotlin & Jetpack Compose. It empowers dairy farmers to digitally manage cattle health records, track daily milk yields, schedule vaccinations, monitor heat cycles, and generate monthly reports — all from a single, beautifully designed app.

---

## ✨ Features

### 🐮 Cattle Management
- Register cattle with name, ear tag ID, breed, date of birth, weight, and photo
- View detailed cattle profiles with health status
- Support for 16+ Indian & international breeds (Holstein Friesian, Jersey, Gir, Sahiwal, Murrah, etc.)
- Delete cattle with cascade removal of all associated records

### 🥛 Milk Diary
- Log daily morning & evening milk yields per cattle
- Auto-calculate total daily yield
- 30-day yield chart with visual trend analysis
- Monthly average tracking
- Edit or delete existing entries

### 💉 Vaccination Tracker
- Schedule vaccinations with auto-suggested due dates
- Support for FMD, Brucellosis, HS, BQ, Theileria, Deworming, Anthrax & Custom vaccines
- Smart interval suggestions based on vaccine type
- Mark vaccines as completed
- Push notification reminders on due dates via AlarmManager

### 🔴 Heat Cycle Monitor
- Track last heat and calving dates per cattle
- Auto-predict next heat cycle (21-day cycle) and calving (283-day gestation)
- Live alert badges for cattle approaching heat within 3 days
- Push notification alerts for upcoming heat cycles

### 📊 Reports & Export
- Monthly performance reports per cattle
- Milk yield totals, daily averages, and income projections
- Vaccine compliance percentage tracking
- One-tap PDF export with full report data

### ⚙️ Settings
- Farm name configuration
- Milk price per liter (₹/L) for income calculations
- Notification enable/disable toggle
- Language support: English & ಕನ್ನಡ (Kannada)

---

## 🎨 Design

The app features a **Liquid Glass UI** inspired by Apple's latest design language:

- **Frosted glass cards** with animated refraction shimmer and edge highlights
- **Pill-shaped floating bottom navigation bar** with translucent glass effect
- **Circular liquid glass buttons** for header actions (alerts, settings, navigation)
- **Deep dark backgrounds** (0x050A15) for maximum glass contrast
- **Vivid accent colors** — Ice Blue, Health Green, Alert Amber, Danger Red
- **Smooth micro-animations** — entry cards slide in with staggered delays
- **Premium typography** with proper text hierarchy (Primary → Secondary → Tertiary)

---

## 🏗️ Architecture

```
MVVM (Model-View-ViewModel)
├── UI Layer (Jetpack Compose)
│   ├── Screens (Dashboard, Cattle, Milk, Vaccine, HeatCycle, Reports, Settings)
│   ├── Components (LiquidGlassCard, GlassBottomBar, CircleButton, GlowingButton)
│   └── Theme (Colors, Typography)
├── ViewModel Layer
│   ├── DashboardViewModel
│   ├── CattleViewModel
│   ├── MilkViewModel
│   ├── VaccineViewModel
│   └── ReportsViewModel
├── Data Layer
│   ├── Room Database (SQLite)
│   │   ├── CattleEntity, MilkEntryEntity, VaccineEntity
│   │   ├── CattleDao, MilkDao, VaccineDao
│   │   └── AppDatabase (singleton)
│   ├── Repositories (CattleRepository, MilkRepository, VaccineRepository)
│   └── DataStore (user preferences)
└── System Services
    ├── AlarmScheduler (exact alarms for notifications)
    ├── AlarmReceiver (BroadcastReceiver)
    ├── BootReceiver (re-schedule alarms after reboot)
    └── NotificationHelper (channels + notification display)
```

---

## 🛠️ Tech Stack

| Technology | Purpose |
|-----------|---------|
| **Kotlin** | Primary language |
| **Jetpack Compose** | Declarative UI framework |
| **Material 3** | Design system components |
| **Room** | Local SQLite database with type-safe queries |
| **Kotlin Coroutines + Flow** | Asynchronous data streams |
| **Navigation Compose** | Screen navigation with type-safe arguments |
| **DataStore** | User preferences persistence |
| **AlarmManager** | Scheduled notification delivery |
| **Coil** | Image loading (cattle photos) |
| **KSP** | Kotlin Symbol Processing for Room codegen |

---

## 📱 Requirements

- **Android SDK**: API 24+ (Android 7.0 Nougat)
- **Target SDK**: API 34 (Android 14)
- **Build Tool**: Gradle 8.x with Kotlin DSL
- **IDE**: Android Studio Hedgehog or later

---

## 🚀 Getting Started

### Prerequisites
- Android Studio (latest stable)
- JDK 17+ (bundled with Android Studio)
- Android SDK with API 34

### Build & Run

```bash
# Clone the repository
git clone https://github.com/your-username/gokula-health.git
cd gokula-health

# Build debug APK
./gradlew assembleDebug

# Install on connected device
./gradlew installDebug
```

The debug APK will be generated at:
```
app/build/outputs/apk/debug/app-debug.apk
```

---

## 📂 Project Structure

```
app/src/main/
├── java/com/gokulahealth/
│   ├── GokulaHealthApp.kt          # Application class (DI setup)
│   ├── MainActivity.kt             # Entry point, permission handling
│   ├── alarm/
│   │   ├── AlarmScheduler.kt       # Schedule exact alarms
│   │   ├── AlarmReceiver.kt        # Handle alarm triggers
│   │   └── BootReceiver.kt         # Re-schedule after reboot
│   ├── data/
│   │   ├── db/                     # Room DAOs & Database
│   │   ├── entity/                 # Data models (Cattle, Milk, Vaccine)
│   │   └── repository/             # Repository pattern
│   ├── notification/
│   │   └── NotificationHelper.kt   # Notification channels & display
│   ├── ui/
│   │   ├── cattle/                 # Cattle screens & ViewModel
│   │   ├── components/             # Liquid Glass design system
│   │   ├── dashboard/              # Dashboard screen & ViewModel
│   │   ├── heatcycle/              # Heat cycle tracking
│   │   ├── milk/                   # Milk diary screens & ViewModel
│   │   ├── navigation/             # NavGraph with pill navbar
│   │   ├── reports/                # Reports & PDF export
│   │   ├── settings/               # App settings
│   │   ├── splash/                 # Onboarding splash screen
│   │   └── theme/                  # Colors, Typography, Theme
│   └── util/
│       ├── Constants.kt            # App-wide constants
│       ├── DateUtils.kt            # Date formatting & calculations
│       ├── Extensions.kt           # DataStore extension
│       └── ImageUtils.kt           # Photo save utility
└── res/
    ├── drawable/                   # Vector icons (vaccine, heat)
    ├── mipmap-*/                   # App launcher icons (all densities)
    ├── values/                     # Strings, colors, themes
    └── xml/                        # FileProvider paths
```

---

## 🔔 Permissions

| Permission | Purpose |
|-----------|---------|
| `SCHEDULE_EXACT_ALARM` | Vaccine & heat cycle notification scheduling |
| `POST_NOTIFICATIONS` | Display push notifications (Android 13+) |
| `RECEIVE_BOOT_COMPLETED` | Re-schedule alarms after device reboot |
| `CAMERA` | Capture cattle photos |
| `VIBRATE` | Notification vibration feedback |

---

## 🗄️ Database Schema

### cattle
| Column | Type | Notes |
|--------|------|-------|
| id | INTEGER | Primary key, auto-increment |
| ear_tag_id | TEXT | Unique identifier |
| name | TEXT | Cattle name |
| breed | TEXT | Breed (from predefined list) |
| dob | INTEGER | Date of birth (epoch ms) |
| weight_kg | REAL | Weight in kilograms |
| photo_path | TEXT | Local file path (nullable) |
| purchase_date | INTEGER | Purchase date (nullable) |
| last_heat_date | INTEGER | Last observed heat (nullable) |
| last_calving_date | INTEGER | Last calving date (nullable) |
| created_at | INTEGER | Record creation timestamp |

### milk_entries
| Column | Type | Notes |
|--------|------|-------|
| id | INTEGER | Primary key |
| cattle_id | INTEGER | FK → cattle(id), CASCADE |
| date | INTEGER | Entry date (epoch ms) |
| morning_liters | REAL | Morning yield |
| evening_liters | REAL | Evening yield |
| total_liters | REAL | Computed total |

### vaccines
| Column | Type | Notes |
|--------|------|-------|
| id | INTEGER | Primary key |
| cattle_id | INTEGER | FK → cattle(id), CASCADE |
| vaccine_name | TEXT | Vaccine type |
| last_given_date | INTEGER | Last administered |
| next_due_date | INTEGER | Scheduled due date |
| is_completed | INTEGER | Boolean flag |
| notes | TEXT | Optional notes |
| alarm_request_code | INTEGER | AlarmManager request code |

---

## 🌟 Key Design Decisions

1. **Offline-First**: Room database ensures the app works without internet connectivity — critical for rural areas
2. **Cascade Deletes**: Removing a cattle record automatically removes all associated milk entries and vaccinations via foreign key constraints
3. **AlarmManager over WorkManager**: Exact alarm scheduling ensures vaccination reminders fire at precise times
4. **Boot Receiver**: All scheduled alarms are re-registered after device reboot to prevent missed notifications
5. **Shared ViewModels**: ViewModels are scoped to the NavHost for efficient data sharing between related screens
6. **Form State Reset**: Forms automatically reset when entering add screens to prevent stale state issues

---

## 📸 Screenshots

*Install the APK and explore the liquid glass UI on your device!*

---

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

---

## 📄 License

This project is licensed under the MIT License — see the [LICENSE](LICENSE) file for details.

---

## 🙏 Acknowledgments

- Built for Indian dairy farmers with ❤️
- Liquid Glass UI inspired by Apple's modern design language
- Veterinary vaccine intervals based on Indian livestock health guidelines
- Breed list curated for Indian dairy farming context

---

**Gokula-Health** — *Empowering rural India with digital cattle management* 🇮🇳
