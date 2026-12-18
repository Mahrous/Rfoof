package app.rofoof.di
import app.rofoof.api.DemoAppApi

import app.rofoof.core.network.CheckInternet
import app.rofoof.features.auth.data.data_source.AuthRemoteDataSource
import app.rofoof.features.auth.data.data_source.AuthRemoteDataSourceImpl
import app.rofoof.features.auth.data.repository.AuthRepositoryImpl
import app.rofoof.features.auth.domain.repository.AuthRepository
import app.rofoof.features.categories.data.data_source.CategoriesRemoteDataSource
import app.rofoof.features.categories.data.data_source.CategoriesRemoteDataSourceImpl
import app.rofoof.features.categories.data.repository.CategoriesRepositoryImpl
import app.rofoof.features.categories.domain.repository.CategoriesRepository
import app.rofoof.features.home.data.data_source.HomeRemoteDataSource
import app.rofoof.features.home.data.data_source.HomeRemoteDataSourceImpl
import app.rofoof.features.home.data.repository.HomeRepositoryImpl
import app.rofoof.features.home.domain.repository.HomeRepository
import app.rofoof.features.profile.data.data_source.ProfileRemoteDataSource
import app.rofoof.features.profile.data.data_source.ProfileRemoteDataSourceImpl
import app.rofoof.features.profile.data.repository.ProfileRepositoryImpl
import app.rofoof.features.profile.domain.repository.ProfileRepository
import app.rofoof.features.rx_upload.data.data_source.RxUploadRemoteDataSource
import app.rofoof.features.rx_upload.data.data_source.RxUploadRemoteDataSourceImpl
import app.rofoof.features.rx_upload.data.repository.RxUploadRepositoryImpl
import app.rofoof.features.rx_upload.domain.repository.RxUploadRepository

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AuthModule {
    @Singleton
    @Provides
    fun providesAuthRemoteDataSource(
        api: DemoAppApi,
    ): AuthRemoteDataSource {
        return AuthRemoteDataSourceImpl(api)
    }

    @Singleton
    @Provides
    fun providesAuthRepository(
        authRemoteDataSource: AuthRemoteDataSource,
        checkInternet: CheckInternet
    ): AuthRepository {
        return AuthRepositoryImpl(authRemoteDataSource, checkInternet)
    }


}






@Module
@InstallIn(SingletonComponent::class)
object HomeModule {
    @Singleton
    @Provides
    fun providesHomeRemoteDataSource(
        api: DemoAppApi,
    ): HomeRemoteDataSource {
        return HomeRemoteDataSourceImpl(api)
    }

    @Singleton
    @Provides
    fun providesHomeRepository(
        homeRemoteDataSource: HomeRemoteDataSource,
        checkInternet: CheckInternet
    ): HomeRepository {
        return HomeRepositoryImpl(homeRemoteDataSource, checkInternet)
    }


}



@Module
@InstallIn(SingletonComponent::class)
object CategoriesModule {
    @Singleton
    @Provides
    fun providesCategoriesRemoteDataSource(
        api: DemoAppApi,
    ): CategoriesRemoteDataSource {
        return CategoriesRemoteDataSourceImpl(api)
    }

    @Singleton
    @Provides
    fun providesCategoriesRepository(
        categoriesRemoteDataSource: CategoriesRemoteDataSource,
        checkInternet: CheckInternet
    ): CategoriesRepository {
        return CategoriesRepositoryImpl(categoriesRemoteDataSource, checkInternet)
    }


}



@Module
@InstallIn(SingletonComponent::class)
object RxUploadModule {
    @Singleton
    @Provides
    fun providesRxUploadRemoteDataSource(
        api: DemoAppApi,
    ): RxUploadRemoteDataSource {
        return RxUploadRemoteDataSourceImpl(api)
    }

    @Singleton
    @Provides
    fun providesRxUploadRepository(
        rxUploadRemoteDataSource: RxUploadRemoteDataSource,
        checkInternet: CheckInternet
    ): RxUploadRepository {
        return RxUploadRepositoryImpl(rxUploadRemoteDataSource, checkInternet)
    }


}



@Module
@InstallIn(SingletonComponent::class)
object ProfileModule {
    @Singleton
    @Provides
    fun providesProfileRemoteDataSource(
        api: DemoAppApi,
    ): ProfileRemoteDataSource {
        return ProfileRemoteDataSourceImpl(api)
    }

    @Singleton
    @Provides
    fun providesProfileRepository(
        profileRemoteDataSource: ProfileRemoteDataSource,
        checkInternet: CheckInternet
    ): ProfileRepository {
        return ProfileRepositoryImpl(profileRemoteDataSource, checkInternet)
    }


}










