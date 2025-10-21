package com.calc.simplecalc.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.calc.simplecalc.databinding.ItemHistoryBinding
import com.calc.simplecalc.model.Calculation
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class HistoryAdapter : ListAdapter<Calculation, HistoryAdapter.HistoryViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HistoryViewHolder {
        val binding = ItemHistoryBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return HistoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: HistoryViewHolder, position: Int) {
        val calculation = getItem(position)
        holder.bind(calculation)
    }

    class HistoryViewHolder(
        private val binding: ItemHistoryBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(calculation: Calculation) {
            binding.tvExpression.text = calculation.expression
            binding.tvResult.text = "= ${calculation.result}"
            binding.tvTimestamp.text = SimpleDateFormat("HH:mm:ss", Locale.getDefault())
                .format(Date(calculation.timestamp))
        }
    }

    companion object DiffCallback : DiffUtil.ItemCallback<Calculation>() {
        override fun areItemsTheSame(oldItem: Calculation, newItem: Calculation): Boolean {
            return oldItem.timestamp == newItem.timestamp
        }

        override fun areContentsTheSame(oldItem: Calculation, newItem: Calculation): Boolean {
            return oldItem == newItem
        }
    }
}