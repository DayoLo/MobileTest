package com.example.mobiletest.model

/**
 * @author Dayo
 *
 * @time 2025/11/14 0:08
 *
 * @desc
 */
sealed class DataResult<out T> {
    data class Success<out T>(val data: T) : DataResult<T>()
    data class Error(val message: String) : DataResult<Nothing>()
}