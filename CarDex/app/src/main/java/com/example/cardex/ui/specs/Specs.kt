package com.example.cardex.ui.specs

import androidx.annotation.StringRes

data class SpecItem(
    @StringRes val labelRes: Int,
    val value: String
)

data class SpecCategory(
    @StringRes val titleRes: Int,
    val items: List<SpecItem>
)
