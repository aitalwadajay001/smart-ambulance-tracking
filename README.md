# 🚑 Smart Ambulance Tracking System — Version 2.0

**Technology: Java 17 + Spring Boot + HTML + CSS + JavaScript + SQLite**

> ✅ No MySQL needed — SQLite auto-creates as a file on first run
> ✅ No Node.js / npm — frontend is plain HTML/CSS/JS served by Spring Boot
> ✅ Single click run in IntelliJ IDEA

---

## 📁 Project Structure

```
backend/
├── pom.xml
└── src/main/
    ├── java/com/ambulance/
    │   ├── SmartAmbulanceApplication.java
    │   ├── config/   DataSeeder.java, SecurityConfig.java
    │   ├── controller/ Auth, Request, Ambulance, Hospital, Admin
    │   ├── model/    User, Hospital, Ambulance, EmergencyRequest
    │   ├── repository/ (Spring Data JPA)
    │   ├── service/  Dispatch (Haversine), RequestService, GPSSimulator
    │   ├── security/ JwtUtil, JwtAuthFilter
    │   └── dto/      AuthDto
    └── resources/
        ├── application.properties   (SQLite config)
        └── static/
            ├── index.html           (Login / Register)
            ├── css/style.css
            ├── js/api.js
            └── pages/
                ├── patient.html
                ├── driver.html
                ├── hospital.html
                └── admin.html
```

---

## ⚡ How to Run in IntelliJ IDEA

### Prerequisites
- Java JDK 17+ → https://adoptium.net
- IntelliJ IDEA (Community or Ultimate) → https://www.jetbrains.com/idea
- That's it. No MySQL. No Node.js. No npm.

---

### Step 1 — Open Project
1. Launch IntelliJ IDEA
2. **File → Open** → select the `backend` folder (contains `pom.xml`)
3. Click **OK** → when asked "Trust project?" click **Trust Project**

---

### Step 2 — Wait for Maven
- IntelliJ auto-detects `pom.xml` and downloads all dependencies
- Watch the **bottom progress bar** — wait for it to finish (~2 min first time)
- If it doesn't start: right-click `pom.xml` → **Maven → Reload Project**

---

### Step 3 — Enable Lombok Annotation Processing
1. **File → Settings** (Windows) / **IntelliJ IDEA → Preferences** (Mac)
2. Go to: **Build, Execution, Deployment → Compiler → Annotation Processors**
3. Check ✅ **Enable annotation processing** → **OK**

---

### Step 4 — Run the App
1. Open `src/main/java/com/ambulance/SmartAmbulanceApplication.java`
2. Click the green **▶ Run** button next to the `main` method
   OR right-click the file → **Run 'SmartAmbulanceApplication'**

---

### Step 5 — Confirm Startup
Look for this in the Run console:
```
✅ Database seeded: 11 users, 10 hospitals, 10 ambulances
Started SmartAmbulanceApplication on port 8080
```
File `smart_ambulance.db` is created in the `backend/` folder automatically.

---

### Step 6 — Open in Browser
**http://localhost:8080**

---

## 👤 Demo Accounts (all passwords: password123)

| Role     | Email                   |
|----------|-------------------------|
| Admin    | admin@ambulance.com     |
| Driver   | driver1@ambulance.com   |
| Patient  | patient1@test.com       |
| Hospital | kems@hospital.com       |

---

## 🗺 Status Flow
```
PENDING → ASSIGNED → ON_THE_WAY → ARRIVED → COMPLETED
```

## 🛠 Tech Stack
| Layer      | Technology                    |
|------------|-------------------------------|
| Backend    | Java 17 + Spring Boot 3.2     |
| Auth       | Spring Security + JWT         |
| Database   | SQLite (zero installation)    |
| ORM        | Spring Data JPA + Hibernate   |
| Frontend   | HTML5 + CSS3 + JavaScript     |
| Algorithm  | Haversine nearest-dispatch    |
| Simulation | Spring @Scheduled GPS ticker  |

---

## ❓ Troubleshooting

| Problem | Fix |
|---------|-----|
| Port 8080 in use | Change `server.port=9090` in `application.properties` |
| Lombok red errors | Enable annotation processing (Step 3) |
| DB locked error | Stop the previous running instance first |
| JWT expired | Logout and login again |
