package co.uk.interiorplanner.ai

import co.uk.interiorplanner.data.*

object DesignAI {

    private val STYLES = listOf(
        Style("scandi","Scandinavian","Light woods, neutral palette, minimal clutter"),
        Style("industrial","Industrial","Metal, dark wood, exposed textures"),
        Style("boho","Boho","Eclectic, woven textures, plants"),
        Style("modern","Modern","Clean lines, monochrome, bold accents")
    )

    fun styles() = STYLES

    fun suggest(styleId: String): DesignSuggestion {
        val style = STYLES.first { it.id == styleId }
        val items = when (styleId) {
            "scandi" -> listOf(
                Product3D(
                    id = "scandi_sofa",
                    name = "Scandi 2-Seat Sofa",
                    glbUrl = "https://storage.googleapis.com/ar-answers-in-search-models/static/Sofa.glb",
                    thumbnailUrl = "https://storage.googleapis.com/ar-answers-in-search-models/static/Sofa.png",
                    price = "£399",
                    affiliateUrl = "https://www.amazon.co.uk/s?k=scandi+sofa&tag=YOURTAG-21",
                    widthM = 1.6f, heightM = 0.8f, depthM = 0.8f
                ),
                Product3D(
                    id = "oak_table",
                    name = "Light Oak Coffee Table",
                    glbUrl = "https://storage.googleapis.com/ar-answers-in-search-models/static/CoffeeTable.glb",
                    thumbnailUrl = "https://storage.googleapis.com/ar-answers-in-search-models/static/CoffeeTable.png",
                    price = "£119",
                    affiliateUrl = "https://www.amazon.co.uk/s?k=oak+coffee+table&tag=YOURTAG-21",
                    widthM = 1.0f, heightM = 0.4f, depthM = 0.6f
                )
            )
            "industrial" -> listOf(
                Product3D(
                    id = "metal_shelf",
                    name = "Steel & Wood Shelf",
                    glbUrl = "https://storage.googleapis.com/ar-answers-in-search-models/static/Chair.glb",
                    thumbnailUrl = "https://storage.googleapis.com/ar-answers-in-search-models/static/Chair.png",
                    price = "£149",
                    affiliateUrl = "https://www.amazon.co.uk/s?k=industrial+shelf&tag=YOURTAG-21",
                    widthM = 0.8f, heightM = 1.8f, depthM = 0.35f
                )
            )
            "boho" -> listOf(
                Product3D(
                    id = "woven_chair",
                    name = "Woven Lounge Chair",
                    glbUrl = "https://storage.googleapis.com/ar-answers-in-search-models/static/Chair.glb",
                    thumbnailUrl = "https://storage.googleapis.com/ar-answers-in-search-models/static/Chair.png",
                    price = "£129",
                    affiliateUrl = "https://www.amazon.co.uk/s?k=boho+chair&tag=YOURTAG-21",
                    widthM = 0.7f, heightM = 0.9f, depthM = 0.7f
                ),
                Product3D(
                    id = "plant_large",
                    name = "Large Indoor Plant",
                    glbUrl = "https://storage.googleapis.com/ar-answers-in-search-models/static/PottedPlant.glb",
                    thumbnailUrl = "https://storage.googleapis.com/ar-answers-in-search-models/static/PottedPlant.png",
                    price = "£39",
                    affiliateUrl = "https://www.amazon.co.uk/s?k=indoor+plant&tag=YOURTAG-21",
                    widthM = 0.5f, heightM = 1.2f, depthM = 0.5f
                )
            )
            else -> listOf(
                Product3D(
                    id = "modern_sofa",
                    name = "Modern Sofa",
                    glbUrl = "https://storage.googleapis.com/ar-answers-in-search-models/static/Sofa.glb",
                    thumbnailUrl = "https://storage.googleapis.com/ar-answers-in-search-models/static/Sofa.png",
                    price = "£499",
                    affiliateUrl = "https://www.amazon.co.uk/s?k=modern+sofa&tag=YOURTAG-21",
                    widthM = 1.8f, heightM = 0.8f, depthM = 0.85f
                )
            )
        }
        return DesignSuggestion(style, items)
    }
}
