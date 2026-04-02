# ForkStack

ForkStack is an innovative recipe collection system with AI-assisted features, designed to streamline cooking, sharing, and managing recipes.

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
- [Architecture Diagram](docs/architecture-2.png)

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

## Dependencies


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
