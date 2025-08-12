package com.example.cardex.network

import com.squareup.moshi.Json

data class ModelResponse(
    @Json(name = "model_name") val model: String,
    @Json(name = "model_make_id") val make: String,
    @Json(name = "model_year") val year: String?,
    @Json(name = "model_trim") val trim: String?,
    @Json(name = "model_id") val modelId: String?
)
