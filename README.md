# ForkStack

ForkStack is an innovative recipe collection system with AI-assisted features.

## Group Members

* Will Agbonselobho

* Hayyan Haider 

* Amir Mohammadi

## Project Details

[Work Agreement](docs/G13-work-agreement.pdf)

## User Stories

[User stories](https://code.cs.umanitoba.ca/comp3350-winter2026/A01-G13/-/issues?sort=created_date&state=opened&label_name%5B%5D=User%20Story&first_page_size=20)

## Features

[Features](https://code.cs.umanitoba.ca/comp3350-winter2026/A01-G13/-/issues?sort=created_date&state=opened&label_name%5B%5D=Feature&first_page_size=20)


### Vision Statement

ForkStack is a recipe collection system for individual users to create and manage personal recipes in one centralized place.
It will allow authenticated users to create accounts and maintain their own private collections of recipes. Users will be able to manually create, update, delete, and view recipes, as well as adjust ingredient quantities by multiplying or dividing servings. Each recipe will store information, such as ingredients, preparation steps, servings, estimated calorie count, and cooking time. 

ForkStack will support recipe organization through tags and categories, including options such as vegetarian, vegan, keto, dessert, gluten-free, under 30 minutes, and high-calorie or low-fat meals. Users will be able to quickly filter and sort recipes using these classifications to find recipes that meet their needs.  As well as features like recipe duplication for creating variations, automatic difficulty estimation based on the complexity of the recipe, and a built-in timer to support active cooking within the app.

Artificial intelligence features will be introduced incrementally to further reduce the effort involved in planning and creating meals. Users will be able to create recipes with AI assistance by providing prompts with desired ingredients and receive AI-suggested recipes based on their existing collection. ForkStack will also provide AI-assisted estimated nutritional breakdowns for recipes.

ForkStack is primarily designed for individual users such as home cooks, students, and anyone who meal preps, who want a centralized and efficient way of managing their recipes. Users will authenticate into the system and be able to browse their personal recipe collection, duplicate existing recipes to create variations, and use built-in tools such as a cooking timer while preparing meals. Recipes can be sorted and filtered based on attributes such as estimated calorie count and dietary categories.

With ForkStack, users will be able to replace informal recipe management methods such as handwritten notes, screenshots, or bookmarked webpages, which are difficult to organize and search, with a centralized and intelligent solution. By combining structured recipe management,  artificial intelligence assistance, and other cooking-focused tools into a single application, ForkStack removes the friction commonly associated with meal planning. Users will be able to perform quick check-ins to find, modify, or create recipes in minutes rather than spending time searching across multiple sources, giving more time to focus on actually cooking.

ForkStack will be considered successful if the following criteria are met:

* All planned features operate correctly on supported Android versions.

* At least 70% of test users report that the system is easier to use than their previous recipe management methods, based on a survey.

* During evaluation, users successfully create, modify, or delete at least 5 recipes in the system.

---

## Architecture

[Architecture Markdown](docs/architecture.md)

```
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

```

[Architecture Image](docs/architecture-1.png)

## Programming Standard

[Programming Standard](docs/Programming%20Standard.md)