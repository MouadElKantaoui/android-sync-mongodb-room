package com.example.projetsyncapp.data.remote

import com.example.projetsyncapp.data.local.Project
import retrofit2.http.GET
import retrofit2.http.Path

interface ProjectApi {

    @GET("/projects/{id}")
    suspend fun getProjectById(@Path("id") id: String): Project
}
