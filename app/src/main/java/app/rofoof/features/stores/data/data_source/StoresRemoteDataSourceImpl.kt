package app.rofoof.features.stores.data.data_source


import app.rofoof.api.RfoofApi
import app.rofoof.core.functions.toPart
import app.rofoof.core.generic.dto.ResponseDto
import app.rofoof.features.stores.data.request.AddAndUpdateBranchRequestDto
import app.rofoof.features.stores.data.request.AddAndUpdateProductRequestDto
import app.rofoof.features.stores.data.request.AddAndUpdateStoreRequestDto
import app.rofoof.features.stores.data.request.AddFavoriteRequestDto
import app.rofoof.features.stores.data.request.StoresFilterRequestDto
import app.rofoof.features.stores.data.response.BranchesResponseDto
import app.rofoof.features.stores.data.response.ProductResponseDto
import app.rofoof.features.stores.data.response.ProductsResponseDto
import app.rofoof.features.stores.data.response.StoreDto
import app.rofoof.features.stores.data.response.StoresResponseDto
import javax.inject.Inject

class StoresRemoteDataSourceImpl @Inject constructor(
    private val api: RfoofApi
) : StoresRemoteDataSource {
    override suspend fun getStores(
        token: String, model: StoresFilterRequestDto
    ): ResponseDto<StoresResponseDto> {
        return api.getStores(
            token = token,
            isTop = model.isTop,
            isRecommended = model.isRecommended,
            isOffers = model.isOffers,
            isTrending = model.isTrending,
            isRecentlyAdded = model.isRecentlyAdded,
        )
    }

    override suspend fun getStoresWithCategory(
        token: String, id: String
    ): ResponseDto<StoresResponseDto> {
        return api.getStoresWithCategory(token = token, id = id)
    }

    override suspend fun getStoreDetails(
        token: String, id: String
    ): ResponseDto<StoreDto> {
        return api.getStoreDetails(token = token, id = id)
    }

    override suspend fun getRegisteredStores(token: String): ResponseDto<List<StoreDto>> {
        return api.getRegisteredStores(token = token)
    }

    override suspend fun createStore(
        token: String,
        model: AddAndUpdateStoreRequestDto
    ): ResponseDto<Unit> {
        return api.createStore(
            token = token,
            isInStore = model.isInStore.toString().toPart(),
            screenName = model.screenName.toPart(),
            isOnline = model.isOnline.toString().toPart(),
            categories = model.categories.map { it.toString().toPart() }.toTypedArray(),
            nameEn = model.nameEn.toPart(),
            instagramLink = model.instagramLink.toPart(),
            localDeliveryDays = model.localDeliveryDays.toString().toPart(),
            intlDeliveryDays = model.intlDeliveryDays.toString().toPart(),
            deeplink = model.deeplink.toPart(),
            descriptionEn = model.descriptionEn.toPart(),
            descriptionAr = model.descriptionAr.toPart(),
            nameAr = model.nameAr.toPart(),
            whatsappLink = model.whatsappLink.toPart(),
            logo = model.logo,
            cover = model.cover
        )
    }

    override suspend fun updateStore(
        token: String,
        model: AddAndUpdateStoreRequestDto
    ): ResponseDto<Unit> {
        return api.updateStore(
            token = token,
            id = model.id ?: "",
            isInStore = model.isInStore.toString().toPart(),
            screenName = model.screenName.toPart(),
            isOnline = model.isOnline.toString().toPart(),
            categories = model.categories.map { it.toString().toPart() }.toTypedArray(),
            nameEn = model.nameEn.toPart(),
            instagramLink = model.instagramLink.toPart(),
            localDeliveryDays = model.localDeliveryDays.toString().toPart(),
            intlDeliveryDays = model.intlDeliveryDays.toString().toPart(),
            deeplink = model.deeplink.toPart(),
            descriptionEn = model.descriptionEn.toPart(),
            descriptionAr = model.descriptionAr.toPart(),
            nameAr = model.nameAr.toPart(),
            whatsappLink = model.whatsappLink.toPart(),
            logo = model.logo,
            cover = model.cover
        )
    }


    override suspend fun addProduct(
        token: String,
        model: AddAndUpdateProductRequestDto
    ): ResponseDto<Unit> {

        return api.addProduct(
            token = token,
            descriptionAr = model.descriptionAr.toPart(),
            category = model.category.toString().toPart(),
            price = model.price.toPart(),
            store = model.store.toString().toPart(),
            discountPercent = model.discountPercent.toPart(),
            originalPrice = model.originalPrice.toPart(),
            nameEn = model.nameEn.toPart(),
            isFeatured = model.isFeatured.toString().toPart(),
            descriptionEn = model.descriptionEn.toPart(),
            nameAr = model.nameAr.toPart(),
            image = model.logo
        )
    }

    override suspend fun updateProduct(
        token: String,
        model: AddAndUpdateProductRequestDto
    ): ResponseDto<Unit> {
       return api.updateProduct(
            token = token,
            id = model.id ?: "",
            descriptionAr = model.descriptionAr.toPart(),
            category = model.category.toString().toPart(),
            price = model.price.toPart(),
            store = model.store.toString().toPart(),
            discountPercent = model.discountPercent.toPart(),
            originalPrice = model.originalPrice.toPart(),
            nameEn = model.nameEn.toPart(),
            isFeatured = model.isFeatured.toString().toPart(),
            descriptionEn = model.descriptionEn.toPart(),
            nameAr = model.nameAr.toPart(),
            image = model.logo
        )
    }

    override suspend fun getProducts(
        token: String,
        storeId: String
    ): ResponseDto<List<ProductResponseDto>> {
        return api.getProducts(token = token)
    }

    override suspend fun getProduct(
        token: String,
        id: String
    ): ResponseDto<ProductResponseDto> {
        return api.getProduct(token = token, id = id)
    }

    override suspend fun deleteProduct(
        token: String,
        id: String
    ): ResponseDto<Unit> {
        return api.deleteProduct(token = token, id = id)
    }
    override suspend fun deleteStore(
        token: String,
        id: String
    ): ResponseDto<Unit> {
        return api.deleteStore(token = token, id = id)
    }

    override suspend fun addFavorite(
        token: String,
        model: AddFavoriteRequestDto
    ): ResponseDto<Unit> {
        return api.addFavorite(token = token, model = model)
    }

//    override suspend fun updateBranch(
//        token: String,
//        storeId: Int,
//        branchId: Int,
//        request: AddAndUpdateBranchRequestDto
//    ): ResponseDto<Unit> {
//        return api.updateBranch(
//            token = token,
//            storeId = storeId,
//            branchId = branchId,
//            request = request
//        )
//    }
//
//    override suspend fun addBranch(
//        token: String,
//        storeId: Int,
//        request: AddAndUpdateBranchRequestDto
//    ): ResponseDto<Unit> {
//        return api.addBranch(
//            token = token,
//            storeId = storeId,
//            request = request
//        )
//    }
//
//    override suspend fun getBranches(
//        token: String,
//        storeId: Int
//    ): ResponseDto<BranchesResponseDto> {
//        return api.getBranches(token = token, storeId = storeId)
//    }


}