package app.rofoof.core.firebase

import android.content.Context
import android.os.Build
import androidx.annotation.RequiresApi

import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import app.rofoof.core.app.Constants

import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.GoogleAuthProvider

import kotlinx.coroutines.tasks.await


class GoogleAuthClient(
    private val context: Context
) {

    private val auth = FirebaseAuth.getInstance()

    private val credentialManager =
        CredentialManager.create(context)

    val currentUser: FirebaseUser?
        get() = auth.currentUser

    @RequiresApi(Build.VERSION_CODES.UPSIDE_DOWN_CAKE)
    suspend fun signIn(): FirebaseUser {

        val googleIdOption = GetGoogleIdOption.Builder()
            .setServerClientId(Constants.WEB_CLINT_ID)
            .setFilterByAuthorizedAccounts(false)
            .setAutoSelectEnabled(false)
            .build()

        val request = GetCredentialRequest.Builder()
            .addCredentialOption(googleIdOption)
            .build()

        val result = credentialManager.getCredential(
            context = context,
            request = request
        )

        val credential = result.credential

        if (
            credential is CustomCredential &&
            credential.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL
        ) {

            val googleCredential =
                GoogleIdTokenCredential.createFrom(credential.data)

            val firebaseCredential =
                GoogleAuthProvider.getCredential(
                    googleCredential.idToken,
                    null
                )

            return auth.signInWithCredential(firebaseCredential)
                .await()
                .user ?: throw Exception("User authentication failed")

        } else {
            throw Exception("Invalid Google credential")
        }
    }

    fun signOut() {
        auth.signOut()
    }
}
