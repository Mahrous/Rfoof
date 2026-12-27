package app.rofoof.features.stores.data.mapper

import app.rofoof.features.categories.data.mapper.mapFromDomain2
import app.rofoof.features.categories.data.mapper.mapFromModel2
import app.rofoof.features.stores.data.request.CreateStoreRequestDto
import app.rofoof.features.stores.data.request.StoresFilterRequestDto
import app.rofoof.features.stores.data.response.BranchDto
import app.rofoof.features.stores.data.response.PaymentMethodDto
import app.rofoof.features.stores.data.response.StoreDto
import app.rofoof.features.stores.data.response.StoresResponseDto
import app.rofoof.features.stores.domain.model.Branch
import app.rofoof.features.stores.domain.model.CreateStoreRequest
import app.rofoof.features.stores.domain.model.PaymentMethod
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


fun CreateStoreRequestDto.mapFromModel7() = CreateStoreRequest(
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

fun CreateStoreRequest.mapFromDomain7() = CreateStoreRequestDto(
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
