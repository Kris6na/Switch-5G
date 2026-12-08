package com.switch5g.app

import android.app.Activity
import android.content.ComponentName
import android.content.Intent
import android.net.Uri
import android.os.Bundle

/** Opens the Phone info screen straight away, then closes itself. */
class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val radioInfo = Intent().apply {
            component = ComponentName(
                "com.android.phone",
                "com.android.phone.settings.RadioInfo"
            )
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }

        try {
            startActivity(radioInfo)
        } catch (e: Exception) {
            // Phone info can't be opened directly on this ROM: use the dialer code
            try {
                startActivity(
                    Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + Uri.encode("*#*#4636#*#*")))
                        .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                )
            } catch (_: Exception) {
            }
        }

        finish()
    }
}
