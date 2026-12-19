package app.rofoof.features.stores.data.data_source



import app.rofoof.api.RfoofApi
import javax.inject.Inject

class CategoriesRemoteDataSourceImpl @Inject constructor(
    private val api: RfoofApi
) : CategoriesRemoteDataSource {


}