package app.rofoof.features.stores.presentation.shop_details.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import app.rofoof.R
import app.rofoof.core.theme.AppCornerShape
import app.rofoof.core.theme.AppElevation
import app.rofoof.core.theme.AppMargin
import app.rofoof.core.theme.AppSize
import app.rofoof.core.theme.colorBlack
import app.rofoof.core.theme.colorWhite


@Composable
fun ShopDetailsMenu(
    onAddedProductClick: () -> Unit = {},
    onEditClick: () -> Unit = {},
    onPromotionClick: () -> Unit = {},
    onBranchesClick: () -> Unit = {}
) {


    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(AppCornerShape.corner20),
        elevation = CardDefaults.cardElevation(
            defaultElevation = AppElevation.elevation1
        ),
        colors = CardDefaults.cardColors(
            containerColor = colorWhite
        )
    )
    {

        Column(
            modifier = Modifier.padding(horizontal = AppMargin.dim16)
        ) {


            ShopDetailsMenuItem(
                title = stringResource(id = R.string.strShopInfo),
                icon = painterResource(id = R.drawable.ic_shop_info),
                onClick = onEditClick
            )


            HorizontalDivider(
                color = Color(0xFFEAEAEA),
                thickness = 1.dp
            )


            ShopDetailsMenuItem(
                title = stringResource(id = R.string.strAddedProducts),
                icon = painterResource(id = R.drawable.ic_product),
                onClick = onAddedProductClick
            )


//            HorizontalDivider(
//                color = Color(0xFFEAEAEA),
//                thickness = 1.dp
//            )
//
//
//            ShopDetailsMenuItem(
//                title = stringResource(id = R.string.strPromotion),
//                icon = painterResource(id = R.drawable.ic_promotion),
//                onClick = onPromotionClick
//            )

//
//            HorizontalDivider(
//                color = Color(0xFFEAEAEA),
//                thickness = 1.dp
//            )
//
//
//            ShopDetailsMenuItem(
//                title = stringResource(id = R.string.strBranches),
//                icon = painterResource(id = R.drawable.ic_branches),
//                onClick = onBranchesClick
//            )




        }
    }
}

@Composable
private fun ShopDetailsMenuItem(
    title: String,
    icon: Painter,
    onClick: () -> Unit = {}
) {
    Row(
        modifier = Modifier.height(AppSize.size60)
            .fillMaxWidth().clickable{ onClick()},
        verticalAlignment = Alignment.CenterVertically
    ) {

        Icon(
            modifier = Modifier.size(AppSize.size30),
            painter = icon,
            tint = colorBlack,
            contentDescription = "",
        )

        Spacer(modifier = Modifier.width(AppMargin.dim16))

        Text(
            text = title,
            modifier = Modifier.weight(1f),
            style = MaterialTheme.typography.titleMedium,
            color = Color.Black
        )

        Icon(
            painter = painterResource(id = R.drawable.ic_arrow_forward),
            tint = Color.Black,
            modifier = Modifier.size(AppSize.size16),
            contentDescription = "",
        )
    }
}