package com.example.cardex.network

import com.squareup.moshi.Json

data class ModelResponse(
    @Json(name = "model_name") val model_name: String,
    @Json(name = "model_make_id") val model_make_id: String
)
