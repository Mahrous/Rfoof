package app.rofoof.features.categories.data.mapper

import app.rofoof.features.categories.data.response.CategoriesResponseDto
import app.rofoof.features.categories.data.response.CategoryDto
import app.rofoof.features.categories.domain.model.Categories
import app.rofoof.features.categories.domain.model.Category

//Category
fun CategoryDto.mapFromModel2() = Category(
    id = this.id,
    name = this.name,
    nameEn = this.nameEn,
    nameAr = this.nameAr,
    icon = this.icon,
)

fun Category.mapFromDomain2() = CategoryDto(
    id = this.id,
    name = this.name,
    nameEn = this.nameEn ?: "",
    nameAr = this.nameAr ?: "",
    icon = this.icon ?: "",
)

fun CategoriesResponseDto.mapFromModel3() = Categories(
    count = count,
    next = next,
    previous = previous,
    results = results.orEmpty().map { it.mapFromModel2() }
)

fun Categories.mapFromDomain3() = CategoriesResponseDto(
    count = count,
    next = next,
    previous = previous,
    results = results.map { it.mapFromDomain2() }
)

fun List<CategoryDto>.mapFromList(): List<Category> = this.map { it.mapFromModel2() }