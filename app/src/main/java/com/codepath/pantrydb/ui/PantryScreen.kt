package com.codepath.pantrydb.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantryScreen(onBack: () -> Unit) {

    // ─────────────────────────────────────────────
    // TODO: Step 1 — create your database layer (three new files in a "database" package):
    //
    //   FavouriteMeal.kt   — @Entity data class
    //     Fields: idMeal (String, primary key), strMeal, strMealThumb, strCategory, strArea
    //
    //   FavouriteMealDao.kt — @Dao interface
    //     fun getAll(): Flow<List<FavouriteMeal>>
    //     fun isSaved(idMeal: String): Flow<Boolean>
    //     suspend fun insert(meal: FavouriteMeal)
    //     suspend fun delete(meal: FavouriteMeal)
    //
    //   AppDatabase.kt — @Database class (entities = [FavouriteMeal::class], version = 1)
    //     abstract fun favouriteMealDao(): FavouriteMealDao
    //     companion object with a getDatabase(context) singleton function
    // ─────────────────────────────────────────────

    // ─────────────────────────────────────────────
    // TODO: Step 2 — load saved meals from the database
    //
    // Once your database layer is ready, uncomment the lines below:
    //   val context = LocalContext.current
    //   val db = remember { AppDatabase.getDatabase(context) }
    //   val dao = db.favouriteMealDao()
    //   val savedMeals by dao.getAll().collectAsState(initial = emptyList())
    // ─────────────────────────────────────────────

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("My Pantry") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->

        // ─────────────────────────────────────────────
        // TODO: Step 3 — replace the placeholder below with a real list
        //
        // When savedMeals is empty:
        //   Show EmptyPantryState (already written below — just call it)
        //
        // When savedMeals is not empty:
        //   LazyColumn(contentPadding = PaddingValues(bottom = 16.dp)) {
        //       items(savedMeals) { meal ->
        //           MealRow(
        //               meal = Meal(meal.idMeal, meal.strMeal, meal.strMealThumb,
        //                           meal.strCategory, meal.strArea),
        //               onClick = { /* navigate to detail if you like */ }
        //           )
        //       }
        //   }
        //
        // Hint: MealRow is defined in HomeScreen.kt — same package, no import needed.
        // ─────────────────────────────────────────────

        // Placeholder — remove this once you've completed the TODOs above
        EmptyPantryState(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        )
    }
}

@Composable
private fun EmptyPantryState(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Outlined.FavoriteBorder,
                contentDescription = null,
                modifier = Modifier.size(64.dp),
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Your pantry is empty",
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Save recipes from the detail screen\nto see them here.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }
    }
}
