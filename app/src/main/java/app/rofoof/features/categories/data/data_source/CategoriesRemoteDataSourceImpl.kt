package app.rofoof.features.categories.data.data_source



import app.rofoof.api.DemoAppApi
import javax.inject.Inject

class CategoriesRemoteDataSourceImpl @Inject constructor(
    private val api: DemoAppApi
) : CategoriesRemoteDataSource {


}