package com.example.notesapp.data.api

import com.example.notesapp.data.model.ApiModel
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path

/**
 * Get - get data
 * Post - push data
 * Put - update data
 *
 */


interface Notes2Api {

    @GET("v1/images/search?limit=10")
    fun getUser(): Call<ApiModel>?
}