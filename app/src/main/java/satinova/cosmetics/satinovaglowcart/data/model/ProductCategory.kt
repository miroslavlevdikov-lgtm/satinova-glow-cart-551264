package satinova.cosmetics.satinovaglowcart.data.model

import androidx.annotation.StringRes
import satinova.cosmetics.satinovaglowcart.R

enum class ProductCategory(@field:StringRes val titleRes: Int) {
    SKINCARE(R.string.product_category_skincare_title),
    MAKEUP(R.string.product_category_makeup_title),
    HAIRCARE(R.string.product_category_haircare_title),
    FRAGRANCE(R.string.product_category_fragrance_title),
    BODY_CARE(R.string.product_category_body_care_title),
    PERSONAL_HYGIENE(R.string.product_category_personal_hygiene_title),
}
