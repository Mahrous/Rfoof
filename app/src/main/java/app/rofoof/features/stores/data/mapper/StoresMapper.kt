package app.rofoof.features.stores.data.mapper

import app.rofoof.features.categories.data.mapper.mapFromDomain2
import app.rofoof.features.categories.data.mapper.mapFromModel2
import app.rofoof.features.search.data.response.ProductDto
import app.rofoof.features.stores.data.request.AddAndUpdateProductRequestDto
import app.rofoof.features.stores.data.request.AddAndUpdateStoreRequestDto
import app.rofoof.features.stores.data.request.StoresFilterRequestDto
import app.rofoof.features.stores.data.response.BranchDto
import app.rofoof.features.stores.data.response.PaymentMethodDto
import app.rofoof.features.stores.data.response.ProductResponseDto
import app.rofoof.features.stores.data.response.ProductsResponseDto
import app.rofoof.features.stores.data.response.StoreDto
import app.rofoof.features.stores.data.response.StoresResponseDto
import app.rofoof.features.stores.domain.model.Branch
import app.rofoof.features.stores.domain.model.AddAndUpdateProductRequest
import app.rofoof.features.stores.domain.model.AddAndUpdateStoreRequest
import app.rofoof.features.stores.domain.model.PaymentMethod
import app.rofoof.features.stores.domain.model.Product
import app.rofoof.features.stores.domain.model.ProductsResponse
import app.rofoof.features.stores.domain.model.Store
import app.rofoof.features.stores.domain.model.Stores
import app.rofoof.features.stores.domain.model.StoresFilter


//Branch
fun BranchDto.mapFromModel() = Branch(
    id = this.id,
    address = this.address,
    latitude = this.latitude,
    longitude = this.longitude,
    isOpen = this.isOpen,
    openHours = this.openHours,
)

fun Branch.mapFromDomain() = BranchDto(
    id = this.id,
    address = this.address,
    latitude = this.latitude,
    longitude = this.longitude,
    isOpen = this.isOpen,
    openHours = this.openHours,
)


//Payment
fun PaymentMethodDto.mapFromModel3() = PaymentMethod(
    id = this.id,
    name = this.name,
    icon = this.icon,
)


fun PaymentMethod.mapFromDomain3() = PaymentMethodDto(
    id = this.id,
    name = this.name,
    icon = this.icon,
)


//Store
fun StoreDto.mapFromModel4() = Store(
    id = this.id,
    name = this.name,
    nameEn = this.nameEn,
    nameAr = this.nameAr,
    logo = this.logo,
    cover = this.cover,
    description = this.description,
    descriptionEn = this.descriptionEn,
    descriptionAr = this.descriptionAr,
    rating = this.rating,
    ratingCount = this.ratingCount,
    views = this.views,
    isOnline = this.isOnline,
    isInStore = this.isInStore,
    whatsappLink = this.whatsappLink,
    instagramLink = this.instagramLink,
    websiteUrl = this.websiteUrl,
    deeplink = this.deeplink,
    screenName = this.screenName,
    isTop = this.isTop,
    isRecommended = this.isRecommended,
    isRecentlyAdded = this.isRecentlyAdded,
    isTrending = this.isTrending,
    hasDeals = this.hasDeals,
    supportsInstallments = this.supportsInstallments,
    branches = this.branches?.map { it.mapFromModel() },
    categories = if (this.categories != null) this.categories.map { it.mapFromModel2() } else emptyList(),
    paymentMethods = this.paymentMethods?.map { it.mapFromModel3() },
    isFavorited = this.isFavorited,
    isPromoted = this.isPromoted,
    hasValidCoupon = this.hasValidCoupon,
)

fun Store.mapFromDomain4() = StoreDto(
    id = this.id,
    name = this.name,
    nameEn = this.nameEn,
    nameAr = this.nameAr,
    logo = this.logo,
    cover = this.cover,
    description = this.description,
    descriptionEn = this.descriptionEn,
    descriptionAr = this.descriptionAr,
    rating = this.rating,
    ratingCount = this.ratingCount,
    views = this.views,
    isOnline = this.isOnline,
    isInStore = this.isInStore,
    whatsappLink = this.whatsappLink,
    instagramLink = this.instagramLink,
    websiteUrl = this.websiteUrl,
    deeplink = this.deeplink,
    screenName = this.screenName,
    isTop = this.isTop,
    isRecommended = this.isRecommended,
    isRecentlyAdded = this.isRecentlyAdded,
    isTrending = this.isTrending,
    hasDeals = this.hasDeals,
    supportsInstallments = this.supportsInstallments,
    branches = this.branches?.map { it.mapFromDomain() },
    categories = this.categories.map { it.mapFromDomain2() },
    paymentMethods = this.paymentMethods?.map { it.mapFromDomain3() },
    isFavorited = this.isFavorited,
    isPromoted = this.isPromoted,
    hasValidCoupon = this.hasValidCoupon,
)


//Stores
fun StoresResponseDto.mapFromModel5() = Stores(
    count = this.count,
    next = this.next,
    previous = this.previous,
    results = this.results.map { it.mapFromModel4() },
)


fun Stores.mapFromDomain5() = StoresResponseDto(
    count = this.count,
    next = this.next,
    previous = this.previous,
    results = this.results.map { it.mapFromDomain4() },
)


fun StoresFilterRequestDto.mapFromModel6() = StoresFilter(
    isTop = this.isTop,
    isRecommended = this.isRecommended,
    isRecentlyAdded = this.isRecentlyAdded,
    isTrending = this.isTrending,
    isOffers = this.isOffers,
)

fun StoresFilter.mapFromDomain6() = StoresFilterRequestDto(
    isTop = this.isTop,
    isRecommended = this.isRecommended,
    isRecentlyAdded = this.isRecentlyAdded,
    isTrending = this.isTrending,
    isOffers = this.isOffers,
)


//Map List


fun List<StoreDto>.mapListFromModel(): List<Store> =
    this.map { it.mapFromModel4() }

fun List<Store>.mapListFromDomain(): List<StoreDto> =
    this.map { it.mapFromDomain4() }


fun AddAndUpdateStoreRequestDto.mapFromModel7() = AddAndUpdateStoreRequest(
    isInStore = isInStore,
    screenName = screenName,
    isOnline = isOnline,
    categories = categories,
    nameEn = nameEn,
    instagramLink = instagramLink,
    localDeliveryDays = localDeliveryDays,
    intlDeliveryDays = intlDeliveryDays,
    deeplink = deeplink,
    descriptionEn = descriptionEn,
    descriptionAr = descriptionAr,
    nameAr = nameAr,
    whatsappLink = whatsappLink,
    logo = logo,
    cover = cover,
    id = id,
)

fun AddAndUpdateStoreRequest.mapFromDomain7() = AddAndUpdateStoreRequestDto(
    isInStore = isInStore,
    screenName = screenName,
    isOnline = isOnline,
    categories = categories,
    nameEn = nameEn,
    instagramLink = instagramLink,
    localDeliveryDays = localDeliveryDays,
    intlDeliveryDays = intlDeliveryDays,
    deeplink = deeplink,
    descriptionEn = descriptionEn,
    descriptionAr = descriptionAr,
    nameAr = nameAr,
    whatsappLink = whatsappLink,
    logo = logo,
    cover = cover,
    id = id,
)

fun AddAndUpdateProductRequestDto.mapFromModel8() = AddAndUpdateProductRequest(
    descriptionAr = descriptionAr,
    category = category,
    price = price,
    store = store,
    discountPercent = discountPercent,
    originalPrice = originalPrice,
    nameEn = nameEn,
    isFeatured = isFeatured,
    descriptionEn = descriptionEn,
    nameAr = nameAr,
    logo = logo,
    id = id
)

fun AddAndUpdateProductRequest.mapFromDomain8() = AddAndUpdateProductRequestDto(
    descriptionAr = descriptionAr,
    category = category,
    price = price,
    store = store,
    discountPercent = discountPercent,
    originalPrice = originalPrice,
    nameEn = nameEn,
    isFeatured = isFeatured,
    descriptionEn = descriptionEn,
    nameAr = nameAr,
    logo = logo,
    id = id
)


// Store Branch Request

fun BranchDto.mapFromModel9() = Branch(
    isOpen = isOpen,
    latitude = latitude,
    longitude = longitude,
    openHours = openHours,
    address = address,
    id = id
)

fun Branch.mapFromDomain9() = BranchDto(
    isOpen = isOpen,
    latitude = latitude,
    longitude = longitude,
    openHours = openHours,
    address = address,
    id = id
)




// Product Response

fun ProductResponseDto.mapFromModel12() = Product(
    id = id,
    category = category,
    storeName = storeName,
    nameEn = nameEn,
    description = description,
    isFeatured = isFeatured,
    createdAt = createdAt,
    descriptionEn = descriptionEn,
    url = url,
    price = price,
    image = image ?:"",
    nameAr = nameAr,
    descriptionAr = descriptionAr,
    discountPercent = discountPercent,
    originalPrice = originalPrice?:"",
    store = store ?:0,
    name = name
)


// Products Response (Pagination)

fun ProductsResponseDto.mapFromModel13() = ProductsResponse(
    previous = previous,
    results = results.map { it.mapFromModel12() },
    count = count,
    next = next
)












