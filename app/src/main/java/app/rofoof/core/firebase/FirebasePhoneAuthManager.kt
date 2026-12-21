package app.rofoof.core.firebase


import android.app.Activity
import android.util.Log
import com.google.firebase.FirebaseException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthException
import com.google.firebase.auth.PhoneAuthOptions
import com.google.firebase.auth.PhoneAuthProvider
import app.rofoof.core.app.AppPreferences
import java.util.concurrent.TimeUnit

class FirebasePhoneAuthManager(
    private val auth: FirebaseAuth = FirebaseAuth.getInstance()
) {
    private var verificationId: String? = null

    fun sendOtp(
        activity: Activity,
        phoneNumber: String,
        onCodeSent: () -> Unit,
        onAutoVerified: (String) -> Unit,
        onError: (String) -> Unit
    ) {
        val callbacks =
            object : PhoneAuthProvider.OnVerificationStateChangedCallbacks() {

                override fun onVerificationCompleted(
                    credential: com.google.firebase.auth.PhoneAuthCredential
                ) {
                    Log.d("PhoneAuth", "onVerificationCompleted")
                    // Firebase verified the phone automatically.
                    signInWithCredential(
                        credential = credential,
                        onSuccess = onAutoVerified,
                        onError = onError
                    )
                }

                override fun onVerificationFailed(e: FirebaseException) {
                    Log.e("PhoneAuth", "Phone verification failed", e)

                    if (e is FirebaseAuthException) {
                        Log.e("PhoneAuth", "Error code: ${e.errorCode}")
                    }

                    val errorMessage = when {
                        e.message?.contains(
                            "SMS unable to be sent until this region enabled",
                            ignoreCase = true
                        ) == true -> {
                            "إرسال رسائل التحقق غير متاح حاليًا لهذه المنطقة."
                        }

                        e is FirebaseAuthException &&
                                e.errorCode == "ERROR_INVALID_PHONE_NUMBER" -> {
                            "رقم الهاتف غير صحيح، تأكد من إدخال الرقم بكود الدولة."
                        }

                        e is FirebaseAuthException &&
                                e.errorCode == "ERROR_TOO_MANY_REQUESTS" -> {
                            "تم إجراء محاولات كثيرة. حاول مرة أخرى لاحقًا."
                        }

                        else -> {
                            e.localizedMessage
                                ?: "حدث خطأ أثناء إرسال كود التحقق. حاول مرة أخرى."
                        }
                    }

                    onError(errorMessage)
                }

                override fun onCodeSent(
                    id: String,
                    token: PhoneAuthProvider.ForceResendingToken
                ) {
                    Log.d("PhoneAuth", "onCodeSent: verificationId received")

                    verificationId = id
                    onCodeSent()
                }
            }

        val options = PhoneAuthOptions.newBuilder(auth)
            .setPhoneNumber(phoneNumber)
            .setTimeout(60L, TimeUnit.SECONDS)
            .setActivity(activity)
            .setCallbacks(callbacks)
            .build()

        AppPreferences.storeCurrentPhone(phoneNumber)

        PhoneAuthProvider.verifyPhoneNumber(options)
    }

    fun verifyOtp(
        code: String,
        onSuccess: (String) -> Unit,
        onError: (String) -> Unit
    ) {
        val id = verificationId

        if (id == null) {
            onError("Please request the verification code first")
            return
        }

        val credential = PhoneAuthProvider.getCredential(id, code)

        signInWithCredential(
            credential = credential,
            onSuccess = onSuccess,
            onError = onError
        )
    }

    private fun signInWithCredential(
        credential: com.google.firebase.auth.PhoneAuthCredential,
        onSuccess: (String) -> Unit,
        onError: (String) -> Unit
    ) {
        auth.signInWithCredential(credential)
            .addOnSuccessListener { result ->
                val user = result.user

                if (user == null) {
                    onError("Firebase user not found")
                    return@addOnSuccessListener
                }

                user.getIdToken(true)
                    .addOnSuccessListener { tokenResult ->
                        val idToken = tokenResult.token

                        if (idToken.isNullOrBlank()) {
                            onError("Firebase ID token is empty")
                        } else {
                            onSuccess(idToken)
                            AppPreferences.storeFireBaseToken(idToken)
                        }
                    }
                    .addOnFailureListener { exception ->
                        onError(
                            exception.localizedMessage
                                ?: "Failed to get Firebase ID token"
                        )
                    }
            }
            .addOnFailureListener { exception ->
                onError(
                    exception.localizedMessage
                        ?: "OTP verification failed"
                )
            }
    }
}


object FirebasePhoneAuthSession {
    val authManager = FirebasePhoneAuthManager()
}