package com.example.cardex.network

import com.squareup.moshi.Json

data class MakesResponse(
    @Json(name = "Makes") val makes: List<MakeResponse>
)
