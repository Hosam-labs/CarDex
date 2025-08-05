package com.example.cardex.network

import com.squareup.moshi.Json

data class ModelResponse(
    @field:Json(name = "model_name") val model: String,
    @field:Json(name = "model_make_id") val make: String
)
