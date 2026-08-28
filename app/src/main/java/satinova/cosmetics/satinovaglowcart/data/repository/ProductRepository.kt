package satinova.cosmetics.satinovaglowcart.data.repository

import satinova.cosmetics.satinovaglowcart.data.model.Product
import satinova.cosmetics.satinovaglowcart.data.model.ProductCategory
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class ProductRepository {
    private val products = listOf(
        Product(
            id = 1,
            title = "Hydra Bloom Facial Serum",
            description = "A lightweight serum packed with hyaluronic acid and niacinamide to deeply hydrate the skin. It smooths texture and helps even out tone with regular use. The fast-absorbing formula layers easily under moisturizer without feeling greasy. Suitable for all skin types, including sensitive skin.",
            category = ProductCategory.SKINCARE,
            price = 28.50,
            imageUrl = "",
        ),
        Product(
            id = 2,
            title = "Velvet Clay Purifying Mask",
            description = "A mineral-rich clay mask that draws out impurities and excess oil from the pores. It leaves skin feeling refined, calm and matte without over-drying. Enriched with soothing chamomile extract to reduce redness. Best used two to three times a week for a clear complexion.",
            category = ProductCategory.SKINCARE,
            price = 19.90,
            imageUrl = "",
        ),
        Product(
            id = 3,
            title = "Silk Finish Foundation",
            description = "A buildable liquid foundation that blends seamlessly for a natural, satin finish. It offers medium coverage while letting the skin breathe throughout the day. Formulated with vitamin E to keep the complexion nourished. Available in a wide range of shades to match every skin tone.",
            category = ProductCategory.MAKEUP,
            price = 32.00,
            imageUrl = "",
        ),
        Product(
            id = 4,
            title = "Petal Tint Lip & Cheek Balm",
            description = "A multi-use balm that adds a soft, natural flush to lips and cheeks in seconds. The creamy texture blends effortlessly with fingertips for a dewy finish. Infused with shea butter, it keeps lips comfortably hydrated all day. A compact essential for quick, everyday makeup looks.",
            category = ProductCategory.MAKEUP,
            price = 15.50,
            imageUrl = "",
        ),
        Product(
            id = 5,
            title = "Argan Repair Hair Oil",
            description = "A nourishing oil blend of argan and jojoba that tames frizz and restores shine to dry hair. A few drops smooth split ends and protect strands from heat styling. Lightweight and non-greasy, it works on all hair types. Regular use leaves hair softer and more manageable.",
            category = ProductCategory.HAIRCARE,
            price = 22.00,
            imageUrl = "",
        ),
        Product(
            id = 6,
            title = "Volume Boost Shampoo",
            description = "A sulfate-free shampoo formulated to add volume and lift to fine, flat hair. It gently cleanses without stripping natural oils, leaving hair light and bouncy. Rice protein in the formula strengthens strands from root to tip. Pairs well with the matching conditioner for best results.",
            category = ProductCategory.HAIRCARE,
            price = 16.90,
            imageUrl = "",
        ),
        Product(
            id = 7,
            title = "Amber Bloom Eau de Parfum",
            description = "A warm, sensual fragrance blending amber, jasmine and soft musk notes. The scent opens with a bright floral burst before settling into a rich, lingering base. Long-lasting and versatile, it suits both day and evening wear. Presented in an elegant refillable glass bottle.",
            category = ProductCategory.FRAGRANCE,
            price = 64.00,
            imageUrl = "",
        ),
        Product(
            id = 8,
            title = "Citrus Breeze Eau de Toilette",
            description = "A fresh, energizing scent built around zesty citrus and green tea accords. Light and crisp, it's designed for everyday wear in any season. The formula is alcohol-balanced to be gentle on sensitive skin. A refreshing pick-me-up in a sleek travel-friendly bottle.",
            category = ProductCategory.FRAGRANCE,
            price = 45.00,
            imageUrl = "",
        ),
        Product(
            id = 9,
            title = "Shea Butter Body Cream",
            description = "A rich, whipped body cream made with shea butter and sweet almond oil. It melts into the skin quickly, leaving it soft without a heavy residue. The subtle vanilla scent lingers gently throughout the day. Ideal for daily use on dry elbows, knees and hands.",
            category = ProductCategory.BODY_CARE,
            price = 18.50,
            imageUrl = "",
        ),
        Product(
            id = 10,
            title = "Coconut Sugar Body Scrub",
            description = "An exfoliating scrub made with fine sugar crystals and coconut oil to buff away rough patches. It leaves skin smooth and visibly renewed after every shower. The nourishing oils prevent that tight, dry feeling post-exfoliation. A weekly treat for softer, glowing skin.",
            category = ProductCategory.BODY_CARE,
            price = 17.00,
            imageUrl = "",
        ),
        Product(
            id = 11,
            title = "Gentle Micellar Cleansing Water",
            description = "A no-rinse cleansing water that lifts away makeup, dirt and impurities in one swipe. The micelle-based formula is gentle enough for daily use, even on eyes and lips. It leaves skin feeling clean and refreshed without stripping moisture. A simple essential for quick daily hygiene routines.",
            category = ProductCategory.PERSONAL_HYGIENE,
            price = 12.90,
            imageUrl = "",
        ),
        Product(
            id = 12,
            title = "Fresh Aloe Deodorant Stick",
            description = "A gentle deodorant stick formulated with aloe vera to soothe skin while controlling odor. It glides on smoothly and dries quickly without leaving white marks. Free from harsh alcohol, it's kind to sensitive underarms. Provides light, fresh protection that lasts through the day.",
            category = ProductCategory.PERSONAL_HYGIENE,
            price = 8.50,
            imageUrl = "",
        ),
    )

    fun observeById(id: Int): Flow<Product?> {
        val item = products.find { it.id == id }
        return flowOf(item)
    }

    fun getById(id: Int): Product? {
        return products.find { it.id == id }
    }

    fun observeAll(): Flow<List<Product>> {
        return flowOf(products)
    }
}
