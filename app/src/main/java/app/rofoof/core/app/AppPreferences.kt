package app.rofoof.core.app


import android.util.Log
import app.rofoof.core.theme.AppTheme
import app.rofoof.features.auth.domain.model.User
import io.paperdb.Paper
import java.util.*


object AppPreferences {


    const val ACCESS_TOKEN = "AccessToken"
    fun storeAccessToken(token: String) {
        Paper.book().write(ACCESS_TOKEN, token)
    }

    fun getAccessToken(): String {
        val token = Paper.book().read(ACCESS_TOKEN, "")
        return "Bearer $token"
    }


//    const val APP_INFO = "AppInfo"
//    fun storeAppInfo(appInfo: AppInfo) {
//        Paper.book().write(APP_INFO, appInfo)
//    }
//
//    fun getAppInfo(): AppInfo? {
//        return Paper.book().read(APP_INFO, null)
//    }


    const val IS_NOTIFICATIONS_ENABLED = "IsNotificationsEnabled"
    fun storeIsNotificationsEnabled(enabled: Boolean) {
        Paper.book().write(IS_NOTIFICATIONS_ENABLED, enabled)
    }

    fun getIsNotificationsEnabled(): Boolean {
        return Paper.book().read(IS_NOTIFICATIONS_ENABLED, false)!!
    }


    const val REFRESH_TOKEN = "RefreshToken"
    fun storeRefreshToken(token: String) {
        Paper.book().write(REFRESH_TOKEN, token)
    }

    fun getRefreshToken(): String {
        val token = Paper.book().read(REFRESH_TOKEN, "")
        return "$token"
    }

    const val FIREBASE_TOKEN = "FirebaseToken"
    fun storeFireBaseToken(token: String) {
        Paper.book().write(FIREBASE_TOKEN, token)
    }

    fun getFireBaseToken(): String {
        val token = Paper.book().read(FIREBASE_TOKEN, "")
        return "$token"
    }

    const val FCM_TOKEN = "FCMToken"
    fun storeCurrentFCMToken(token: String) {
        Paper.book().write(FCM_TOKEN, token)
    }

    fun getCurrentFCMToken(): String {
        val token = Paper.book().read(FCM_TOKEN, "")
        return "$token"
    }


//User region

    const val CURRENT_PHONE = "CurrentPhone"
    fun storeCurrentPhone(phoneNumber: String) {
        Log.e("TAG", "storeCurrentPhone: $phoneNumber")
        Paper.book().write(CURRENT_PHONE, phoneNumber)
    }


    fun getCurrentPhone(): String? {
        return Paper.book().read(CURRENT_PHONE, null)
    }


    const val CURRENT_USER = "CurrentUser"
    const val REMEMBER_ME = "RememberMe"

    fun storeCurrentUser(user: User, isRememberMe: Boolean) {
        Paper.book().write(CURRENT_USER, user)
        Paper.book().write(REMEMBER_ME, isRememberMe)
    }

    fun getCurrentUser(): User? {
        return Paper.book().read(CURRENT_USER, null)
    }

    fun getRememberMe(): Boolean {
        Log.e("TAG", "getRememberMe: ${Paper.book().read(REMEMBER_ME, false)!!} ")
        return Paper.book().read(REMEMBER_ME, false)!!
    }


//endregion

    //region Country
//key
    private const val CURRENT_COUNTRY = "CurrentCountry"
    fun storeCurrentCountry(country: String) {
        Paper.book().write(CURRENT_COUNTRY, country)
    }

    fun getCurrentCountry(): String {
        return Paper.book().read(CURRENT_COUNTRY, "")!!
    }

    fun getCountryCode(): String {
        return when (getCurrentCountry()) {

            "Saudi Arabia" -> {
                "+966"
            }

            "السعودية" -> {
                "+966"
            }

            "UAE" -> {
                "+971"
            }

            "الامارات" -> {
                "+971"
            }

            "Egypt" -> {
                "+20"
            }

            "مصر" -> {
                "+20"
            }

            else -> {
                "+20"
            }
        }

    }

//endregion


//endregion

//endregion

    //region LanguageConfig
//key
    const val APP_LANG = "AppLang"

    fun setLocale(lang: String) {
        Paper.book().write(APP_LANG, lang)
    }

    fun getLocale(): String {
        return when (Paper.book().read(APP_LANG, Constants.DEFAULT_SYSTEM_LOCALE_LANG)!!) {
            Constants.DEFAULT_SYSTEM_LOCALE_LANG -> {
                Locale.getDefault().language
            }

            Constants.ARABIC_LOCALE_LANG -> {
                Constants.ARABIC_LOCALE_LANG
            }

            Constants.ENGLISH_LOCALE_LANG -> {
                Constants.ENGLISH_LOCALE_LANG
            }

            else -> {
                Constants.ENGLISH_LOCALE_LANG
            }
        }
    }


    fun getSelectedLanguage(): String {
        return Paper.book().read(APP_LANG, Constants.DEFAULT_SYSTEM_LOCALE_LANG)!!
    }

//endregion

//region Theme

    const val APP_THEME = "AppTheme"

    fun setTheme(theme: AppTheme) {
        Paper.book().write(APP_THEME, theme)
    }

    fun getTheme(): AppTheme {
        return Paper.book().read(APP_THEME, AppTheme.Light)!!
    }



//endregion
//----------------------------------------------------------------------------------------


    fun logout() { // use when logout
        Paper.book().delete(CURRENT_USER)
        Paper.book().delete(REMEMBER_ME)
        Paper.book().delete(ACCESS_TOKEN)
        Paper.book().delete(REFRESH_TOKEN)
        Paper.book().delete(FIREBASE_TOKEN)
        Paper.book().delete(CURRENT_PHONE)

    }




}