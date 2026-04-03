# ForkStack

ForkStack is an innovative recipe collection system that lets users create, manage, and organize their own recipes with ingredients, steps, tags, and images. It also includes features like recipe scaling, duplication, and sorting/filtering. Our goal is to provide a simple and intuitive cooking experience. 

#### Group Members

- Will Agbonselobho  
- Hayyan Haider  
- Amir Mohammadi  

---

## Project Documentation

### Project Agreements & Planning
- [Work Agreement](docs/G13-Work-Agreement.pdf)  
- [Vision Statement](docs/vision-statement.md) 
- [User Stories](https://code.cs.umanitoba.ca/comp3350-winter2026/A01-G13/-/issues?sort=created_date&state=opened&label_name%5B%5D=User%20Story&first_page_size=20) 
- [Features](https://code.cs.umanitoba.ca/comp3350-winter2026/A01-G13/-/issues?sort=created_date&state=opened&label_name%5B%5D=Feature&first_page_size=20)

### Additional Documentation
 
- [Programming Standards](docs/programming-standard.md)
- [Retrospective](docs/retrospective.md)
- [Version Control](docs/version-control.md) 

---

## Architecture
- [Architecture Overview](docs/architecture.md)
- [Architecture Diagram](docs/architecture-3.png)

---

## Architecture
- [Architecture Overview](docs/architecture.md)
- [Architecture Diagram (Iteration-1)](docs/architecture-1.png)
- [Architecture Diagram (Iteration-2)](docs/architecture-2.png)
- [Architecture Diagram (Iteration-3)](docs/architecture-3.png)

**Architecture Overview**
```
com.example.forkstack
│
├── presentation/     // Android UI (Activities, Adapters, UI logic)
│   ├── constants/
│   └── ...
├── business/         // Domain logic, services, validation
│   ├── services/
│   ├── validation/
│   └── constants/
├── persistence/      // Repository interfaces + implementations
│   ├── fake/         // In-memory repositories (ArrayList, HashMaps)
│   ├── sql/          // Database schemas
│   └── sqlite/       // SQLite repositories
├── models/           // Plain data objects (User, Recipe, Ingredient, InstructionStep)
│   └── dtos/         // Incomplete models used for method parameters (RegisterRequest, LoginRequest)
└── application/      // Composition root (wiring dependencies)

```
---

## Dependencies & Development Tools

- Android SDK
    * `compileSdk = 34`
    * `targetSdk = 34`
    * `minSdk = 26`
- Java: JDK 17 or higher 
- Gradle Wrapper (included)
- Recommended Emulator: Pixel 9, Android 15 (API level 35)

---

## Build + Run Instructions
1. Clone the repository:  
```bash
git clone https://code.cs.umanitoba.ca/comp3350-winter2026/A01-G13/
```
2. Wait for Gradle sync to complete
3. Build the app and run on of an emulator or connected device

### Admin Account
**Username**: dev
**Password**: password

---
## Test Execution Instructions 

### Unit Tests

Run with:
```
./gradlew testDebugUnitTest
```
### Integration and End-to-End Tests

Run with:
```
./gradlew connectedDebugAndroidTest
```
### All tests

Run with:
```
./gradlew testDebugUnitTest connectedDebugAndroidTest
```
