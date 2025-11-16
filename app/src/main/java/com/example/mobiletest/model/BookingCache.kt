package com.example.mobiletest.model

import com.tencent.mmkv.MMKV

/**
 * @author Dayo
 *
 * @time 2025/11/13 23:24
 *
 * @desc local cache
 */
object BookingCache {

    private const val KEY_DATA = "data"
    private const val KEY_TIME = "time"
    private val kv = MMKV.mmkvWithID("booking_cache")

    fun save(data: String) {
        kv.encode(KEY_DATA, data)
        kv.encode(KEY_TIME, System.currentTimeMillis())
    }

    fun load(): Pair<String?, Long> {
        val json = kv.decodeString(KEY_DATA)
        val ts = kv.decodeLong(KEY_TIME, 0)
        return json to ts
    }

    fun clear() = kv.clearAll()
}