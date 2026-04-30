# PantryDB — Android Starter Code

A recipe-browsing app powered by [TheMealDB](https://www.themealdb.com/) API. The networking, UI, and navigation are fully built for you. Your job is to wire up the **Room database layer** so users can save meals to their pantry.

---

## What's Already Built

| Screen | What it does |
|---|---|
| **Home** | Search for recipes by name or filter by category (Beef, Chicken, Dessert, Lamb, Pasta, Seafood, Vegetarian) |
| **Detail** | View full recipe info — ingredients, instructions, and a "Save to Pantry" button |
| **Pantry** | Shows saved meals — currently displays a placeholder until you implement Room |

---

## Your Task: Implement Room Persistence

The app already includes the Room dependency. You need to create three files and update two existing screens.

### Step 1 — Create the database layer (3 files)

**`FavouriteMeal.kt`** — the Room entity

```kotlin
@Entity(tableName = "favourite_meals")
data class FavouriteMeal(
    @PrimaryKey val idMeal: String,
    val strMeal: String,
    val strMealThumb: String
)
```

**`FavouriteMealDao.kt`** — the DAO

```kotlin
@Dao
interface FavouriteMealDao {
    @Query("SELECT * FROM favourite_meals")
    fun getAll(): Flow<List<FavouriteMeal>>

    @Query("SELECT EXISTS(SELECT 1 FROM favourite_meals WHERE idMeal = :id)")
    fun isSaved(id: String): Flow<Boolean>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(meal: FavouriteMeal)

    @Query("DELETE FROM favourite_meals WHERE idMeal = :id")
    suspend fun delete(id: String)
}
```

**`AppDatabase.kt`** — the Room database singleton

```kotlin
@Database(entities = [FavouriteMeal::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun favouriteMealDao(): FavouriteMealDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(context, AppDatabase::class.java, "pantry_db")
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
```

---

### Step 2 — Wire up `DetailScreen.kt`

Look for the three `// TODO` markers. Uncomment the hints to:

1. Get a reference to the database and DAO
2. Replace `val isSaved = false` with a live `Flow<Boolean>` from the DAO
3. Inside the FAB's `onClick`, launch a coroutine to insert or delete the meal

---

### Step 3 — Wire up `PantryScreen.kt`

Look for the three `// TODO` markers. Follow the hints to:

1. Get a reference to the database and DAO
2. Collect `dao.getAll()` as state
3. Replace the `EmptyPantryState` placeholder with a `LazyColumn` of `MealRow` items

> **Hint:** `MealRow` is defined in `HomeScreen.kt` — it's in the same package, so no import is needed.

---

## Project Structure

```
app/src/main/java/com/codepath/pantrydb/
├── AppNavigation.kt          # NavHost with 3 routes: home, detail/{mealId}, pantry
├── MainActivity.kt
├── model/
│   ├── Meal.kt               # Meal + MealsResponse data classes
│   └── MealDetail.kt         # Full detail with getIngredients() helper
├── network/
│   ├── MealApiService.kt     # Retrofit interface (search, filter, lookup)
│   └── RetrofitInstance.kt   # Retrofit singleton
└── ui/
    ├── HomeScreen.kt         # Search + category filter + MealRow composable
    ├── DetailScreen.kt       # Full recipe detail — has TODO markers
    └── PantryScreen.kt       # Saved meals screen — has TODO markers
```

Files you will **create**:

```
├── model/
│   └── FavouriteMeal.kt      # @Entity
├── db/
│   ├── FavouriteMealDao.kt   # @Dao
│   └── AppDatabase.kt        # @Database singleton
```

---

## API

All data comes from the free [TheMealDB API](https://www.themealdb.com/api.php) — no API key required.

| Endpoint | Used for |
|---|---|
| `search.php?s=query` | Search meals by name |
| `filter.php?c=category` | Filter meals by category |
| `lookup.php?i=id` | Fetch full meal detail |

---

## Dependencies

All dependencies are pre-configured in `gradle/libs.versions.toml` and `app/build.gradle.kts`.

| Library | Purpose |
|---|---|
| Jetpack Compose + Material3 | UI |
| Navigation Compose | Screen navigation |
| Retrofit + Gson | API networking |
| Coil | Image loading |
| Room + KSP | Local database (your task) |
| Kotlin Coroutines | Async operations |
