package com.example.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.R

data class DrilldownItem(
    val id: String,
    val title: String,
    val subtitle: String,
    val statsText: String
)

class SubjectAdapter(
    private var items: List<DrilldownItem>,
    private val onItemClick: (DrilldownItem) -> Unit
) : RecyclerView.Adapter<SubjectAdapter.SubjectViewHolder>() {

    fun updateList(newList: List<DrilldownItem>) {
        items = newList
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SubjectViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_subject, parent, false)
        return SubjectViewHolder(view)
    }

    override fun onBindViewHolder(holder: SubjectViewHolder, position: Int) {
        holder.bind(items[position], onItemClick)
    }

    override fun getItemCount(): Int = items.size

    class SubjectViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvTitle: TextView = itemView.findViewById(R.id.tvSubjectTitle)
        private val tvSubtitle: TextView = itemView.findViewById(R.id.tvSubjectSubtitle)
        private val tvStats: TextView = itemView.findViewById(R.id.tvSubjectStats)

        fun bind(item: DrilldownItem, onClick: (DrilldownItem) -> Unit) {
            tvTitle.text = item.title
            tvSubtitle.text = item.subtitle
            tvStats.text = item.statsText
            itemView.setOnClickListener { onClick(item) }
        }
    }
}
