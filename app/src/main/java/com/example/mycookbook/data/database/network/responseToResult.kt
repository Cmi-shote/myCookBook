package com.example.mycookbook.data.database.network

import com.example.mycookbook.util.NetworkResult
import io.ktor.client.call.NoTransformationFoundException
import io.ktor.client.statement.HttpResponse
import io.ktor.client.call.body

//map response to the corresponding Result type
// reified is needed to get the type information on the generic argument
suspend inline fun <reified T> responseToResult(
    response: HttpResponse
) : NetworkResult<T> {
    return when (response.status.value) {
        in 200..299 -> {
            try {
                NetworkResult.Success(response.body<T>())
            } catch (e: NoTransformationFoundException) {
                NetworkResult.Error("Serialization error")
            } //so the exception is to catch when kotlin serialization is not able to parse the returned json to the specified data class
        } // http status code that have these values are considered successful request

        408 -> NetworkResult.Error("Request timeout")
        429 -> NetworkResult.Error("Too many requests")
        in 500..599 -> NetworkResult.Error("Server error")
        else -> NetworkResult.Error("Unknown error")
    }
}