package com.example.quanlynhatro

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PropertyAdapter(private val propertyList: List<Property>) :
    RecyclerView.Adapter<PropertyAdapter.PropertyViewHolder>() {


    class PropertyViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgProperty: ImageView = itemView.findViewById(R.id.imgProperty)
        val tvVipLabel: TextView = itemView.findViewById(R.id.tvVipLabel)
        val tvTitle: TextView = itemView.findViewById(R.id.tvTitle)
        val tvPrice: TextView = itemView.findViewById(R.id.tvPrice)
        val tvAddress: TextView = itemView.findViewById(R.id.tvAddress)
    }

    // 2. Nạp giao diện từ file XML
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PropertyViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_property, parent, false)
        return PropertyViewHolder(view)
    }


    override fun onBindViewHolder(holder: PropertyViewHolder, position: Int) {
        val item = propertyList[position]
        holder.tvTitle.text = item.title
        holder.tvPrice.text = item.price
        holder.tvAddress.text = item.address
        holder.imgProperty.setImageResource(item.imageResId)


        if (item.isVip) {
            holder.tvVipLabel.visibility = View.VISIBLE
        } else {
            holder.tvVipLabel.visibility = View.GONE
        }
    }

    override fun getItemCount(): Int = propertyList.size
}