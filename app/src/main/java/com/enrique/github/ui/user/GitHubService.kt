package com.enrique.github.ui.user

import com.enrique.github.BuildConfig
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path

interface GitHubService {
    @GET("users/{user}")
    suspend fun getUser(@Path("user") user: String): User

    @GET("users/{user}/repos")
    suspend fun getRepos(@Path("user") user: String): List<Repo>

    companion object {
        private const val BASE_URL = "https://api.github.com/"

        fun create(): GitHubService {
            val contentType = "application/json".toMediaType()
            val json = Json {
                ignoreUnknownKeys = true
            }

            val client = OkHttpClient.Builder()
            if (BuildConfig.DEBUG) {
                val logging = HttpLoggingInterceptor()
                logging.setLevel(HttpLoggingInterceptor.Level.BODY)
                client.addInterceptor(logging)
            }

            return Retrofit.Builder()
                .baseUrl(BASE_URL)
                .client(client.build())
                .addConverterFactory(json.asConverterFactory(contentType))
                .build()
                .create(GitHubService::class.java)
        }
    }
}
