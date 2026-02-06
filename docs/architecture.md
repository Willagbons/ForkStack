com.example.forkstack
│
├── presentation/ // Android UI (Activities, Adapters, UI logic)
│
├── business/     // Domain logic, services, validation
│
├── persistence/  // Repository interfaces + implementations
│ ├── fake/       // In-memory repositories (ArrayList, HashMaps)
│ └── real/       // SQLite repositories
│
├── models/       // Plain data objects (User, Recipe, Ingredient, InstructionStep)
│ ├── dtos/       // Incomplete models used for method parameters (RegisterRequest, LoginRequest)
│
└── application/  // Composition root (wiring dependencies)
