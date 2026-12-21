package app.rofoof.di

import android.util.Log
import app.rofoof.api.RfoofApi
import app.rofoof.core.app.AppPreferences
import app.rofoof.core.app.Constants
import app.rofoof.core.app.GlobalAppState
import app.rofoof.features.auth.data.request.RefreshRequestDto
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.Response
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Inject
import javax.inject.Named
import javax.inject.Singleton
import javax.inject.Provider
import kotlin.jvm.java
import kotlin.math.log

@Module
@InstallIn(SingletonComponent::class)
object RetrofitModule {

    @Provides
    @Singleton
    @Named("AppClient")
    fun provideAppClient(
        authInterceptor: AuthInterceptor
    ): OkHttpClient {
        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

        val languageInterceptor = Interceptor { chain ->
            val request = chain.request()
                .newBuilder()
                .header(
                    "Accept-Language",
                    AppPreferences.getLocale()
                )
                .build()

            chain.proceed(request)
        }

        return OkHttpClient.Builder()
            .addInterceptor(authInterceptor)
            .addInterceptor(languageInterceptor)
            .addInterceptor(logging)
            .connectTimeout(60, TimeUnit.SECONDS)
            .readTimeout(60, TimeUnit.SECONDS)
            .writeTimeout(60, TimeUnit.SECONDS)
            .build()
    }

    // Client منفصل تمامًا لطلب Refresh Token
    // لا يحتوي على AuthInterceptor
    @Provides
    @Singleton
    @Named("RefreshClient")
    fun provideRefreshClient(): OkHttpClient {
        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

        val languageInterceptor = Interceptor { chain ->
            val request = chain.request()
                .newBuilder()
                .header(
                    "Accept-Language",
                    AppPreferences.getLocale()
                )
                .build()

            chain.proceed(request)
        }

        return OkHttpClient.Builder()
            .addInterceptor(languageInterceptor)
            .addInterceptor(logging)
            .connectTimeout(60, TimeUnit.SECONDS)
            .readTimeout(60, TimeUnit.SECONDS)
            .writeTimeout(60, TimeUnit.SECONDS)
            .build()
    }

    @Provides
    @Singleton
    @Named("App")
    fun provideAppRetrofit(
        @Named("AppClient") client: OkHttpClient
    ): Retrofit {
        return Retrofit.Builder()
            .baseUrl(Constants.API_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .client(client)
            .build()
    }

    @Provides
    @Singleton
    @Named("Refresh")
    fun provideRefreshRetrofit(
        @Named("RefreshClient") client: OkHttpClient
    ): Retrofit {
        return Retrofit.Builder()
            .baseUrl(Constants.API_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .client(client)
            .build()
    }

    @Provides
    @Singleton
    fun provideRfoofApi(
        @Named("App") retrofit: Retrofit
    ): RfoofApi {
        return retrofit.create(RfoofApi::class.java)
    }

    @Provides
    @Singleton
    @Named("RefreshApi")
    fun provideRefreshApi(
        @Named("Refresh") retrofit: Retrofit
    ): RfoofApi {
        return retrofit.create(RfoofApi::class.java)
    }
}

class AuthInterceptor @Inject constructor(
    @Named("RefreshApi")
    private val refreshApiProvider: Provider<RfoofApi>
) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val originalRequest = chain.request()
        val path = originalRequest.url.encodedPath


        if (path.endsWith("/auth/refresh/")) {
            return chain.proceed(originalRequest)
        }


        val authorizedRequest = originalRequest.newBuilder()
            .apply {
                header(
                    "Accept-Language",
                    AppPreferences.getLocale()
                )
            }
            .build()

        val response = chain.proceed(authorizedRequest)

//        if ( AppPreferences.getCurrentUser() == null) GlobalAppState.setForcedLogout(true)
        if (
            response.code != 401 ||
            AppPreferences.getCurrentUser() == null
        ) {
            return response
        }

        synchronized(this) {
            val latestAccessToken = AppPreferences.getAccessToken()
            val tokenUsed = authorizedRequest.header("Authorization")

            if (
                !tokenUsed.isNullOrBlank() &&
                latestAccessToken.isNotBlank() &&
                latestAccessToken != tokenUsed
            )
            {
                response.close()

                val retryRequest = authorizedRequest.newBuilder()
                    .header("Authorization", latestAccessToken)
                    .build()

                return chain.proceed(retryRequest)
            }

            val refreshToken = AppPreferences.getRefreshToken()

            Log.e("TAG", "intercept: refreshToken= $refreshToken ", )
            if (refreshToken.isBlank()) {
                GlobalAppState.setForcedLogout(true)
                return response
            }

            val newAccessToken = try {
                runBlocking {
                    Log.d("REFRESH_DEBUG", "Starting refresh request")

                    val refreshResponse =
                        refreshApiProvider.get().refreshToken(
                            RefreshRequestDto(refreshToken)
                        )

                    val data = refreshResponse.data
                        ?: throw IllegalStateException(
                            "Refresh response data is null"
                        )

                    AppPreferences.storeAccessToken(data.accessToken)
                    AppPreferences.storeRefreshToken(data.refreshToken ?:"")

                    Log.d("REFRESH_DEBUG", "Refresh succeeded")
                    data.accessToken
                }
            } catch (e: Exception) {
                Log.e("REFRESH_DEBUG", "Refresh failed", e)
                null
            }

            if (newAccessToken.isNullOrBlank()) {
                GlobalAppState.setForcedLogout(true)
                return response
            }

            response.close()

            GlobalAppState.reset()

            val retryRequest = authorizedRequest.newBuilder()
                .header("Authorization", "Bearer $newAccessToken")
                .build()

            // إعادة الطلب مرة واحدة بالتوكن الجديد.
            return chain.proceed(retryRequest)
        }
    }
}




