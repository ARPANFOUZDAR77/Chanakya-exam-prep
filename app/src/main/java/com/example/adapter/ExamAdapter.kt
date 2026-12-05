package com.example.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.R
import com.example.data.ExamCategory
import com.example.utils.ExamLogoLoader

class ExamAdapter(
    private var exams: List<ExamCategory>,
    private var enrolledExamId: String?,
    private val onExamClick: (ExamCategory) -> Unit,
    private val onEnrollClick: (ExamCategory) -> Unit
) : RecyclerView.Adapter<ExamAdapter.ExamViewHolder>() {

    init {
        setHasStableIds(true)
    }

    fun updateList(newList: List<ExamCategory>, currentEnrolledId: String?) {
        exams = newList
        enrolledExamId = currentEnrolledId
        notifyDataSetChanged()
    }

    override fun getItemId(position: Int): Long = exams[position].id.hashCode().toLong()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ExamViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_exam, parent, false)
        return ExamViewHolder(view)
    }

    override fun onBindViewHolder(holder: ExamViewHolder, position: Int) {
        holder.bind(exams[position], enrolledExamId, onExamClick, onEnrollClick)
    }

    override fun getItemCount(): Int = exams.size

    class ExamViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val ivIcon: ImageView = itemView.findViewById(R.id.ivExamIcon)
        private val tvBadge: TextView = itemView.findViewById(R.id.tvExamBadge)
        private val tvTitle: TextView = itemView.findViewById(R.id.tvExamTitle)
        private val tvSubtitle: TextView = itemView.findViewById(R.id.tvExamSubtitle)
        private val tvStats: TextView = itemView.findViewById(R.id.tvExamStats)
        private val btnEnrollChip: TextView = itemView.findViewById(R.id.btnExamEnrollChip)

        fun bind(
            exam: ExamCategory,
            enrolledId: String?,
            onClick: (ExamCategory) -> Unit,
            onEnroll: (ExamCategory) -> Unit
        ) {
            val ctx = itemView.context
            tvBadge.text = exam.badge
            tvTitle.text = exam.name
            tvSubtitle.text = exam.subtitle
            tvStats.text = "${exam.totalSubjects} Sub • ${exam.totalQuestions} Qs"

            // Load online exam logo with multi-URL fallback if internet is ON, else show local ic_book
            ExamLogoLoader.loadExamLogoWithFallbacks(
                imageView = ivIcon,
                examId = exam.id,
                logoUrls = exam.logoUrls,
                fallbackDrawableRes = R.drawable.ic_book
            )

            val isEnrolled = exam.id == enrolledId
            if (isEnrolled) {
                btnEnrollChip.text = "✓ Enrolled"
                btnEnrollChip.setBackgroundResource(R.drawable.bg_badge_green)
                btnEnrollChip.setTextColor(ContextCompat.getColor(ctx, R.color.correct_green))
            } else {
                btnEnrollChip.text = "Enroll"
                btnEnrollChip.setBackgroundResource(R.drawable.bg_badge_blue)
                btnEnrollChip.setTextColor(ContextCompat.getColor(ctx, R.color.accent_blue))
            }

            btnEnrollChip.setOnClickListener { onEnroll(exam) }
            itemView.setOnClickListener { onClick(exam) }
        }
    }
}
