package app.rofoof.core.component.image

import android.net.Uri
import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import app.rofoof.R
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.AppSize
import app.rofoof.core.theme.colorGray
import app.rofoof.core.theme.colorPrimary
import app.rofoof.core.theme.colorWhite
import coil.compose.rememberAsyncImagePainter


@Composable
fun UploadImage(
    openSelectImageWayDialog: (Uri) -> Unit = {},
    imgUrl: String? = null,
    defaultPainter: Painter = painterResource(id = R.drawable.img_male_place_holder)
) {
    var uri by remember {
        mutableStateOf<Uri?>(null)
    }
    val pickMedia =
        rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) {
            if (it != null) {
                uri = it
                openSelectImageWayDialog(uri!!)
            } else {
                Log.d("PhotoPicker", "No media selected")
            }
        }







    Row(modifier = Modifier.clickable {
        pickMedia.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))


    }, verticalAlignment = Alignment.CenterVertically) {

        CustomCircleImageWithBorder(
            colorBorder1 = colorWhite,
            size1 = AppSize.size55,
            size2 = AppSize.size55,
            url = imgUrl,
            painter = if (uri != null)
                rememberAsyncImagePainter(uri)
            else if (imgUrl != null)
                null
            else
                defaultPainter,
            onClick = {
                pickMedia.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
            }
        )
        Spacer(modifier = Modifier.width(AppMargin.dim16))

        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_upload_image),
                    contentDescription = null,
                    modifier = Modifier.size(AppSize.size20),
                    tint = colorPrimary
                )
                Spacer(modifier = Modifier.width(AppMargin.dim8))
                Text(
                    text = stringResource(id = R.string.strUploadImage),
                    color = colorPrimary,
                    style = MaterialTheme.typography.titleMedium
                )
            }
            Spacer(modifier = Modifier.height(AppMargin.dim8))
            Text(
                text = "JPG, JPEG, PNG, and WEBP. Maximum 20 MB.",
                style = MaterialTheme.typography.bodyMedium,
                color = colorGray,
                fontWeight = FontWeight.W900,

                )
        }
    }
}