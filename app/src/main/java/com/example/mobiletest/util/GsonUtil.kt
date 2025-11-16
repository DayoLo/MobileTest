package com.example.mobiletest.util

import com.google.gson.Gson
import com.google.gson.JsonSyntaxException
import com.google.gson.reflect.TypeToken

/**
 * @author Dayo
 *
 * @time 2025/11/15 16:30
 *
 * @desc
 */
object GsonUtil {

    val gson: Gson by lazy { Gson() }

    fun toJson(src: Any?): String {
        return try {
            gson.toJson(src)
        } catch (e: Exception) {
            ""
        }
    }

    /**
     * JSON 字符串 -> 对象（非泛型）
     * 用法：
     * GsonUtil.fromJson<BookingData>(json)
     */
    inline fun <reified T> fromJson(json: String?): T? {
        if (json.isNullOrEmpty()) return null
        return try {
            gson.fromJson(json, T::class.java)
        } catch (e: JsonSyntaxException) {
            null
        }
    }

    /**
     * JSON 字符串 -> 泛型对象（List、Map…）
     * 用法：
     * val list: List<BookingData> = GsonUtil.fromJsonGeneric(json)
     */
    inline fun <reified T> fromJsonGeneric(json: String?): T? {
        if (json.isNullOrEmpty()) return null
        return try {
            val type = object : TypeToken<T>() {}.type
            gson.fromJson<T>(json, type)
        } catch (e: JsonSyntaxException) {
            null
        }
    }

}
