package com.example.mycookbook.data.database

import com.example.mycookbook.data.database.network.safeCall
import com.example.mycookbook.data.model.FoodRecipe
import com.example.mycookbook.util.Constants.Companion.API_KEY
import com.example.mycookbook.util.Constants.Companion.BASE_URL
import com.example.mycookbook.util.NetworkResult
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class RemoteDataSource (
    private val httpClient: HttpClient
) {

    suspend fun getRecipes(queries: Map<String, String>): NetworkResult<FoodRecipe> {
        return safeCall {
            httpClient.get("$BASE_URL/recipes/complexSearch") {
                queries.forEach { (key, value) ->
                    parameter(key, value)
                }
            }
        }
    }

    suspend fun searchRecipes(searchQuery: Map<String, String>): NetworkResult<FoodRecipe> {
        return safeCall {
            httpClient.get("$BASE_URL/recipes/complexSearch") {
                searchQuery.forEach { (key, value) ->
                    parameter(key, value)
                }
            }
        }
    }

    suspend fun getRandomRecipes(): NetworkResult<FoodRecipe> {
        return safeCall<FoodRecipe> {
            httpClient.get("$BASE_URL/recipes/random")
        }
    }

//    suspend fun getFoodJoke(apiKey: String): Result<FoodJoke, NetworkError> {
//        return safeCall {
//            httpClient.get("$BASE_URL/food/jokes/random") {
//                parameter("apiKey", apiKey)
//            }.body<FoodJoke>()
//        }
//    }
}