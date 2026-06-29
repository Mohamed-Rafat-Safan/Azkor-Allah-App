package com.mohamed.azkorallah.domain.model.quran

import android.content.Context
import android.graphics.drawable.Drawable
import java.io.IOException
import java.io.InputStream
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Locale

object QuranPagesManager {

    fun getQuranImageByPageNumber(context: Context, pageNumber: Int):Drawable? {
        val formatter = DecimalFormat("000")
        val symbols = DecimalFormatSymbols(Locale.US)

        formatter.decimalFormatSymbols = symbols

        val drawableName = "quran/images/page" + formatter.format(pageNumber) + ".png"
        var istr: InputStream? = null
        try {
            istr = context.assets.open(drawableName)
        } catch (e: IOException) {
            e.printStackTrace()
        }

        return Drawable.createFromStream(istr, null)
    }

}