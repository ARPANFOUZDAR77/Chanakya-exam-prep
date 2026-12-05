package com.example.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.R
import com.example.data.PracticeSession
import com.example.utils.ProgressManager

class SessionAdapter(
    private var sessions: List<PracticeSession>,
    private val progressManager: ProgressManager,
    private val onSessionClick: (PracticeSession) -> Unit
) : RecyclerView.Adapter<SessionAdapter.SessionViewHolder>() {

    fun updateList(newList: List<PracticeSession>) {
        sessions = newList
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SessionViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_session, parent, false)
        return SessionViewHolder(view)
    }

    override fun onBindViewHolder(holder: SessionViewHolder, position: Int) {
        holder.bind(sessions[position], progressManager, onSessionClick)
    }

    override fun getItemCount(): Int = sessions.size

    class SessionViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvSubjectBadge: TextView = itemView.findViewById(R.id.tvSessionSubjectBadge)
        private val tvDifficulty: TextView = itemView.findViewById(R.id.tvSessionDifficulty)
        private val tvTitle: TextView = itemView.findViewById(R.id.tvSessionTitle)
        private val tvMeta: TextView = itemView.findViewById(R.id.tvSessionMeta)
        private val tvStatusChip: TextView = itemView.findViewById(R.id.tvSessionStatusChip)

        fun bind(
            session: PracticeSession,
            progressManager: ProgressManager,
            onClick: (PracticeSession) -> Unit
        ) {
            val ctx = itemView.context
            tvSubjectBadge.text = "${session.examName} • ${session.subjectName}"
            tvDifficulty.text = session.difficulty
            tvTitle.text = session.title

            val isDone = progressManager.isSessionCompleted(session.id)
            val bestAcc = progressManager.getSessionBestAccuracy(session.id)

            val statusLabel = if (isDone && bestAcc >= 0) {
                "Completed (Best: $bestAcc%)"
            } else {
                "Not Attempted"
            }

            tvMeta.text = "${session.questions.size} Questions • ${session.durationMinutes} Mins • $statusLabel"

            if (isDone) {
                tvStatusChip.text = "Retry"
                tvStatusChip.setBackgroundResource(R.drawable.bg_badge_green)
                tvStatusChip.setTextColor(ContextCompat.getColor(ctx, R.color.correct_green))
            } else {
                tvStatusChip.text = "Start"
                tvStatusChip.setBackgroundResource(R.drawable.bg_btn_blue)
                tvStatusChip.setTextColor(ContextCompat.getColor(ctx, R.color.white))
            }

            itemView.setOnClickListener { onClick(session) }
        }
    }
}
