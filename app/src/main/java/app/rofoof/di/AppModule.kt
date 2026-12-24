package app.rofoof.di
import app.rofoof.api.RfoofApi

import app.rofoof.core.network.CheckInternet
import app.rofoof.features.auth.data.data_source.AuthRemoteDataSource
import app.rofoof.features.auth.data.data_source.AuthRemoteDataSourceImpl
import app.rofoof.features.auth.data.repository.AuthRepositoryImpl
import app.rofoof.features.auth.domain.repository.AuthRepository
import app.rofoof.features.categories.data.data_source.CategoryRemoteDataSource
import app.rofoof.features.categories.data.data_source.CategoryRemoteDataSourceImpl
import app.rofoof.features.categories.data.repository.CategoryRepositoryImpl
import app.rofoof.features.categories.domain.repository.CategoryRepository
import app.rofoof.features.stores.data.data_source.StoresRemoteDataSource
import app.rofoof.features.stores.data.data_source.StoresRemoteDataSourceImpl
import app.rofoof.features.stores.data.repository.StoresRepositoryImpl
import app.rofoof.features.stores.domain.repository.StoresRepository
import app.rofoof.features.home.data.data_source.HomeRemoteDataSource
import app.rofoof.features.home.data.data_source.HomeRemoteDataSourceImpl
import app.rofoof.features.home.data.mapper.HomeMapper
import app.rofoof.features.home.data.repository.HomeRepositoryImpl
import app.rofoof.features.home.domain.repository.HomeRepository
import app.rofoof.features.notification.data.data_source.NotificationRemoteDataSource
import app.rofoof.features.notification.data.data_source.NotificationRemoteDataSourceImpl
import app.rofoof.features.notification.data.repository.NotificationRepositoryImpl
import app.rofoof.features.notification.domain.repository.NotificationRepository
import app.rofoof.features.profile.data.data_source.ProfileRemoteDataSource
import app.rofoof.features.profile.data.data_source.ProfileRemoteDataSourceImpl
import app.rofoof.features.profile.data.repository.ProfileRepositoryImpl
import app.rofoof.features.profile.domain.repository.ProfileRepository
import app.rofoof.features.search.data.data_source.SearchRemoteDataSource
import app.rofoof.features.search.data.data_source.SearchRemoteDataSourceImpl
import app.rofoof.features.search.data.repository.SearchRepositoryImpl
import app.rofoof.features.search.domain.repository.SearchRepository
import com.google.gson.Gson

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
        api: RfoofApi,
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
        api: RfoofApi,
    ): HomeRemoteDataSource {
        return HomeRemoteDataSourceImpl(api)
    }

    @Singleton
    @Provides
    fun providesHomeRepository(
        homeRemoteDataSource: HomeRemoteDataSource,
        checkInternet: CheckInternet,
        homeMapper: HomeMapper
    ): HomeRepository {
        return HomeRepositoryImpl(
            homeRemoteDataSource,
            checkInternet,
            homeMapper
        )
    }

    @Singleton
    @Provides
    fun providesGson(): Gson {
        return Gson()
    }

}



@Module
@InstallIn(SingletonComponent::class)
object StoresModule {
    @Singleton
    @Provides
    fun providesStoresRemoteDataSource(
        api: RfoofApi,
    ): StoresRemoteDataSource {
        return StoresRemoteDataSourceImpl(api)
    }

    @Singleton
    @Provides
    fun providesStoresRepository(
        storesRemoteDataSource: StoresRemoteDataSource,
        checkInternet: CheckInternet
    ): StoresRepository {
        return StoresRepositoryImpl(storesRemoteDataSource, checkInternet)
    }


}



@Module
@InstallIn(SingletonComponent::class)
object SearchModule {
    @Singleton
    @Provides
    fun providesSearchRemoteDataSource(
        api: RfoofApi,
    ): SearchRemoteDataSource {
        return SearchRemoteDataSourceImpl(api)
    }

    @Singleton
    @Provides
    fun providesSearchRepository(
        searchRemoteDataSource: SearchRemoteDataSource,
        checkInternet: CheckInternet
    ): SearchRepository {
        return SearchRepositoryImpl(searchRemoteDataSource, checkInternet)
    }


}



@Module
@InstallIn(SingletonComponent::class)
object ProfileModule {
    @Singleton
    @Provides
    fun providesProfileRemoteDataSource(
        api: RfoofApi,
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







@Module
@InstallIn(SingletonComponent::class)
object NotificationShopModule {
    @Singleton
    @Provides
    fun providesNotificationRemoteDataSource(
        api: RfoofApi,
    ): NotificationRemoteDataSource {
        return NotificationRemoteDataSourceImpl(api)
    }

    @Singleton
    @Provides
    fun providesNotificationRepository(
        notificationRemoteDataSource: NotificationRemoteDataSource,
        checkInternet: CheckInternet
    ): NotificationRepository {
        return NotificationRepositoryImpl(notificationRemoteDataSource, checkInternet)
    }

}


@Module
@InstallIn(SingletonComponent::class)
object CategoryModule {
    @Singleton
    @Provides
    fun providesCategoryRemoteDataSource(
        api: RfoofApi,
    ): CategoryRemoteDataSource
    {
        return CategoryRemoteDataSourceImpl(api)
    }

    @Singleton
    @Provides
    fun providesCategoryRepository(
        categoryRemoteDataSource: CategoryRemoteDataSource,
        checkInternet: CheckInternet
    ): CategoryRepository {
        return CategoryRepositoryImpl(categoryRemoteDataSource, checkInternet)
    }


}

