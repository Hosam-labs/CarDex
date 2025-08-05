package com.example.cardex.network

import com.squareup.moshi.Json

data class MakeResponse(
    @Json(name = "make_id") val make: String
)
