package com.codepath.pantrydb.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.AssistChip
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.codepath.pantrydb.model.MealDetail
import com.codepath.pantrydb.network.RetrofitInstance

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(mealId: String, onBack: () -> Unit) {
    var meal by remember { mutableStateOf<MealDetail?>(null) }
    var isLoading by remember { mutableStateOf(true) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    // ─────────────────────────────────────────────
    // TODO: Step 1 — get access to the pantry database
    //
    // val context = LocalContext.current
    // val db = remember { AppDatabase.getDatabase(context) }
    // val dao = db.favouriteMealDao()
    // ─────────────────────────────────────────────

    // ─────────────────────────────────────────────
    // TODO: Step 2 — check if this meal is already saved in the pantry
    //
    // Replace the line below with a live check from the database:
    //   val isSaved by dao.isSaved(mealId).collectAsState(initial = false)
    //
    // Hint: isSaved(mealId) returns a Flow<Boolean> — collectAsState() subscribes
    // to it and gives you a State<Boolean> that updates automatically.
    // ─────────────────────────────────────────────
    val isSaved = false // Remove this line once you've completed Step 2

    val scope = rememberCoroutineScope()

    LaunchedEffect(mealId) {
        try {
            val response = RetrofitInstance.api.getMealById(mealId)
            meal = response.meals?.firstOrNull()
        } catch (e: Exception) {
            errorMessage = "Could not load recipe details."
        } finally {
            isLoading = false
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(meal?.strMeal ?: "Recipe") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        floatingActionButton = {
            meal?.let {
                ExtendedFloatingActionButton(
                    onClick = {
                        // ─────────────────────────────────────────────
                        // TODO: Step 3 — save or remove this meal from the pantry
                        //
                        // DAO operations are suspend functions, so wrap them in scope.launch { }
                        //
                        // If isSaved is true  → remove from pantry:
                        //   scope.launch { dao.delete(FavouriteMeal(mealId, ...)) }
                        //
                        // If isSaved is false → add to pantry:
                        //   scope.launch { dao.insert(FavouriteMeal(mealId, ...)) }
                        //
                        // Hint: the fields you need are in the `meal` variable above.
                        // ─────────────────────────────────────────────
                    },
                    icon = {
                        Icon(
                            imageVector = if (isSaved) Icons.Filled.Favorite
                                          else Icons.Outlined.FavoriteBorder,
                            contentDescription = null
                        )
                    },
                    text = { Text(if (isSaved) "Saved to Pantry" else "Save to Pantry") }
                )
            }
        }
    ) { paddingValues ->
        when {
            isLoading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            errorMessage != null -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = errorMessage!!, color = MaterialTheme.colorScheme.error)
                }
            }

            meal != null -> {
                val currentMeal = meal!!
                val ingredients = currentMeal.getIngredients()

                LazyColumn(
                    modifier = Modifier.padding(paddingValues),
                    contentPadding = PaddingValues(bottom = 96.dp) // leave room for the FAB
                ) {
                    item {
                        AsyncImage(
                            model = currentMeal.strMealThumb,
                            contentDescription = currentMeal.strMeal,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(240.dp)
                        )
                    }

                    item {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = currentMeal.strMeal,
                                style = MaterialTheme.typography.headlineSmall
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                currentMeal.strCategory?.takeIf { it.isNotBlank() }?.let {
                                    AssistChip(onClick = {}, label = { Text(it) })
                                }
                                currentMeal.strArea?.takeIf { it.isNotBlank() }?.let {
                                    AssistChip(onClick = {}, label = { Text(it) })
                                }
                            }
                        }
                    }

                    if (ingredients.isNotEmpty()) {
                        item {
                            Text(
                                text = "Ingredients",
                                style = MaterialTheme.typography.titleMedium,
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                            )
                        }
                        items(ingredients) { (ingredient, measure) ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 6.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(ingredient, style = MaterialTheme.typography.bodyMedium)
                                Text(
                                    text = measure,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
                        }
                    }

                    currentMeal.strInstructions?.takeIf { it.isNotBlank() }?.let { instructions ->
                        item {
                            Text(
                                text = "Instructions",
                                style = MaterialTheme.typography.titleMedium,
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                            )
                            Text(
                                text = instructions,
                                style = MaterialTheme.typography.bodyMedium,
                                lineHeight = 24.sp,
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
