package mx.com.dmi.centralfood.model


data class Product(
    val name: String,
    val amount: String,
    val price: String,
    val imageUrl: String?,
    val merchantData: MerchantData
)
