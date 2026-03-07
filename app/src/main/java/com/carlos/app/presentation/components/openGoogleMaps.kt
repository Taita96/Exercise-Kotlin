package com.carlos.app.presentation.components

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri

fun openGoogleMaps(context: Context) {

    val uri = Uri.parse("geo:0,0?q=loc:")
    val intent = Intent(Intent.ACTION_VIEW, uri)

    try {
        context.startActivity(intent)
    } catch (e: ActivityNotFoundException) {

        val browserUri = Uri.parse("https://www.google.com/maps/search/?api=1&query=loc:")
        val browserIntent = Intent(Intent.ACTION_VIEW, browserUri)
        context.startActivity(browserIntent)
    }
}
