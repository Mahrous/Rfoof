package app.rofoof.features.auth.data.mapper

import app.rofoof.features.auth.data.request.ApplyCodeRequestDto
import app.rofoof.features.auth.data.request.LoginRequestDto
import app.rofoof.features.auth.data.request.RefreshRequestDto
import app.rofoof.features.profile.data.request.UpdateProfileRequestDto
import app.rofoof.features.auth.data.response.LoginResponseDto
import app.rofoof.features.auth.data.response.RefreshResponseDto
import app.rofoof.features.profile.data.response.UpdateProfileResponseDto
import app.rofoof.features.auth.data.response.UserResponseDto
import app.rofoof.features.auth.domain.model.ApplyCodeRequest
import app.rofoof.features.auth.domain.model.LoginRequest
import app.rofoof.features.auth.domain.model.LoginResponse
import app.rofoof.features.auth.domain.model.RefreshRequest
import app.rofoof.features.auth.domain.model.RefreshResponse
import app.rofoof.features.profile.domain.model.UpdateProfileRequest
import app.rofoof.features.profile.domain.model.UpdateProfileResponse
import app.rofoof.features.auth.domain.model.User

fun LoginRequestDto.mapFromModel() = LoginRequest(
    idToken = this.idToken

)

fun LoginRequest.mapFromDomain() = LoginRequestDto(
    idToken = this.idToken
)


// region User
fun UserResponseDto.mapFromModel() = User(
    firebaseUid = this.firebaseUid,
    customerType = this.customerType,
    hasReviewedApp = this.hasReviewedApp,
    isGuest = this.isGuest,
    id = this.id,
    phoneNumber = this.phoneNumber,
    fullName = this.fullName,
    email = this.email,
    avatar = this.avatar,
    language = this.language,
    notificationsEnabled = this.notificationsEnabled,
    dateJoined = this.dateJoined,
)

fun User.mapFromDomain() = UserResponseDto(
    firebaseUid = this.firebaseUid,
    customerType = this.customerType,
    hasReviewedApp = this.hasReviewedApp,
    isGuest = this.isGuest,
    id = this.id,
    phoneNumber = this.phoneNumber,
    fullName = this.fullName,
    email = this.email,
    avatar = this.avatar,
    language = this.language,
    notificationsEnabled = this.notificationsEnabled,
    dateJoined = this.dateJoined,
)


fun ApplyCodeRequestDto.mapFromModel2() = ApplyCodeRequest(
    code = this.code

)

fun ApplyCodeRequest.mapFromDomain2() = ApplyCodeRequestDto(
    code = this.code
)

fun RefreshRequestDto.mapFromModel3() = RefreshRequest(
    refresh = this.refresh

)

fun RefreshRequest.mapFromDomain3() = RefreshRequestDto(
    refresh = this.refresh
)


fun UpdateProfileRequestDto.mapFromModel4() = UpdateProfileRequest(
    fullName = this.fullName,
    email = this.email,
    language = this.language,
    notificationsEnabled = this.notificationsEnabled

)

fun UpdateProfileRequest.mapFromDomain4() = UpdateProfileRequestDto(
    fullName = this.fullName,
    email = this.email,
    language = this.language,
    notificationsEnabled = this.notificationsEnabled
)

fun LoginResponseDto.mapFromModel5() = LoginResponse(
    accessToken = this.accessToken,
    refreshToken = this.refreshToken,
    user = this.user.mapFromModel(),
    isNewUser = this.isNewUser

)

fun LoginResponse.mapFromDomain5() = LoginResponseDto(
    accessToken = this.accessToken,
    refreshToken = this.refreshToken,
    user = this.user.mapFromDomain(),
    isNewUser = this.isNewUser
)


fun RefreshResponseDto.mapFromModel6() = RefreshResponse(
    accessToken = this.accessToken,
    refreshToken = this.refreshToken,


    )

fun RefreshResponse.mapFromDomain6() = RefreshResponseDto(
    accessToken = this.accessToken,
    refreshToken = this.refreshToken,

    )


fun UpdateProfileResponseDto.mapFromModel6() = UpdateProfileResponse(
    user = this.user.mapFromModel(),


    )

fun UpdateProfileResponse.mapFromDomain6() = UpdateProfileResponseDto(
    user = this.user.mapFromDomain(),
)






