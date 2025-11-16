package com.example.mobiletest.util

import java.text.SimpleDateFormat
import java.util.*

/**
 * @author Dayo
 *
 * @time 2025/11/15 22:39
 *
 * @desc
 */
object TimeUtil {

    fun timestampToDate(
        timestamp: String,
        pattern: String = "yyyy-MM-dd HH:mm:ss"
    ): String {
        return try {
            val sdf = SimpleDateFormat(pattern, Locale.getDefault())
            sdf.format(Date(timestamp.toLong()))
        } catch (e: Exception) {
            ""
        }
    }

    fun minutesToHour(minutes: Int): String {
        val hour = minutes / 60
        val minute = minutes % 60
        return "$hour h $minute min"
    }

}
