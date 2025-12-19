package com.example.ss_new.utility

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.content.res.Configuration
import android.net.ConnectivityManager
import android.net.Uri
import android.view.View
import android.view.Window
import androidx.annotation.ColorInt
import com.example.ss_new.R

class AppInfoUtil(var activity: Activity) {
    fun setSystemBarsColor(@ColorInt color: Int) {
        val window: Window = activity.window
        window.statusBarColor = color
        window.navigationBarColor = color
        val isLightTheme =
            activity.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK == Configuration.UI_MODE_NIGHT_NO
        window.decorView.systemUiVisibility = if (isLightTheme) {
            View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR or View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR
        } else {
            0
        }
    }

    fun isNetworkAvailable(): Boolean {
        val connectivityManager =
            activity.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        return connectivityManager.activeNetworkInfo != null && connectivityManager.activeNetworkInfo!!.isConnected
    }

    fun inviteFriends() {
        try {
            val appPackageName = activity.packageName
            val myUrl = "https://play.google.com/store/apps/details?id=$appPackageName"
            val sendIntent = Intent()
            sendIntent.action = Intent.ACTION_SEND
            sendIntent.putExtra(Intent.EXTRA_TEXT, myUrl)
            sendIntent.type = "text/plain"
            activity.startActivity(
                Intent.createChooser(
                    sendIntent,
                    activity.getString(R.string.share)
                )
            )
        } catch (e: Exception) {
            // Catch Exception here
        }
    }

    fun privacy() {
        try {
            val url = "https://sites.google.com/view/switch-phone-data-transfer/home"
            val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            activity.startActivity(browserIntent)
        } catch (e: Exception) {
            // Catch Exception here
        }
    }

    fun rateUs() {
        val appPackageName = activity.packageName
        try {
            activity.startActivity(
                Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("market://details?id=$appPackageName")
                )
            )
        } catch (activityNotFoundException: ActivityNotFoundException) {
            activity.startActivity(
                Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("https://play.google.com/store/apps/details?id=$appPackageName")
                )
            )
        }
    }

    fun moreApps() {
        val developerName = "CloudWest Technology"  // Replace with your developer name or ID
        try {
            activity.startActivity(
                Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("market://search?q=pub:$developerName")
                )
            )
        } catch (activityNotFoundException: ActivityNotFoundException) {
            activity.startActivity(
                Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("https://play.google.com/store/search?q=pub:$developerName")
                )
            )
        }
    }


    fun checkUpdate() {
        val appPackageName = activity.packageName
        try {
            activity.startActivity(
                Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("market://details?id=$appPackageName")
                )
            )
        } catch (activityNotFoundException: ActivityNotFoundException) {
            try {
                activity.startActivity(
                    Intent(
                        Intent.ACTION_VIEW,
                        Uri.parse("https://play.google.com/store/apps/details?id=$appPackageName")
                    )
                )
            } catch (e: Exception) {
                // Catch Exception here
            }
        }
    }

    fun openGooglePrivacy() {
        try {
            val url =
                "https://payments.google.com/payments/apis-secure/u/0/get_legal_document?ldl=en_GB&ldo=0&ldt=buyertos"
            val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            activity.startActivity(browserIntent)
        } catch (e: Exception) {
            // Catch Exception here
        }
    }

    fun openSubscriptionPage() {
        try {
            val url = "http://play.google.com/store/account/subscriptions"
            val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            activity.startActivity(browserIntent)
        } catch (e: Exception) {
            // Catch Exception here
        }
    }
}