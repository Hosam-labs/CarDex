package com.example.cardex.network

import com.squareup.moshi.Json

data class ModelsResponse(
    @Json(name = "Models") val models: List<ModelResponse>
)
