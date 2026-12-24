package app.rofoof.features.home.domain.model

import app.rofoof.features.search.domain.model.Event
import app.rofoof.features.categories.domain.model.Category
import app.rofoof.features.stores.domain.model.Store

sealed interface HomeSection {
    data class Banners(
        val title: String, val style: String, val data: List<Banner>
    ) : HomeSection

    data class Categories(
        val title: String, val style: String, val data: List<Category>
    ) : HomeSection

    data class TopStores(
        val title: String, val style: String, val data: List<Store>
    ) : HomeSection

    data class Recommended(
        val title: String, val style: String, val data: List<Store>
    ) : HomeSection

    data class RecentlyAdded(
        val title: String, val style: String, val data: List<Store>
    ) : HomeSection

    data class Events(
        val title: String, val style: String, val data: List<Event>
    ) : HomeSection

    data class GreatOffers(
        val title: String, val style: String, val data: List<Offer>
    ) : HomeSection

    data class Promotions(
        val title: String, val style: String, val data: List<Banner>
    ) : HomeSection
}