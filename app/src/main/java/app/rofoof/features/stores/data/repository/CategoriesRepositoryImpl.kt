package app.rofoof.features.stores.data.repository

import app.rofoof.core.network.CheckInternet
import app.rofoof.features.stores.data.data_source.CategoriesRemoteDataSource
import app.rofoof.features.stores.domain.repository.CategoriesRepository

import javax.inject.Inject

class CategoriesRepositoryImpl @Inject constructor(
    private val categoriesRemoteDataSource: CategoriesRemoteDataSource,
    private val checkInternet: CheckInternet,
) : CategoriesRepository {


}
