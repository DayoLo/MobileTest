package com.example.mobiletest.model

import android.content.Context
import com.example.mobiletest.util.GsonUtil

/**
 * @author Dayo
 *
 * @time 2025/11/13 23:41
 *
 * @desc Repository
 */
class BookingRepository() {

    private val EXPIRE_TIME = 5 * 1000L

    suspend fun loadBooking(context: Context, forceRefresh: Boolean = false): DataResult<BookingData> {
        val (cacheData, cacheTime) = BookingCache.load()
        val isCacheValid = !forceRefresh && !cacheData.isNullOrEmpty() &&
                System.currentTimeMillis() - cacheTime < EXPIRE_TIME

        if (isCacheValid) {
            val result: BookingData? = GsonUtil.fromJson(cacheData)
            result?.let {
                return DataResult.Success<BookingData>(it)
            }
        }

        val newData = BookingService().fetchBooking(context)
        when(newData) {
            is DataResult.Success -> {
                val result: BookingData? = GsonUtil.fromJson(newData.data)
                result?.let {
                    BookingCache.save(newData.data)
                    return DataResult.Success<BookingData>(it)
                } ?: return DataResult.Error("Data error!")
            }

            is DataResult.Error -> {
                return DataResult.Error(newData.message)
            }
        }
    }
}