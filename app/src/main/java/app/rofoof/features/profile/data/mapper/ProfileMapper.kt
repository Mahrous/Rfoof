package app.rofoof.features.profile.data.mapper

import app.rofoof.features.profile.data.response.AboutResponseDto
import app.rofoof.features.profile.data.response.RecentlyViewDto
import app.rofoof.features.profile.data.response.RecentlyViewResponseDto
import app.rofoof.features.profile.data.response.SupportResponseDto
import app.rofoof.features.profile.domain.model.About
import app.rofoof.features.profile.domain.model.RecentlyView
import app.rofoof.features.profile.domain.model.RecentlyViews
import app.rofoof.features.profile.domain.model.Support
import app.rofoof.features.stores.data.mapper.mapFromModel4


fun AboutResponseDto.mapFromModel() = About(
    content = this.content ?: "",
    contentEn = this.contentEn ?: "",
    contentAr = this.contentAr ?: "",
    versionLabel = this.versionLabel ?: "",
    buildInfo = this.buildInfo ?: "",
    copyrightText = this.copyrightText ?: "",
    updatedAt = this.updatedAt ?: "",
)

fun About.mapFromDomain() = AboutResponseDto(
    content = this.content,
    contentEn = this.contentEn,
    contentAr = this.contentAr,
    versionLabel = this.versionLabel,
    buildInfo = this.buildInfo,
    copyrightText = this.copyrightText,
    updatedAt = this.updatedAt,
)


fun SupportResponseDto.mapFromModel2() = Support(
    whatsappNumber = this.whatsappNumber,
    instagramHandle = this.instagramHandle,
    chatUrl = this.chatUrl,
    phoneNumber = this.phoneNumber,
    email = this.email,
    updatedAt = this.updatedAt,
)

fun Support.mapFromDomain2() = SupportResponseDto(
    whatsappNumber = this.whatsappNumber,
    instagramHandle = this.instagramHandle,
    chatUrl = this.chatUrl,
    phoneNumber = this.phoneNumber,
    email = this.email,
    updatedAt = this.updatedAt,
)



fun RecentlyViewDto.mapToModel() = RecentlyView(
    id = id,
    store = store.mapFromModel4(),
    viewedAt = viewedAt,
)

fun RecentlyViewResponseDto.mapToModel() = RecentlyViews(
    count = count,
    next = next,
    previous = previous,
    results = results.orEmpty().map { it.mapToModel() },
)