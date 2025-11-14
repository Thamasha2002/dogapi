package com.example.dogviewer.network

import com.example.dogviewer.data.DogResponse
import retrofit2.http.GET

interface DogApiService {
    @GET("api/breeds/image/random/10")
    suspend fun getRandomDogImages(): DogResponse
}
