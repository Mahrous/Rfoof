package app.rofoof.features.categories.domain.model



data class Categories(
     val count: Int,
    val next: Int? = null,
    val previous: Int? = null,
    val results: List<Category> = emptyList(),
)
