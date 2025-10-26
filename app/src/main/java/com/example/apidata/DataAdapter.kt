package com.example.apidata

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class DataAdapter(private val listItem: ArrayList<DataItemModel>): RecyclerView.Adapter<DataAdapter.DataViewHolder>() {

    class DataViewHolder(itemview: View): RecyclerView.ViewHolder(itemview) {
        val title = itemview.findViewById<TextView>(R.id.title)
        val price = itemview.findViewById<TextView>(R.id.price)
        val image = itemview.findViewById<ImageView>(R.id.imageView)

    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): DataAdapter.DataViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_design,parent,false)
        return DataViewHolder(view)

    }

    override fun onBindViewHolder(holder: DataAdapter.DataViewHolder, position: Int) {
        val data = listItem[position]
        holder.title.text = data.title
        holder.price.text = "$${data.price}"

    }

    override fun getItemCount(): Int {
        return listItem.size
    }
}