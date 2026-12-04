package mx.com.dmi.centralfood.model

data class OngData(
    val name: String,
    val phoneNumber: String,
    val imageUrl: String? = null,
    val description: String? = null,

    // TODO: Lat log
    val location: String? = null,
)