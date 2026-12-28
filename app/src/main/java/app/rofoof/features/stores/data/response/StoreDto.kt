package app.rofoof.features.stores.data.response

import app.rofoof.features.categories.data.response.CategoryDto
import com.google.gson.annotations.SerializedName
import com.squareup.moshi.JsonClass

data class StoreDto(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String? = null,
    @SerializedName("name_en") val nameEn: String? = null,
    @SerializedName("name_ar") val nameAr: String? = null,
    @SerializedName("logo") val logo: String? = null,
    @SerializedName("cover") val cover: String? = null,
    @SerializedName("description") val description: String? = null,
    @SerializedName("description_en") val descriptionEn: String? = null,
    @SerializedName("description_ar") val descriptionAr: String? = null,
    @SerializedName("rating") val rating: String? = null,
    @SerializedName("rating_count") val ratingCount: Int? = null,
    @SerializedName("views") val views: Int? = null,
    @SerializedName("is_online") val isOnline: Boolean? = null,
    @SerializedName("is_in_store") val isInStore: Boolean? = null,
    @SerializedName("whatsapp_link") val whatsappLink: String? = null,
    @SerializedName("instagram_link") val instagramLink: String? = null,
    @SerializedName("website_url") val websiteUrl: String? = null,
    @SerializedName("deeplink") val deeplink: String? = null,
    @SerializedName("screen_name") val screenName: String? = null,
    @SerializedName("is_top") val isTop: Boolean? = null,
    @SerializedName("is_recommended") val isRecommended: Boolean? = null,
    @SerializedName("is_recently_added") val isRecentlyAdded: Boolean? = null,
    @SerializedName("is_trending") val isTrending: Boolean? = null,
    @SerializedName("has_deals") val hasDeals: Boolean? = null,
    @SerializedName("supports_installments") val supportsInstallments: Boolean? = null,
    @SerializedName("categories") val categories: List<CategoryDto> = emptyList(),
    @SerializedName("payment_methods") val paymentMethods: List<PaymentMethodDto>? = emptyList(),
    @SerializedName("branches") val branches: List<BranchDto>? = emptyList(),
    @SerializedName("is_favorited") val isFavorited: Boolean? = null,
    @SerializedName("is_promoted") val isPromoted: Boolean? = null,
    @SerializedName("has_valid_coupon") val hasValidCoupon: Boolean? = null,
)
