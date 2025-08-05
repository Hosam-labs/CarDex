package com.example.cardex.network

import com.squareup.moshi.Json

data class MakeResponse(
    @field:Json(name = "make_id") val make: String
)
