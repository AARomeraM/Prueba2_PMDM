package com.example.pmdm_examen2t.datamanager.repository


import com.example.pmdm_examen2t.datamanager.model.GetAllProductsResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ProductRepository {

    @GET("products")
    suspend fun getAllProducts(@Query("page") page: Int): GetAllProductsResponse

}