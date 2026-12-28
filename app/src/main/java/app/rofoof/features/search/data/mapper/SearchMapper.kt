package app.rofoof.features.search.data.mapper

import app.rofoof.features.search.data.response.EventDto
import app.rofoof.features.search.data.response.ProductDto
import app.rofoof.features.search.data.response.SearchResponseDto
import app.rofoof.features.search.domain.model.Event
import app.rofoof.features.search.domain.model.Product
import app.rofoof.features.search.domain.model.SearchResponse
import app.rofoof.features.stores.data.mapper.mapFromDomain4
import app.rofoof.features.stores.data.mapper.mapFromModel4

fun ProductDto.mapFromModel() = Product(
    id = id,
    storeId = storeId,
    storeName = storeName,
    categoryId = categoryId,
    name = name,
    nameEn = nameEn,
    nameAr = nameAr,
    description = description,
    descriptionEn = descriptionEn,
    descriptionAr = descriptionAr,
    image = image,
    price = price,
    originalPrice = originalPrice,
    discountPercent = discountPercent,
    url = url,
    isFeatured = isFeatured,
    createdAt = createdAt,
)

fun Product.mapFromDomain() = ProductDto(
    id = id,
    storeId = storeId,
    storeName = storeName,
    categoryId = categoryId,
    name = name,
    nameEn = nameEn,
    nameAr = nameAr,
    description = description,
    descriptionEn = descriptionEn,
    descriptionAr = descriptionAr,
    image = image,
    price = price,
    originalPrice = originalPrice,
    discountPercent = discountPercent,
    url = url,
    isFeatured = isFeatured,
    createdAt = createdAt,
    store = 0,
)

fun EventDto.mapFromModel3() = Event(
    id = id,
    name = name.orEmpty(),
    nameEn = nameEn.orEmpty(),
    nameAr = nameAr.orEmpty(),
    logo = logo.orEmpty(),
    cover = cover.orEmpty(),
    startDate = startDate.orEmpty(),
    endDate = endDate.orEmpty(),
    venueName = venueName.orEmpty(),
)

fun Event.mapFromDomain3() = EventDto(
    id = id,
    name = name,
    nameEn = nameEn,
    nameAr = nameAr,
    logo = logo,
    cover = cover,
    startDate = startDate,
    endDate = endDate,
    venueName = venueName,
)

fun SearchResponseDto.mapFromModel2() = SearchResponse(
    stores = stores.map { it.mapFromModel4() },
    products = products.map { it.mapFromModel() },
    events = events.map { it.mapFromModel3() },
)

fun SearchResponse.mapFromDomain2() = SearchResponseDto(
    stores = stores.map { it.mapFromDomain4() },
    products = products.map { it.mapFromDomain() },
    events = events.map { it.mapFromDomain3() },
)