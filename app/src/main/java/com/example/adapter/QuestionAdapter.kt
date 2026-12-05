package com.example.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.R

class QuestionAdapter(
    private val options: List<String>,
    private val selectedIndex: Int,
    private val correctIndex: Int,
    private val showFeedback: Boolean,
    private val onOptionSelected: (Int) -> Unit
) : RecyclerView.Adapter<QuestionAdapter.OptionViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OptionViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_question, parent, false)
        return OptionViewHolder(view)
    }

    override fun onBindViewHolder(holder: OptionViewHolder, position: Int) {
        holder.bind(
            index = position,
            text = options[position],
            selectedIndex = selectedIndex,
            correctIndex = correctIndex,
            showFeedback = showFeedback,
            onOptionSelected = onOptionSelected
        )
    }

    override fun getItemCount(): Int = options.size

    class OptionViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvLetter: TextView = itemView.findViewById(R.id.tvOptionLetter)
        private val tvText: TextView = itemView.findViewById(R.id.tvOptionText)
        private val ivStatus: ImageView = itemView.findViewById(R.id.ivOptionStatus)

        fun bind(
            index: Int,
            text: String,
            selectedIndex: Int,
            correctIndex: Int,
            showFeedback: Boolean,
            onOptionSelected: (Int) -> Unit
        ) {
            val ctx = itemView.context
            val letter = ('A' + index).toString()
            tvLetter.text = letter
            tvText.text = text

            if (showFeedback) {
                when {
                    index == correctIndex -> {
                        itemView.setBackgroundResource(R.drawable.bg_option_correct)
                        tvLetter.setTextColor(ContextCompat.getColor(ctx, R.color.correct_green))
                        ivStatus.visibility = View.VISIBLE
                        ivStatus.setImageResource(R.drawable.ic_check)
                    }
                    index == selectedIndex && selectedIndex != correctIndex -> {
                        itemView.setBackgroundResource(R.drawable.bg_option_incorrect)
                        tvLetter.setTextColor(ContextCompat.getColor(ctx, R.color.incorrect_red))
                        ivStatus.visibility = View.VISIBLE
                        ivStatus.setImageResource(R.drawable.ic_cross)
                    }
                    else -> {
                        itemView.setBackgroundResource(R.drawable.bg_option_default)
                        tvLetter.setTextColor(ContextCompat.getColor(ctx, R.color.text_secondary))
                        ivStatus.visibility = View.GONE
                    }
                }
            } else {
                ivStatus.visibility = View.GONE
                if (index == selectedIndex) {
                    itemView.setBackgroundResource(R.drawable.bg_option_selected)
                    tvLetter.setTextColor(ContextCompat.getColor(ctx, R.color.accent_blue))
                } else {
                    itemView.setBackgroundResource(R.drawable.bg_option_default)
                    tvLetter.setTextColor(ContextCompat.getColor(ctx, R.color.accent_blue))
                }
            }

            itemView.setOnClickListener {
                onOptionSelected(index)
            }
        }
    }
}
