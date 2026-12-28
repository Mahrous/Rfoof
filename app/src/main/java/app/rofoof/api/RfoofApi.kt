package app.rofoof.api

import app.rofoof.core.generic.dto.ResponseDto
import app.rofoof.features.auth.data.request.LoginRequestDto
import app.rofoof.features.auth.data.request.RefreshRequestDto
import app.rofoof.features.profile.data.request.UpdateProfileRequestDto
import app.rofoof.features.auth.data.response.LoginResponseDto
import app.rofoof.features.auth.data.response.RefreshResponseDto
import app.rofoof.features.categories.data.response.CategoriesResponseDto
import app.rofoof.features.home.data.response.HomeSectionDto
import app.rofoof.features.notification.data.request.RegisterDeviceRequestDto
import app.rofoof.features.notification.data.response.NotificationsResponseDto
import app.rofoof.features.profile.data.response.AboutResponseDto
import app.rofoof.features.profile.data.response.RecentlyViewResponseDto
import app.rofoof.features.profile.data.response.SupportResponseDto
import app.rofoof.features.profile.data.response.UnreadNotificationCountResponseDTO
import app.rofoof.features.profile.data.response.UpdateProfileResponseDto
import app.rofoof.features.search.data.response.SearchResponseDto
import app.rofoof.features.stores.data.request.AddAndUpdateBranchRequestDto
import app.rofoof.features.stores.data.request.AddFavoriteRequestDto
import app.rofoof.features.stores.data.response.BranchesResponseDto
import app.rofoof.features.stores.data.response.ProductResponseDto
import app.rofoof.features.stores.data.response.ProductsResponseDto
import app.rofoof.features.stores.data.response.StoreDto
import app.rofoof.features.stores.data.response.StoresResponseDto
import okhttp3.MultipartBody
import okhttp3.RequestBody

import retrofit2.http.*

interface RfoofApi {


    //Auth
    @POST("auth/firebase/")
    suspend fun login(
        @Body model: LoginRequestDto
    ): ResponseDto<LoginResponseDto>

    @POST("auth/refresh/")
    suspend fun refreshToken(
        @Body model: RefreshRequestDto
    ): ResponseDto<RefreshResponseDto>

    @PATCH("auth/me/")
    suspend fun updateProfile(
        @Header("Authorization") token: String,
        @Body model: UpdateProfileRequestDto
    ): ResponseDto<UpdateProfileResponseDto>

    //Profile
    @POST("auth/logout/")
    suspend fun logOut(
        @Header("Authorization") token: String,
        @Body model: RefreshRequestDto
    ): ResponseDto<Unit>


    @GET("about/")
    suspend fun aboutApp(
    ): ResponseDto<AboutResponseDto>

    @GET("support/")
    suspend fun support(
    ): ResponseDto<SupportResponseDto>

    @GET("terms/")
    suspend fun termsAndConditions(
    ): ResponseDto<AboutResponseDto>

    @DELETE("auth/me/")
    suspend fun deleteProfile(
        @Header("Authorization") token: String,
    ): ResponseDto<Unit>

    @GET("recently-viewed/")
    suspend fun getRecentViewedStores(
        @Header("Authorization") token: String,
    ): ResponseDto<RecentlyViewResponseDto>


//    @POST("recently-viewed/")
//    suspend fun addStoreToRecentViewed(
//        @Header("Authorization") token: String,
//        @Body model : GetRecentViewedStoresDto
//    ): ResponseDto<StoresResponseDto>
//


    ////Notifications
    @GET("notifications/")
    suspend fun getNotifications(
        @Header("Authorization") token: String,
    ): ResponseDto<NotificationsResponseDto>

    @GET("notifications/unread-count/")
    suspend fun getUnreadNotifications(
        @Header("Authorization") token: String,
    ): ResponseDto<UnreadNotificationCountResponseDTO>

    @POST("notifications/read-all/")
    suspend fun markAllNotificationsAsRead(
        @Header("Authorization") token: String,
    ): ResponseDto<Unit>

    @POST("notifications/{id}/read/")
    suspend fun markNotificationAsRead(
        @Header("Authorization") token: String,
        @Path("id") id: Int,
    ): ResponseDto<Unit>

    @POST("notifications/devices/")
    suspend fun registerDeviceForNotifications(
        @Header("Authorization") token: String,
        @Body model: RegisterDeviceRequestDto,
    ): ResponseDto<Unit>

    @DELETE("notifications/devices/")
    suspend fun unregisterDeviceForNotifications(
        @Header("Authorization") token: String,
    ): ResponseDto<Unit>


    //Stores
    @GET("stores/")
    suspend fun getStores(
        @Header("Authorization") token: String,
        @Query("is_top") isTop: Boolean? = null,
        @Query("is_recommended") isRecommended: Boolean? = null,
        @Query("is_recently_added") isRecentlyAdded: Boolean? = null,
        @Query("is_trending") isTrending: Boolean? = null,
        @Query("has_deals") isOffers: Boolean? = null
    ): ResponseDto<StoresResponseDto>

    @GET("stores/{id}/")
    suspend fun getStoreDetails(
        @Header("Authorization") token: String,
        @Path("id") id: String
    ): ResponseDto<StoreDto>

    @GET("stores/mine/")
    suspend fun getRegisteredStores(
        @Header("Authorization") token: String
    ): ResponseDto<List<StoreDto>>


    @GET("categories/{id}/stores/")
    suspend fun getStoresWithCategory(
        @Header("Authorization") token: String,
        @Path("id") id: String
    ): ResponseDto<StoresResponseDto>

    @GET("categories/")
    suspend fun getCategories(): ResponseDto<CategoriesResponseDto>

    @Multipart
    @POST("stores/")
    suspend fun createStore(
        @Header("Authorization") token: String,
        @Part("is_in_store") isInStore: RequestBody,
        @Part("screen_name") screenName: RequestBody,
        @Part("is_online") isOnline: RequestBody,
        @Part("categories") categories: Array<RequestBody>,
        @Part("name_en") nameEn: RequestBody,
        @Part("instagram_link") instagramLink: RequestBody,
        @Part("local_delivery_days") localDeliveryDays: RequestBody,
        @Part("intl_delivery_days") intlDeliveryDays: RequestBody,
        @Part("deeplink") deeplink: RequestBody,
        @Part("description_en") descriptionEn: RequestBody,
        @Part("description_ar") descriptionAr: RequestBody,
        @Part("name_ar") nameAr: RequestBody,
        @Part("whatsapp_link") whatsappLink: RequestBody,
        @Part logo: MultipartBody.Part?,
        @Part cover: MultipartBody.Part?
    ): ResponseDto<Unit>


    @Multipart
    @PATCH("stores/{id}")
    suspend fun updateStore(
        @Header("Authorization") token: String,
        @Path("id") id: String,
        @Part("is_in_store") isInStore: RequestBody,
        @Part("screen_name") screenName: RequestBody,
        @Part("is_online") isOnline: RequestBody,
        @Part("categories") categories: Array<RequestBody>,
        @Part("name_en") nameEn: RequestBody,
        @Part("instagram_link") instagramLink: RequestBody,
        @Part("local_delivery_days") localDeliveryDays: RequestBody,
        @Part("intl_delivery_days") intlDeliveryDays: RequestBody,
        @Part("deeplink") deeplink: RequestBody,
        @Part("description_en") descriptionEn: RequestBody,
        @Part("description_ar") descriptionAr: RequestBody,
        @Part("name_ar") nameAr: RequestBody,
        @Part("whatsapp_link") whatsappLink: RequestBody,
        @Part logo: MultipartBody.Part?,
        @Part cover: MultipartBody.Part?
    ): ResponseDto<Unit>


    @DELETE("stores/{id}/")
    suspend fun deleteStore(
        @Header("Authorization") token: String,
        @Path("id") id: String
    ): ResponseDto<Unit>



    @Multipart
    @POST("products/")
    suspend fun addProduct(
        @Header("Authorization") token: String,
        @Part("description_ar") descriptionAr: RequestBody,
        @Part("category") category: RequestBody,
        @Part("price") price: RequestBody,
        @Part("store") store: RequestBody,
        @Part("discount_percent") discountPercent: RequestBody,
        @Part("original_price") originalPrice: RequestBody,
        @Part("name_en") nameEn: RequestBody,
        @Part("is_featured") isFeatured: RequestBody,
        @Part("description_en") descriptionEn: RequestBody,
        @Part("name_ar") nameAr: RequestBody,
        @Part image: MultipartBody.Part?
    ): ResponseDto<Unit>


    @POST("favorites/")
    suspend fun addFavorite(
        @Header("Authorization") token: String,
        @Body model: AddFavoriteRequestDto
    ): ResponseDto<Unit>


    @Multipart
    @POST("products/{id}/")
    suspend fun updateProduct(
        @Header("Authorization") token: String,
        @Path("id") id: String,
        @Part("description_ar") descriptionAr: RequestBody,
        @Part("category") category: RequestBody,
        @Part("price") price: RequestBody,
        @Part("store") store: RequestBody,
        @Part("discount_percent") discountPercent: RequestBody,
        @Part("original_price") originalPrice: RequestBody,
        @Part("name_en") nameEn: RequestBody,
        @Part("is_featured") isFeatured: RequestBody,
        @Part("description_en") descriptionEn: RequestBody,
        @Part("name_ar") nameAr: RequestBody,
        @Part image: MultipartBody.Part?
    ): ResponseDto<Unit>


    @GET("products/mine/")
    suspend fun getProducts(
        @Header("Authorization") token: String,
    ): ResponseDto<List<ProductResponseDto>>


    @GET("products/{id}/")
    suspend fun getProduct(
        @Header("Authorization") token: String,
        @Path("id") id: String
    ): ResponseDto<ProductResponseDto>


    @DELETE("products/{id}/")
    suspend fun deleteProduct(
        @Header("Authorization") token: String,
        @Path("id") id: String
    ): ResponseDto<Unit>

//
    @PUT("stores/{storeId}/branches/{branchId}/")
    suspend fun updateBranch(
        @Header("Authorization") token: String,
        @Path("storeId") storeId: Int,
        @Path("branchId") branchId: Int,
        @Body request: AddAndUpdateBranchRequestDto
    ): ResponseDto<Unit>


 @POST("stores/{storeId}/branches/")
    suspend fun addBranch(
        @Header("Authorization") token: String,
        @Path("storeId") storeId: Int,
        @Body request: AddAndUpdateBranchRequestDto
    ): ResponseDto<Unit>



 @GET("stores/{storeId}/branches/")
    suspend fun getBranches(
     @Header("Authorization") token: String,
     @Path("storeId") storeId: Int,
    ): ResponseDto<BranchesResponseDto>






    //Search
    @GET("search/")
    suspend fun search(
        @Query("q") query: String? = null
    ): ResponseDto<SearchResponseDto>


    @GET("home/")
    suspend fun getHome(
        @Header("Authorization") token: String,
    ): ResponseDto<List<HomeSectionDto>>


}
