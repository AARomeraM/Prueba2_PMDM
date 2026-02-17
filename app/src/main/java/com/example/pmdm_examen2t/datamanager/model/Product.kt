package com.example.pmdm_examen2t.datamanager.model

data class Product(
    val id: String,
    val name: String,
    val description: String,
    val price: Double,
    val category: String,
    val image: String,
    val active: Boolean
)

data class GetAllProductsResponse(
    val page: Int,
    val perPage: Int,
    val total: Int,
    val totalPages: Int,
    val results: List<Product>
)
