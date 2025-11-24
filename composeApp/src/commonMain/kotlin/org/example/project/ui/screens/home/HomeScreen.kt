package org.example.project.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import org.example.project.models.RecipePreview
import org.example.project.ui.screens.home.components.RecipeCard
import org.example.project.ui.viewmodels.HomeViewModel
import org.example.project.utils.hideKeyBoard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.layout.ContentScale
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil3.compose.AsyncImage
import kotlinx.coroutines.launch
import org.example.project.ui.LoginScreenRoute
import org.example.project.ui.RecipeTheme
import org.example.project.ui.screens.home.components.LoadingOverlay
import org.example.project.ui.screens.home.components.RecipeList
import org.jetbrains.compose.ui.tooling.preview.Preview


// 1.LazyColumn
//      item{Row } -> Header
//      item{Column } -> GenerateRecipe
//      item{LazyRow } -> Carrusel de Recetas
//      item{Text, LazyRow, CARD } -> QuickIdeas
//      item{Text } -> Todas las recetas
//      item() -> Todas las recetas

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController : NavController) {
    val colors = MaterialTheme.colorScheme
    val container = if (isSystemInDarkTheme()) colors.surface else Color.White
    var prompt by remember {
        mutableStateOf("")
    }
    var focusManager = LocalFocusManager.current
    val vm: HomeViewModel = viewModel()
    val sheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = false
    )
    val scope = rememberCoroutineScope()


    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.background)
            .padding(15.dp)
    ) {
        item {




























































            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 25.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = "Hola Ximena",
                        color = colors.onSurfaceVariant,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Normal
                    )
                    Text(
                        text = "Usuario",
                        color = colors.onBackground,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.ExtraBold
                    )
                }

                Box(
                    modifier = Modifier
                        .size(35.dp)
                        .clip(CircleShape)
                        .background(colors.primary.copy(alpha = 0.3f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "X",
                        color = colors.primary,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                IconButton(
                    onClick = { vm.logout()
                              navController.navigate(LoginScreenRoute){
                                  popUpTo(LoginScreenRoute){
                                      inclusive = true
                                  }
                              }},
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Logout,
                        contentDescription = "Cerrar Sesion",
                        tint = colors.primary
                    )
                }
            }
        }


        item {
            Spacer(Modifier.height(12.dp))
            Text(
                text = "Crea , cocina, comparte y disfruta",
                color = colors.onBackground, // <-- USA EL TEMA
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(16.dp))
            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                value = vm.ingredients,
                onValueChange = { vm.ingredients = it },
                shape = RoundedCornerShape(50.dp),
                singleLine = true,
                placeholder = { Text(text = "Escribe tus ingredientes...") },
                trailingIcon = {
                    IconButton(
                        onClick = {
                            hideKeyBoard(
                                focusManager = focusManager
                            )
                            vm.generateRecipe(){
                                scope.launch {
                                    sheetState.partialExpand()
                                }
                            }
                        },
                    ) {
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = "Buscar",
                            tint = Color.White,
                            modifier = Modifier
                                .size(45.dp)
                                .clip(CircleShape)
                                .background(colors.primary)
                                .padding(8.dp)
                        )
                    }
                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = container,
                    unfocusedContainerColor = container,
                    disabledContainerColor = container,
                    errorContainerColor = container,
                    focusedBorderColor = colors.primary,
                    unfocusedBorderColor = colors.primary.copy(alpha = 0.6f),
                    cursorColor = colors.primary,
                    focusedTextColor = colors.onSurface,
                    unfocusedTextColor = colors.onSurface,
                    focusedPlaceholderColor = colors.onSurfaceVariant,
                    unfocusedPlaceholderColor = colors.onSurfaceVariant
                )

            )
        }

        //Tus recetas recientes
        item {
            Spacer(Modifier.height(24.dp))

            Text(
                text = "Tus recetas recientes",
                color = colors.onBackground,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(16.dp))
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(vm.recentRecipes) { recipe ->
                    RecipeCard(recipe = recipe, onClick = {
                        scope.launch {
                            val recipePreview = RecipePreview(
                                title = recipe.title,
                                category = recipe.category,
                                minutes = recipe.minutes,
                                ingredients = recipe.ingredients,
                                instructions = recipe.instructions,
                                imageUrl = recipe.imageUrl ?: "",
                                stars = recipe.stars,
                                prompt = ""
                            )
                            vm.showModalFromList(recipePreview)

                            sheetState.partialExpand()
                        }
                    })
                }
            }
        }
        // Ideas Rapidas
        item {
            Spacer(Modifier.height(24.dp))

            val tags = listOf("Rapidas (10 min)", "Pocas Calorias", "Sin horno", "Desayunos")
            Text(
                text = "Ideas Rapidas",
                color = colors.onSurface,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(16.dp))
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(tags) { tag ->
                    Text(
                        text = tag,
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(colors.primary.copy(alpha = 0.1f))
                            .padding(horizontal = 20.dp, vertical = 10.dp),
                        color = colors.primary,
                        fontWeight = FontWeight.SemiBold,
                        style = MaterialTheme.typography.bodyMedium

                    )
                }
            }
        }

        item{
            val colors = MaterialTheme.colorScheme

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 24.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = colors.surfaceVariant
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 20.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = "¿No sabes qué cocinar hoy?",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = colors.onSurface
                        )
                        Text(
                            text = "Genera una receta aleatoria",
                            style = MaterialTheme.typography.bodyMedium,
                            color = colors.onSurfaceVariant
                        )
                    }

                    Icon(
                        imageVector = Icons.Default.AutoAwesome,
                        contentDescription = "Generar receta aleatoria",
                        tint = colors.primary,
                        modifier = Modifier.size(32.dp)
                    )
                }
            }
        }

        item{
            Text(
                text = "Todas Tus Recetas",
                color = colors.onSurface,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(12.dp))
        }

        items(vm.recipes) { recipe ->
            RecipeList(
                recipe = recipe,
                onClick = {
                    // TODO: Mandar a la receta
                }
            )
        }

    }

    if(vm.isLoading){
        LoadingOverlay()
    }
    if (vm.showSheet) {
        ModalBottomSheet(
            onDismissRequest = {
                scope.launch {
                    vm.showSheet = false
                    sheetState.hide()
                }
            },
            sheetState = sheetState,
        ) {
            Column(
                modifier = Modifier.fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 10.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                AsyncImage(
                    model = vm.generatedRecipe?.imageUrl,
                    contentDescription = vm.generatedRecipe?.title,
                    modifier = Modifier.fillMaxWidth()
                        .height(220.dp)
                        .clip(RoundedCornerShape(16.dp)),
                    contentScale = ContentScale.Crop
                )
                Spacer(Modifier.height(16.dp))
                Text(
                    text = vm.generatedRecipe?.title ?: "Sin Titulo",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    color = colors.onSurface
                )
                Spacer(Modifier.height(16.dp))
                Row(
                    modifier = Modifier.clip(CircleShape)
                        .background(colors.primary.copy(alpha = 0.15f))
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                )
                {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = "Estrellas",
                        tint = colors.primary,
                    )
                    Text(
                        text = "${vm.generatedRecipe?.stars}",
                        color = colors.primary,
                        fontWeight = FontWeight.Bold
                    )

                    Icon(
                        imageVector = Icons.Default.Schedule,
                        contentDescription = "Estrellas",
                        tint = colors.primary,
                    )
                    Text(
                        text = "${vm.generatedRecipe?.minutes} min",
                        color = colors.primary,
                        fontWeight = FontWeight.Bold
                    )

                    Icon(
                        imageVector = Icons.Default.Category,
                        contentDescription = "Estrellas",
                        tint = colors.primary,
                    )
                    Text(
                        text = "${vm.generatedRecipe?.category}",
                        color = colors.primary,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(Modifier.height(16.dp))
                Text(
                    text = "Ingredients",
                    color = colors.onSurface,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(16.dp))
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    val ingredients = vm.generatedRecipe?.ingredients ?: listOf()
                    ingredients.forEach { ingredient ->
                        Text(
                            text = ingredient,
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(colors.primary.copy(alpha = 0.1f))
                                .padding(horizontal = 20.dp, vertical = 10.dp),
                            color = colors.primary,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }

                Spacer(Modifier.height(16.dp))
                Text(
                    text = "Preparacion",
                    color = colors.onSurface,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(16.dp))

                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    val instructions = vm.generatedRecipe?.instructions ?: listOf()
                    instructions.forEachIndexed { index, instruction ->
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "${index + 1}.",
                                color = colors.primary,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = instruction,
                                color = colors.onSurface,
                                fontWeight = FontWeight.Normal,
                                modifier = Modifier.padding(start = 4.dp)
                            )
                        }


                    }
                    Spacer(Modifier.height(20.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        if (vm.isNewRecipe) {
                            Button(
                                onClick = { vm.hideModal() },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = colors.errorContainer,
                                    contentColor = colors.onErrorContainer
                                ),
                            ) {
                                Text(text = "Salir")
                            }
                            Spacer(Modifier.width(8.dp))
                            Button(
                                onClick = { vm.saveRecipeInDb() }, // Llama a guardar
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = colors.primary,
                                    contentColor = colors.onPrimary
                                ),
                            ) {
                                Text(text = "Guardar")
                            }
                        } else {
                            Button(
                                onClick = { vm.hideModal() },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = colors.primary,
                                    contentColor = colors.onPrimary
                                ),
                            ) {
                                Text(text = "Cerrar")
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview
@Composable
fun HomeScreenPreview(){
    RecipeTheme {
        HomeScreen(navController = rememberNavController())
    }
}