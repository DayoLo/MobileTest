package com.example.mobiletest.model

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext

/**
 * @author Dayo
 *
 * @time 2025/11/13 23:12
 *
 * @desc data from service
 */
class BookingService {

    suspend fun fetchBooking(context: Context): DataResult<String> = withContext(Dispatchers.IO) {
        delay(200) // 模拟网络请求

        val json = context.assets.open("booking.json").bufferedReader().use { it.readText() }
        return@withContext if (!json.isNullOrEmpty()) {
            DataResult.Success(json)
        } else {
            DataResult.Error("Network error!")
        }
    }
}