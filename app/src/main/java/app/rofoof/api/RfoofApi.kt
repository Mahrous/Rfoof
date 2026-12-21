package app.rofoof.api

import app.rofoof.core.generic.dto.ResponseDto
import app.rofoof.features.auth.data.request.LoginRequestDto
import app.rofoof.features.auth.data.request.RefreshRequestDto
import app.rofoof.features.profile.data.request.UpdateProfileRequestDto
import app.rofoof.features.auth.data.response.LoginResponseDto
import app.rofoof.features.auth.data.response.RefreshResponseDto
import app.rofoof.features.profile.data.response.UpdateProfileResponseDto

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





//    //Home
//    @GET("home/")
//    suspend fun getHome(): HomeResponseDto
//
//    @GET("home/guest/")
//    suspend fun getGuestHome(): HomeResponseDto
//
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
//    //Profile
//    @POST("auth/logout/")
//    suspend fun logOut(
//        @Body model: RefreshRequest
//    ): ResponseDto<String>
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
//    @GET("search/")
//    suspend fun search(
//        @Query("q") query: String? = null
//    ): ResponseDto<SearchResponseDto>
//
//
//    //Stores
//    @GET("stores/")
//    suspend fun getStores(
//        @Query("is_top") isTop: Boolean? = null,
//        @Query("is_recommended") isRecommended: Boolean? = null,
//        @Query("is_recently_added") isRecentlyAdded: Boolean? = null,
//        @Query("is_trending") isTrending: Boolean? = null,
//        @Query("has_deals") isOffers: Boolean? = null
//    ): ResponseDto<StoresResponseDto>
//
//    @GET("categories/{id}/stores/")
//    suspend fun getStoresWithCategory(
//        @Path("id") id: String
//    ): ResponseDto<StoresResponseDto>
//
//    @GET("stores/{id}/")
//    suspend fun getStoreDetails(
//        @Path("id") id: String
//    ): ResponseDto<StoreDto>
//
//    @GET("stores/mine/")
//    suspend fun getRegisteredStores(): ResponseDto<List<StoreDto>>


}
