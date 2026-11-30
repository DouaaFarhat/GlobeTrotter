package com.example.globetrotter.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.globetrotter.R
import com.example.globetrotter.models.Review

class ReviewAdapter(private val reviews: List<Review>) :
    RecyclerView.Adapter<ReviewAdapter.ReviewViewHolder>() {

    class ReviewViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgAvatar: ImageView = view.findViewById(R.id.imgReviewerAvatar)
        val tvName: TextView = view.findViewById(R.id.tvReviewerName)
        val tvRole: TextView = view.findViewById(R.id.tvReviewerRole)
        val tvScore: TextView = view.findViewById(R.id.tvReviewerStars)
        val tvComment: TextView = view.findViewById(R.id.tvReviewerComment)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ReviewViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_review_card, parent, false)
        return ReviewViewHolder(view)
    }

    override fun onBindViewHolder(holder: ReviewViewHolder, position: Int) {
        val review = reviews[position]
        if (review.avatarUrl.isNotEmpty()) {
            holder.imgAvatar.load(review.avatarUrl) {
                crossfade(true)
                error(R.drawable.ic_profile_custom)
            }
        } else {
            holder.imgAvatar.setImageResource(R.drawable.ic_profile_custom)
        }
        holder.tvName.text = review.clientName
        holder.tvRole.text = review.clientRole
        holder.tvScore.text = "★★★★★  ${review.rating}"
        holder.tvComment.text = review.comment
    }

    override fun getItemCount(): Int = reviews.size
}