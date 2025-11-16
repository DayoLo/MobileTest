package com.example.mobiletest.vm

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mobiletest.model.BookingData
import com.example.mobiletest.model.BookingRepository
import com.example.mobiletest.model.DataResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

/**
 * @author Dayo
 *
 * @time 2025/11/14 0:06
 *
 * @desc ViewModel
 */
class BookingViewModel() : ViewModel() {

    private val repository = BookingRepository()

    private val _bookingData = MutableLiveData<DataResult<BookingData>>()
    val bookingData: LiveData<DataResult<BookingData>>
        get() = _bookingData

    fun loadBooking(context: Context, forceRefresh: Boolean = false) {
        viewModelScope.launch(Dispatchers.Default) {
            _bookingData.postValue(repository.loadBooking(context, forceRefresh))
        }
    }
}