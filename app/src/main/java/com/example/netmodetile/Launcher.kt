package com.example.netmodetile

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.net.Uri

/** Builds the intents used by both the tile and the app screen. */
object Launcher {

    fun radioInfo(): Intent = Intent().apply {
        component = ComponentName(
            "com.android.phone",
            "com.android.phone.settings.RadioInfo"
        )
        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    }

    /** Dialer prefilled with *#*#4636#*#* (the testing menu code). */
    fun dialer(): Intent =
        Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + Uri.encode("*#*#4636#*#*")))
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)

    fun best(context: Context): Intent {
        val ri = radioInfo()
        return if (ri.resolveActivity(context.packageManager) != null) ri else dialer()
    }
}
