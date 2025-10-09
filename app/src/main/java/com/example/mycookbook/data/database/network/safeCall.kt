package com.example.mycookbook.data.database.network

import com.example.mycookbook.util.NetworkResult
import io.ktor.client.call.body
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import io.ktor.http.isSuccess
import io.ktor.util.network.UnresolvedAddressException
import kotlinx.coroutines.CancellationException
import kotlinx.serialization.SerializationException
import java.net.UnknownHostException

suspend inline fun <reified T> safeCall(
    crossinline execute: suspend () -> HttpResponse
): NetworkResult<T> {
    val response = try {
        execute()
    } catch (e: UnknownHostException) {
        return NetworkResult.Error("No internet connection")
    } catch (e: UnresolvedAddressException) {
        return NetworkResult.Error("No internet connection")
    } catch (e: SerializationException) {
        return NetworkResult.Error("Data parsing error")
    } catch (e: CancellationException) {
        throw e // Don't swallow coroutine cancellations
    } catch (e: Exception) {
        return NetworkResult.Error("Unknown error: ${e.localizedMessage}")
    }

    return try {
        if (response.status.isSuccess()) {
            val data = response.body<T>()
            NetworkResult.Success(data)
        } else {
            val errorBody = response.bodyAsText()
            NetworkResult.Error("Error ${response.status.value}: $errorBody")
        }
    } catch (e: SerializationException) {
        NetworkResult.Error("Failed to parse response")
    } catch (e: Exception) {
        NetworkResult.Error("Unknown error: ${e.localizedMessage}")
    }
}
