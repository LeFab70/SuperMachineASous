package com.example.supermachineasous

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView

class StatsAdapter(private val results: List<GameResult>) :
    RecyclerView.Adapter<StatsAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val textId: TextView = view.findViewById(R.id.textId)
        val textMise: TextView = view.findViewById(R.id.textMise)
        val textGain: TextView = view.findViewById(R.id.textGain)
        val textSolde: TextView = view.findViewById(R.id.textSolde)
        val img1: ImageView = view.findViewById(R.id.img1)
        val img2: ImageView = view.findViewById(R.id.img2)
        val img3: ImageView = view.findViewById(R.id.img3)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_game_result, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val result = results[position]

        holder.textId.text = "Coup ${result.id}"
        holder.textMise.text = "Mise: ${result.mise}$"
        holder.textGain.text = "Gain: ${if (result.gain >= 0) "+" else ""}${result.gain}$"
        holder.textSolde.text = "Solde: ${result.nouveauSolde}$"

        holder.img1.setImageResource(result.imageIds[0])
        holder.img2.setImageResource(result.imageIds[1])
        holder.img3.setImageResource(result.imageIds[2])


        val color = if (result.gain > 0) {
            ContextCompat.getColor(holder.itemView.context, R.color.victoire)
        } else {
            ContextCompat.getColor(holder.itemView.context, R.color.defaite)
        }
        holder.itemView.setBackgroundColor(color)
    }

    override fun getItemCount() = results.size
}
