package app.rofoof.api

import app.rofoof.core.generic.dto.ResponseDto
import app.rofoof.features.auth.data.request.LoginRequestDto
import app.rofoof.features.auth.data.request.RefreshRequestDto
import app.rofoof.features.profile.data.request.UpdateProfileRequestDto
import app.rofoof.features.auth.data.response.LoginResponseDto
import app.rofoof.features.auth.data.response.RefreshResponseDto
import app.rofoof.features.notification.data.request.RegisterDeviceRequestDto
import app.rofoof.features.notification.data.response.NotificationsResponseDto
import app.rofoof.features.profile.data.response.AboutResponseDto
import app.rofoof.features.profile.data.response.RecentlyViewResponseDto
import app.rofoof.features.profile.data.response.SupportResponseDto
import app.rofoof.features.profile.data.response.UnreadNotificationCountResponseDTO
import app.rofoof.features.profile.data.response.UpdateProfileResponseDto
import app.rofoof.features.search.data.response.SearchResponseDto
import app.rofoof.features.stores.data.response.StoreDto
import app.rofoof.features.stores.data.response.StoresResponseDto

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

    @GET("categories/{id}/stores/")
    suspend fun getStoresWithCategory(
        @Header("Authorization") token: String,
        @Path("id") id: String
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






//    @GET("categories/")
//    suspend fun getCategories(): ResponseDto<PaginationResponse<List<Category>>>
//
//
//    //Product
//    @GET("products/{id}/")
//    suspend fun getProduct(
//        @Path("id") id: String
//    ): ResponseDto<ProductResponseDto>
//
//

//
//
//    //Refere
//    @GET("referrals/my-code/")
//    suspend fun getMyCode(): ResponseDto<ReferResponseDto>
//
//    @POST("referrals/apply/")
//    suspend fun applyCode(
//        @Body model: ApplyCodeRequest
//    ): ResponseDto<String>
//
//
//    //Search
    @GET("search/")
    suspend fun search(
        @Query("q") query: String? = null
    ): ResponseDto<SearchResponseDto>






}
