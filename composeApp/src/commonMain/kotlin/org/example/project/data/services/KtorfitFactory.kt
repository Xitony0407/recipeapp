package org.example.project.data.services

import de.jensklingenberg.ktorfit.Ktorfit
import io.ktor.client.HttpClient
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.request.accept
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

object KtorfitFactory {
    val base = "https://recipes.pjasoft.com/api/"
    //Clientes Http Axios, Fetch
    //No tenemos certeza de que la API responda siempre igual
    //Que pasa si la APi no responde con el Status code 409
    // API tarda en responder -> 10s
    private val httpClient = HttpClient{
        expectSuccess = false
        //Permite que la API tarde mas en dar su respuesta. Por defecto son 10 segundos
        install(HttpTimeout){
            requestTimeoutMillis = 40000
            connectTimeoutMillis = 40000
            socketTimeoutMillis = 40000
        }
        install(ContentNegotiation){
            json(
                Json {
                    isLenient = true //Permite Jsons imperfectos
                    ignoreUnknownKeys = true //Ignora propiedades no mapeadas
                }
            )
        }

        defaultRequest {
            contentType(ContentType.Application.Json)
            accept(ContentType.Application.Json)
        }
    }

    private val ktorfit = Ktorfit
        .Builder()
        .httpClient(httpClient)
        .baseUrl(base)
        .build()

    fun getAuthService() : AuthService{
        return ktorfit.createAuthService()
    }

    fun getRecipeService(): RecipeService {
        return ktorfit.createRecipeService()
    }
}