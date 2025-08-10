package co.uk.interiorplanner.data

import kotlinx.serialization.Serializable

@Serializable
data class Style(val id: String, val name: String, val description: String)

@Serializable
data class Product3D(
    val id: String,
    val name: String,
    val glbUrl: String,
    val thumbnailUrl: String,
    val price: String,
    val affiliateUrl: String,
    val widthM: Float = 1.0f,
    val heightM: Float = 1.0f,
    val depthM: Float = 1.0f
)

@Serializable
data class DesignSuggestion(
    val style: Style,
    val items: List<Product3D>
)
