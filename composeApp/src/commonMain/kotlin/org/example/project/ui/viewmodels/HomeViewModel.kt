package org.example.project.ui.viewmodels

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import org.example.project.data.services.RecipeService
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import org.example.project.data.services.KtorfitFactory
import org.example.project.data.services.Preferences
import org.example.project.models.Prompt
import org.example.project.models.Recipe
import org.example.project.models.RecipePreview

class HomeViewModel : ViewModel() {
    private val recipeService = KtorfitFactory.getRecipeService()

    var ingredients by mutableStateOf("")

    var generatedRecipe by mutableStateOf<RecipePreview?>(null)
    var recentRecipes by mutableStateOf<List<Recipe>>(listOf())
    var recipes by mutableStateOf<List<Recipe>>(listOf())
    var showSheet by mutableStateOf(false)
    var userId = Preferences.getUserId()
    var isLoading by mutableStateOf(false)
    var isNewRecipe by mutableStateOf(false)

    init{
        loadRecipes()
    }

    fun loadRecipes(){
        viewModelScope.launch {
            try{
                isLoading = true
                val result = recipeService.getRecipesByUserId(userId)
                recipes = result
                recentRecipes = recipes.takeLast(5).reversed()
                println(result.toString())
            }catch(e: Exception){
                println(e.toString())
            }
            finally {
                isLoading = false
            }
        }
    }
    fun generateRecipe(onShowSheet:() -> Unit){
        viewModelScope.launch {
            try{
                isLoading = true
                if(ingredients.isBlank()) return@launch
                val prompt= Prompt(
                    ingredients = ingredients
                )
                val result = recipeService.generateRecipe(prompt)
                generatedRecipe = result
                isNewRecipe = true
                showSheet = true
                onShowSheet()
                println(result.toString())
            }catch (e: Exception){
                println(e.toString())
            }
            finally {
                isLoading = false
            }
        }
    }

    fun showModalFromList(recipe: RecipePreview){
        showSheet = true
        generatedRecipe = recipe
        isNewRecipe = false
    }

    fun saveRecipeInDb(){
        viewModelScope.launch {
            val recipe = Recipe(
                id = 0,
                category = generatedRecipe?.category ?: "",
                imageUrl = generatedRecipe?.imageUrl,
                ingredients = generatedRecipe?.ingredients ?: listOf(),
                instructions = generatedRecipe?.instructions ?: listOf(),
                userId = userId,
                minutes = generatedRecipe?.minutes ?: 0,
                stars = generatedRecipe?.stars ?: 0,
                title = generatedRecipe?.title ?: ""
            )
            val result = recipeService.saveRecipeInDb(
                recipe
            )
            showSheet = false
            loadRecipes()

        }
    }

    fun hideModal(){
        showSheet = false
        generatedRecipe = null
    }

    fun logout(){
        Preferences.clearPreferences()
    }
}