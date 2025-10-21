package com.example.exo1td2

import android.content.Context
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class MonAdapter(val context: Context) : RecyclerView.Adapter<MonAdapter.MonViewHolder>() {
    // Classe imbriquée pour gérer la création de ViewHolders
    private var listePersonnes : ArrayList<String> = ArrayList<String>()

    class MonViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView)
    {
        val tv_champ2 = itemView.findViewById<TextView>(R.id.tv_champ2)
        val viewPriorite: View = itemView.findViewById(R.id.view_priorite)
    }

    override fun getItemCount(): Int {
        return listePersonnes.size
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MonViewHolder {
        val view =  LayoutInflater.from(context).inflate(R.layout.ligne, parent, false)
        return MonViewHolder(view)
    }
    override fun onBindViewHolder(holder: MonViewHolder, position: Int) {
        val item = listePersonnes[position]
        holder.tv_champ2.text = item.substring(3)
        val tache = item[1]
        val background = holder.viewPriorite.background as GradientDrawable
        when (tache) {
            '1' -> background.setColor(Color.RED)
            '2' -> background.setColor(Color.YELLOW)
            '3' -> background.setColor(Color.GREEN)
        }
        holder.itemView.tag = position

    }
    fun ajoute(vale : String) {
        listePersonnes.add(vale)
        notifyItemInserted(listePersonnes.size-1)
    }

    fun setTask(NewTasks : Array<String>){
        listePersonnes.clear()
        listePersonnes.addAll(NewTasks)
        notifyDataSetChanged()
    }

    fun supprime(position : Int) {
        listePersonnes.removeAt(position)
        notifyItemRemoved(position)
    }
}