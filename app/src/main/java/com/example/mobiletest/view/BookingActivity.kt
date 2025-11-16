package com.example.mobiletest.view

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mobiletest.databinding.ActivityBookingBinding
import com.example.mobiletest.model.DataResult
import com.example.mobiletest.util.GsonUtil
import com.example.mobiletest.util.TimeUtil
import com.example.mobiletest.view.adapter.BookingAdapter
import com.example.mobiletest.vm.BookingViewModel
import com.tencent.mmkv.MMKV

class BookingActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBookingBinding
    private lateinit var viewModel: BookingViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBookingBinding.inflate(layoutInflater, null, false)
        setContentView(binding.root)

        MMKV.initialize(this)
        viewModel = ViewModelProvider(this).get(BookingViewModel::class.java)

        initView()
    }

    private fun initView() {
        binding.refreshLayout.setOnRefreshListener {
            viewModel.loadBooking(this, true)
        }

        val layoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        binding.rvSegments.layoutManager = layoutManager
        val adapter = BookingAdapter()
        binding.rvSegments.adapter = adapter

        viewModel.bookingData.observe(this) {
            when(it) {
                is DataResult.Success -> {
                    it.data.let { bookingData ->
                        Log.d("booking data", GsonUtil.toJson(bookingData))
                        binding.tvShipReference.text = bookingData.shipReference
                        binding.tvCanChecking.text = if (bookingData.canIssueTicketChecking) "YES" else "NO"
                        binding.tvExpiryTime.text = TimeUtil.timestampToDate(bookingData.expiryTime)
                        binding.tvDuration.text = TimeUtil.minutesToHour(bookingData.duration)
                        adapter.refreshList(bookingData.segments)
                    }
                }
                is DataResult.Error -> {
                    Toast.makeText(this, it.message, Toast.LENGTH_SHORT).show()
                }
            }

            binding.refreshLayout.isRefreshing = false
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.loadBooking(this, true)
    }
}