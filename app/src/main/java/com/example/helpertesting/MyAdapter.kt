package com.example.helpertesting

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class MyAdapter(
    private val items: List<String>
) : RecyclerView.Adapter<MyAdapter.MyViewHolder>() {

    private val selectedItems = mutableSetOf<Int>()

    inner class MyViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val checkBox: CheckBox = itemView.findViewById(R.id.checkBox)
        val txtTitle: TextView = itemView.findViewById(R.id.txtTitle)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_row, parent, false)
        return MyViewHolder(view)
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        holder.txtTitle.text = items[position]

        // set check state
        holder.checkBox.isChecked = selectedItems.contains(position)

        // handle clicks on whole row
        holder.itemView.setOnClickListener {
            toggleSelection(position)
        }

        // handle direct checkbox click
        holder.checkBox.setOnClickListener {
            toggleSelection(position)
        }
    }

    private fun toggleSelection(position: Int) {
        if (selectedItems.contains(position)) {
            selectedItems.remove(position)
        } else {
            selectedItems.add(position)
        }
        notifyItemChanged(position)
    }

    override fun getItemCount(): Int = items.size

    fun getSelectedItems(): List<String> =
        selectedItems.map { items[it] }
}
