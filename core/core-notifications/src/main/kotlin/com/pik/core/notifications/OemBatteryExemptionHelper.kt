package com.pik.core.notifications

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.PowerManager
import android.provider.Settings

/**
 * Indian-market OEM background-restriction helper (NG-04 / REM-062).
 * Detects Xiaomi MIUI, OPPO/Realme ColorOS, OnePlus OxygenOS, and Vivo FuntouchOS
 * devices and builds safe battery-exemption intents without crashing if OEM screens are absent.
 */
object OemBatteryExemptionHelper {

    private val aggressiveOemManufacturers = setOf(
        "xiaomi",
        "redmi",
        "poco",
        "oppo",
        "realme",
        "oneplus",
        "vivo",
        "iqoo",
    )

    fun isAggressiveOem(manufacturer: String = Build.MANUFACTURER): Boolean =
        manufacturer.trim().lowercase() in aggressiveOemManufacturers

    fun isIgnoringBatteryOptimizations(context: Context): Boolean {
        val pm = context.getSystemService(Context.POWER_SERVICE) as? PowerManager ?: return true
        return pm.isIgnoringBatteryOptimizations(context.packageName)
    }

    fun buildBatteryExemptionIntent(packageName: String): Intent =
        Intent(Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS).apply {
            data = Uri.parse("package:$packageName")
        }

    fun buildAppDetailsFallbackIntent(packageName: String): Intent =
        Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
            data = Uri.parse("package:$packageName")
        }
}
