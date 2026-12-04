package mx.com.dmi.centralfood.modules.img.domain.api

import android.graphics.Bitmap
import br.com.fomezero.centralfood.modules.img.data.repository.ImageRepository
import br.com.fomezero.centralfood.modules.img.domain.model.ImgResult
import kotlinx.coroutines.runBlocking

object UploadImageProvider {

    fun uploadFile(bitmap: Bitmap?, title: String? = null): ImgResult {
        return runBlocking { ImageRepository().uploadImage(bitmap, title) }
    }
}