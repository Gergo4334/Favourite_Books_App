package hu.bme.aut.android.favouritebooksapp.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class BookDescriptionDto(
    @Serializable(with = BookDescriptionSerializer::class)
    val description: String? = null
)