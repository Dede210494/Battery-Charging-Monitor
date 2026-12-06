package com.example.batterychargingmonitor

import android.app.Activity
import android.os.Bundle
import android.os.BatteryManager
import android.content.Intent
import android.content.IntentFilter
import android.widget.TextView
import android.view.Gravity

class MainActivity : Activity() {

    private lateinit var batteryInfo: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        batteryInfo = TextView(this).apply {
            textSize = 22f
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
        }

        setContentView(batteryInfo)
        updateBatteryInfo()
    }

    override fun onResume() {
        super.onResume()
        updateBatteryInfo()
    }

    private fun updateBatteryInfo() {
        val batteryIntent = registerReceiver(
            null,
            IntentFilter(Intent.ACTION_BATTERY_CHANGED)
        )

        if (batteryIntent == null) {
            batteryInfo.text = "Informasi baterai tidak tersedia"
            return
        }

        val level = batteryIntent.getIntExtra(
            BatteryManager.EXTRA_LEVEL, -1
        )

        val scale = batteryIntent.getIntExtra(
            BatteryManager.EXTRA_SCALE, -1
        )

        val status = batteryIntent.getIntExtra(
            BatteryManager.EXTRA_STATUS, -1
        )

        val percentage = if (level >= 0 && scale > 0) {
            level * 100 / scale
        } else {
            0
        }

        val chargingStatus = when (status) {
            BatteryManager.BATTERY_STATUS_CHARGING ->
                "Sedang Mengisi Daya"

            BatteryManager.BATTERY_STATUS_FULL ->
                "Baterai Penuh"

            BatteryManager.BATTERY_STATUS_DISCHARGING ->
                "Tidak Sedang Mengisi Daya"

            BatteryManager.BATTERY_STATUS_NOT_CHARGING ->
                "Tidak Mengisi Daya"

            else -> "Status Tidak Diketahui"
        }

        batteryInfo.text = """
            BATTERY CHARGING MONITOR

            ------------------------

            Persentase Baterai

            $percentage%

            ------------------------

            Status Pengisian

            $chargingStatus
        """.trimIndent()
    }
}
