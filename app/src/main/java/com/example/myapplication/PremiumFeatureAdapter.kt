package com.example.myapplication

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView

class PremiumFeatureAdapter : ListAdapter<PremiumFeature, PremiumFeatureAdapter.ViewHolder>(DiffCallback) {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val icon: ImageView = view.findViewById(R.id.featureIcon)
        val title: TextView = view.findViewById(R.id.featureTitle)
        val description: TextView = view.findViewById(R.id.featureDescription)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_premium_feature, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val feature = getItem(position)
        holder.icon.setImageResource(feature.iconRes)
        holder.title.text = feature.title
        holder.description.text = feature.description
    }

    companion object {
        private val DiffCallback = object : DiffUtil.ItemCallback<PremiumFeature>() {
            override fun areItemsTheSame(oldItem: PremiumFeature, newItem: PremiumFeature): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(oldItem: PremiumFeature, newItem: PremiumFeature): Boolean {
                return oldItem == newItem
            }
        }
    }
}
