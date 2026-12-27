package app.rofoof.core.component.appbar


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import app.rofoof.R
import app.rofoof.core.theme.AppCornerShape
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.AppSize
import app.rofoof.core.theme.colorBlack
import app.rofoof.core.theme.colorWhite


@Composable
fun MainAppBar(
    title: String,
    onBackClick: () -> Unit = {},
    background: Color = Color.Transparent,
    withBack: Boolean = true,
    horizontalPadding: Dp = AppMargin.dim0,
    withTrailingView: Boolean = false,
    trailingView: @Composable () -> Unit = {}

) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = horizontalPadding)
            .background(background)
    ) {

        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding(),
            verticalAlignment = Alignment.CenterVertically
        ) {


            if (withBack) {
                IconButton(
                    onClick = onBackClick,
                    modifier = Modifier
                        .background(
                            color = colorWhite,
                            shape = RoundedCornerShape(AppCornerShape.corner12)
                        )
                        .size(44.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_back_arrow_icon),
                        contentDescription = "Back",
                        modifier = Modifier.size(AppSize.size24),
                    )
                }
            } else {
                Box(modifier = Modifier.size(AppSize.size24))

            }


            Text(
                text = title,
                color = colorBlack,
                style = MaterialTheme.typography.displaySmall
            )


            if (withTrailingView) {
                trailingView()
            } else {
                Box(modifier = Modifier.size(AppSize.size24))
            }

        }


    }
}