package com.example.mobiletest.view.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.mobiletest.databinding.ItemSegmentsBinding
import com.example.mobiletest.model.Segment
import com.example.mobiletest.view.adapter.BookingAdapter.BookingViewHolder

/**
 * @author Dayo
 *
 * @time 2025/11/15 21:53
 *
 * @desc
 */
class BookingAdapter : RecyclerView.Adapter<BookingViewHolder>() {

    private val list = mutableListOf<Segment>()

    fun refreshList(newList: List<Segment>) {
        list.clear()
        list.addAll(newList)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookingViewHolder {
        val binding = ItemSegmentsBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return BookingViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BookingViewHolder, position: Int) {
        val item = list[position]
        holder.binding.tvIndex.text = "${position + 1}"
        holder.binding.tvOriginCity.text = item.originAndDestinationPair.originCity
        holder.binding.tvDestinationCity.text = item.originAndDestinationPair.destinationCity
    }

    override fun getItemCount() = list.size

    class BookingViewHolder(val binding: ItemSegmentsBinding) :
        RecyclerView.ViewHolder(binding.root)
}
