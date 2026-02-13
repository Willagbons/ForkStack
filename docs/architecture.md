com.example.forkstack
│
├── presentation/ // Android UI (Activities, Adapters, UI logic)
│       MainActivity.java
│       RegisterActivity.java
│       DashboardActivity.java
│       AddRecipeActivity.java
│       ViewRecipeActivity.java
│       EditRecipeActivity.java
├── business/     // Domain logic, services, validation
│       services/
│           UserService.java
│           RecipeManager.java
│           ServingScaler.java
│       validation/
│           UserValidator.java
│           RecipeValidator.java
├── persistence/  // Repository interfaces + implementations
│ ├── fake/       // In-memory repositories (ArrayList, HashMaps)
│ │     UserPersistenceStub.java
│ │     RecipePersistenceStub.java
│ └── real/       // SQLite repositories
│       UserPersistence.java
│       RecipePersistence.java
│
├── models/       // Plain data objects (User, Recipe, Ingredient, InstructionStep)
│ ├── dtos/       // Incomplete models used for method parameters (RegisterRequest, LoginRequest)
│       LoginRequest.java
│       RegisterRequest.java
│   User.java
│   Recipe.java
│   Ingredient.java
│   InstructionStep.java
│   TimedInstructionStep.java
│   Timestamps.java
│   Unit.java
└── application/  // Composition root (wiring dependencies)
        AppServices.java
