package com.example.cardex.network

import com.squareup.moshi.Json

data class TrimsResponse(
    @Json(name = "Trims") val trims: List<ModelResponse>
)
