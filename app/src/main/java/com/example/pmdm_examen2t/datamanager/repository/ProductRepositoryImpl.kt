package com.example.pmdm_examen2t.datamanager.repository

import com.example.pmdm_examen2t.datamanager.model.GetAllProductsResponse

class ProductRepositoryImpl : ProductRepository {

    override suspend fun getAllProducts(page: Int): GetAllProductsResponse {
        return PeticionesOnlineRetrofit.api.getAllProducts(page = 1)
    }

}