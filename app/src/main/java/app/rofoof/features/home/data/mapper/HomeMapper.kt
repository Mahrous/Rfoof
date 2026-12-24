
package app.rofoof.features.home.data.mapper

import app.rofoof.core.generic.dto.ResponseDto
import app.rofoof.features.home.data.response.BannerDto
import app.rofoof.features.home.data.response.HomeSectionDto
import app.rofoof.features.home.data.response.OfferDto
import app.rofoof.features.home.domain.model.Banner
import app.rofoof.features.home.domain.model.HomeSection
import app.rofoof.features.home.domain.model.Offer
import app.rofoof.features.search.data.response.EventDto
import app.rofoof.features.search.domain.model.Event
import app.rofoof.features.stores.data.mapper.mapFromDomain
import app.rofoof.features.stores.data.mapper.mapFromDomain3
import app.rofoof.features.stores.data.mapper.mapFromModel
import app.rofoof.features.stores.data.mapper.mapFromModel3
import app.rofoof.features.categories.data.response.CategoryDto
import app.rofoof.features.stores.data.response.StoreDto
import app.rofoof.features.categories.domain.model.Category
import app.rofoof.features.stores.domain.model.Store
import com.google.gson.Gson
import com.google.gson.JsonElement
import jakarta.inject.Inject

// Banner

fun BannerDto.mapFromModel1() = Banner(
    id = id,
    title = title,
    titleEn = titleEn,
    titleAr = titleAr,
    subtitle = subtitle,
    subtitleEn = subtitleEn,
    subtitleAr = subtitleAr,
    image = image,
    cover = cover,
    ctaText = ctaText,
    ctaTextEn = ctaTextEn,
    ctaTextAr = ctaTextAr,
    ctaUrl = ctaUrl,
    deeplink = deeplink,
    placement = placement,
    displayOrder = displayOrder,
    isActive = isActive,
    showInCategory = showInCategory,
    createdAt = createdAt,
    updatedAt = updatedAt,
)

fun Banner.mapFromDomain1() = BannerDto(
    id = id,
    title = title,
    titleEn = titleEn,
    titleAr = titleAr,
    subtitle = subtitle,
    subtitleEn = subtitleEn,
    subtitleAr = subtitleAr,
    image = image,
    cover = cover,
    ctaText = ctaText,
    ctaTextEn = ctaTextEn,
    ctaTextAr = ctaTextAr,
    ctaUrl = ctaUrl,
    deeplink = deeplink,
    placement = placement,
    displayOrder = displayOrder,
    isActive = isActive,
    showInCategory = showInCategory,
    createdAt = createdAt,
    updatedAt = updatedAt,
)

// Category

fun CategoryDto.mapFromModel2() = Category(
    id = id,
    name = name,
    nameEn = nameEn,
    nameAr = nameAr,
    icon = icon,
)

fun Category.mapFromDomain2() = CategoryDto(
    id = id,
    name = name,
    nameEn = nameEn.orEmpty(),
    nameAr = nameAr.orEmpty(),
    icon = icon.orEmpty(),
)

// Event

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

// Offer

fun OfferDto.mapFromModel4() = Offer(
    id = id,
    store = store,
    storeName = storeName,
    category = category,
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
    isFeatured = isFeatured,
    createdAt = createdAt,
)

fun Offer.mapFromDomain4() = OfferDto(
    id = id,
    store = store,
    storeName = storeName,
    category = category,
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
    isFeatured = isFeatured,
    createdAt = createdAt,
)

// Store

fun StoreDto.mapFromModel5() = Store(
    id = id,
    name = name,
    nameEn = nameEn,
    nameAr = nameAr,
    logo = logo,
    cover = cover,
    description = description,
    descriptionEn = descriptionEn,
    descriptionAr = descriptionAr,
    rating = rating,
    ratingCount = ratingCount,
    views = views,
    isOnline = isOnline,
    isInStore = isInStore,
    whatsappLink = whatsappLink,
    instagramLink = instagramLink,
    websiteUrl = websiteUrl,
    deeplink = deeplink,
    screenName = screenName,
    isTop = isTop,
    isRecommended = isRecommended,
    isRecentlyAdded = isRecentlyAdded,
    isTrending = isTrending,
    hasDeals = hasDeals,
    supportsInstallments = supportsInstallments,
    categories = categories.map { it.mapFromModel2() },
    paymentMethods = paymentMethods?.map { it.mapFromModel3() },
    branches = branches?.map { it.mapFromModel() },
    isFavorited = isFavorited,
    isPromoted = isPromoted,
    hasValidCoupon = hasValidCoupon,
)

fun Store.mapFromDomain5() = StoreDto(
    id = id,
    name = name,
    nameEn = nameEn,
    nameAr = nameAr,
    logo = logo,
    cover = cover,
    description = description,
    descriptionEn = descriptionEn,
    descriptionAr = descriptionAr,
    rating = rating,
    ratingCount = ratingCount,
    views = views,
    isOnline = isOnline,
    isInStore = isInStore,
    whatsappLink = whatsappLink,
    instagramLink = instagramLink,
    websiteUrl = websiteUrl,
    deeplink = deeplink,
    screenName = screenName,
    isTop = isTop,
    isRecommended = isRecommended,
    isRecentlyAdded = isRecentlyAdded,
    isTrending = isTrending,
    hasDeals = hasDeals,
    supportsInstallments = supportsInstallments,
    categories = categories.map { it.mapFromDomain2() },
    paymentMethods = paymentMethods?.map { it.mapFromDomain3() },
    branches = branches?.map { it.mapFromDomain() },
    isFavorited = isFavorited,
    isPromoted = isPromoted,
    hasValidCoupon = hasValidCoupon,
)

// Home Section Mapper

class HomeSectionMapper @Inject constructor(private val gson: Gson) {

    private companion object {
        const val TAG = "HomeSectionMapper"
    }

    private fun <T> parseList(
        data: JsonElement?,
        type: Class<Array<T>>
    ): List<T> {
        return try {
            if (data == null || data.isJsonNull || !data.isJsonArray) {
                emptyList()
            } else {
                gson.fromJson(data, type)
                    ?.filterNotNull()
                    ?: emptyList()
            }
        } catch (e: Exception) {
            android.util.Log.e(
                TAG,
                "Failed to parse section data: $data",
                e
            )
            emptyList()
        }
    }

    fun map(section: HomeSectionDto): HomeSection? {
        return when (section.type) {

            "banner" -> HomeSection.Banners(
                title = section.title,
                style = section.style,
                data = parseList(
                    section.data,
                    Array<BannerDto>::class.java
                ).map { it.mapFromModel1() }
            )

            "categories" -> HomeSection.Categories(
                title = section.title,
                style = section.style,
                data = parseList(
                    section.data,
                    Array<CategoryDto>::class.java
                ).map { it.mapFromModel2() }
            )

            "top_stores" -> HomeSection.TopStores(
                title = section.title,
                style = section.style,
                data = parseList(
                    section.data,
                    Array<StoreDto>::class.java
                ).map { it.mapFromModel5() }
            )

            "recommended" -> HomeSection.Recommended(
                title = section.title,
                style = section.style,
                data = parseList(
                    section.data,
                    Array<StoreDto>::class.java
                ).map { it.mapFromModel5() }
            )

            "recently_added" -> HomeSection.RecentlyAdded(
                title = section.title,
                style = section.style,
                data = parseList(
                    section.data,
                    Array<StoreDto>::class.java
                ).map { it.mapFromModel5() }
            )

            "events" -> HomeSection.Events(
                title = section.title,
                style = section.style,
                data = parseList(
                    section.data,
                    Array<EventDto>::class.java
                ).map { it.mapFromModel3() }
            )

            "great_offers" -> HomeSection.GreatOffers(
                title = section.title,
                style = section.style,
                data = parseList(
                    section.data,
                    Array<OfferDto>::class.java
                ).map { it.mapFromModel4() }
            )

            "promotions" -> HomeSection.Promotions(
                title = section.title,
                style = section.style,
                data = parseList(
                    section.data,
                    Array<BannerDto>::class.java
                ).map { it.mapFromModel1() }
            )

            else -> null
        }
    }
}


// Home Mapper
class HomeMapper @Inject constructor(
    private val homeSectionMapper: HomeSectionMapper
)
{

    fun map(response: ResponseDto<List<HomeSectionDto>>): List<HomeSection> {
        return response.data?.mapNotNull {
            homeSectionMapper.map(it)
        } ?: emptyList()
    }
}