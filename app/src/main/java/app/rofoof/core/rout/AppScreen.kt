package app.rofoof.core.rout

sealed class AppScreen(val route: String) {
   

    //Auth
    object SplashScreen : AppScreen(ConstantAppScreenName.SPLASH_SCREEN)
    object OnBoardingScreen : AppScreen(ConstantAppScreenName.ON_BOARDING_SCREEN)
    object CompleteInfoScreen : AppScreen(ConstantAppScreenName.COMPLETE_INFO_SCREEN)
    object VerificationScreen : AppScreen(ConstantAppScreenName.VERIFICATION_SCREEN)

    //Categories
    object CategoriesScreen : AppScreen(ConstantAppScreenName.CATEGORIES_SCREEN)

    //Home
    object HomeScreen : AppScreen(ConstantAppScreenName.HOME_SCREEN)






    //Products
    object AddedProductsScreen : AppScreen(ConstantAppScreenName.PRODUCTS_SCREEN)


    //Profile
    object ProfileScreen : AppScreen(ConstantAppScreenName.PROFILE_SCREEN)
    object PersonalInfoScreen : AppScreen(ConstantAppScreenName.PERSONAL_INFO_SCREEN)
    object NotificationsScreen : AppScreen( ConstantAppScreenName.NOTIFICATIONS_SCREEN)
    object AboutScreen : AppScreen( ConstantAppScreenName.ABOUT_SCREEN)
    object SupportScreen : AppScreen( ConstantAppScreenName.SUPPORT_SCREEN)
    object TermsScreen : AppScreen( ConstantAppScreenName.TERMS_SCREEN)
    object RecentViewedScreen : AppScreen( ConstantAppScreenName.RECENT_VIEWED_SCREEN)



    //Search
    object SearchScreen : AppScreen(ConstantAppScreenName.SEARCH_SCREEN)


    //Stores //Shops
    object RegisteredShopScreen : AppScreen(ConstantAppScreenName.REGISTERED_SHOP_SCREEN)
    object AddAndUpdateShopScreen : AppScreen(ConstantAppScreenName.ADD_SHOP_SCREEN)
    object AddAndUpdateProductScreen : AppScreen(ConstantAppScreenName.ADD_PRODUCT_SCREEN)
    object StoresScreen : AppScreen(ConstantAppScreenName.STORES_SCREEN)
    object StoreDetailsScreen : AppScreen(ConstantAppScreenName.STORE_DETAILS_SCREEN)
    object ShopDetailsScreen : AppScreen(ConstantAppScreenName.SHOP_DETAILS_SCREEN)
    object StoresByCategoryScreen : AppScreen(ConstantAppScreenName.STORES_BY_CATEGORY_SCREEN)
    object PromotionScreen : AppScreen(ConstantAppScreenName.PROMOTION_SCREEN)
    object BranchesScreen : AppScreen(ConstantAppScreenName.BRANCHES_SCREEN)



}


object ConstantAppScreenName {
    const val HOME_SCREEN = "home_screen"
    const val COMPLETE_INFO_SCREEN = "complete_info_screen"
    const val STORES_SCREEN = "stores_screen"
    const val VERIFICATION_SCREEN = "verification_screen"
    const val ABOUT_SCREEN = "about_screen"
    const val ON_BOARDING_SCREEN = "on_boarding_screen"
    const val SPLASH_SCREEN = "splash_screen"
    const val CATEGORIES_SCREEN = "categories_screen"
    const val PRODUCTS_SCREEN = "products_screen"
    const val REFER_SCREEN = "refer_screen"
    const val SUPPORT_SCREEN = "support_screen"
    const val PROFILE_SCREEN = "profile_screen"
    const val NOTIFICATIONS_SCREEN = "notifications_screen"
    const val SEARCH_SCREEN = "search_screen"
    const val STORE_DETAILS_SCREEN = "store_details_screen"
    const val REGISTERED_SHOP_SCREEN = "registered_shop_screen"
    const val PERSONAL_INFO_SCREEN = "personal_info_screen"
    const val TERMS_SCREEN = "terms_screen"
    const val ADD_SHOP_SCREEN = "add_shop_screen"
    const val RECENT_VIEWED_SCREEN = "recent_viewed_screen"
    const val STORES_BY_CATEGORY_SCREEN = "stores_by_category_screen"
    const val SHOP_DETAILS_SCREEN = "shop_details_screen"
    const val PROMOTION_SCREEN = "promotion_screen"
    const val BRANCHES_SCREEN = "branches_screen"
    const val ADD_PRODUCT_SCREEN = "add_product_screen"



}



