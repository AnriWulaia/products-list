package com.example.davaleba3

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class FoodAdapter(
    private val list: List<FoodProduct>,
    private val onClick: (FoodProduct) -> Unit
) : RecyclerView.Adapter<FoodAdapter.FoodViewHolder>() {

    inner class FoodViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val name: TextView = view.findViewById(R.id.prName)
        val description: TextView = view.findViewById(R.id.prDescription)
        val price: TextView = view.findViewById(R.id.prPrice)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FoodViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_food, parent, false)
        return FoodViewHolder(view)
    }

    override fun onBindViewHolder(holder: FoodViewHolder, position: Int) {
        val food = list[position]

        holder.name.text = food.name
        holder.description.text = food.description
        holder.price.text = "${food.price} ₾"

        holder.itemView.setOnClickListener {
            onClick(food)
        }
    }

    override fun getItemCount() = list.size
}
