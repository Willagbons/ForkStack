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