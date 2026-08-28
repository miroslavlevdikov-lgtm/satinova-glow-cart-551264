package satinova.cosmetics.satinovaglowcart.ui.composable.screen.productdetails.layout

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import satinova.cosmetics.satinovaglowcart.data.model.Product
import satinova.cosmetics.satinovaglowcart.data.model.productBenefits
import satinova.cosmetics.satinovaglowcart.ui.composable.screen.productdetails.benefits.ProductBenefitsCard
import satinova.cosmetics.satinovaglowcart.ui.composable.screen.productdetails.button.AddToCartButton
import satinova.cosmetics.satinovaglowcart.ui.composable.screen.productdetails.description.ProductDescription
import satinova.cosmetics.satinovaglowcart.ui.composable.screen.productdetails.header.ProductHeader
import satinova.cosmetics.satinovaglowcart.ui.composable.screen.productdetails.image.ProductDetailsImage
import satinova.cosmetics.satinovaglowcart.ui.theme.LocalDimens

@Composable
fun ProductDetailsLayout(
    product: Product,
    modifier: Modifier = Modifier,
    onAddToCart: () -> Unit,
) {
    val dimens = LocalDimens.current

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(bottom = 16.dp),
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(vertical = 16.dp),
        ) {
            ProductDetailsImage(
                imageUrl = product.imageUrl,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = dimens.screenPadding),
            )

            Spacer(modifier = Modifier.height(16.dp))

            ProductHeader(
                product = product,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = dimens.screenPadding),
            )

            Spacer(modifier = Modifier.height(16.dp))

            ProductBenefitsCard(
                benefits = productBenefits,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = dimens.screenPadding),
            )

            Spacer(modifier = Modifier.height(16.dp))

            ProductDescription(
                description = product.description,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = dimens.screenPadding),
            )
        }

        AddToCartButton(
            onClick = onAddToCart,
            modifier = Modifier.fillMaxWidth(),
        )
    }
}
