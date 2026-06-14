package com.example.movielist.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

// Singleton Retrofit - jedna instancja polaczenia z API
object RetrofitInstance {

    private const val BASE_URL = "https://www.omdbapi.com/"

    // "by lazy" - tworzone dopiero przy pierwszym uzyciu
    val api: OmdbApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(OmdbApiService::class.java)
    }
}
