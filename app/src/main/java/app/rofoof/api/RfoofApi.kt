package app.rofoof.api

import app.rofoof.core.generic.dto.ResponseDto
import app.rofoof.features.auth.data.request.LoginRequestDto
import app.rofoof.features.auth.data.response.UserResponseDto

import retrofit2.http.*

interface RfoofApi {



    @POST("auth/jwt/create/")
    suspend fun login(
        @Body model: LoginRequestDto
    ): ResponseDto<UserResponseDto>





//    //Auth
//    @POST("auth/firebase/")
//    suspend fun login(
//        @Body request: LoginRequest
//    ): ResponseDto<LoginResponse>
//
//    @POST("auth/refresh/")
//    suspend fun refreshToken(
//        @Body request: RefreshRequest
//    ): ResponseDto<RefreshResponse>
//
//    @PATCH("auth/me/")
//    suspend fun updateProfile(
//        @Body request: UpdateProfileRequest
//    ): ResponseDto<UpdateUserResponse>
//
//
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
//        @Body request: RefreshRequest
//    ): ResponseDto<String>
//
//
//
//    //Refere
//    @GET("referrals/my-code/")
//    suspend fun getMyCode(): ResponseDto<ReferResponseDto>
//
//    @POST("referrals/apply/")
//    suspend fun applyCode(
//        @Body request: ApplyCodeRequest
//    ): ResponseDto<String>
//
//
//
//    //Search
//    @GET("search/")
//    suspend fun search(
//        @Query("q") query: String? = null
//    ): ResponseDto<SearchResponseDto>
//
//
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
