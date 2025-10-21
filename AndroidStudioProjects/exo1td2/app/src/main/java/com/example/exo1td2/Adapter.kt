package com.example.exo1td2

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView


class Adapter (private val context : Context): BaseAdapter() {

    private var listePersonnes : ArrayList<String> = ArrayList<String>()

    override fun getCount(): Int {
        return listePersonnes.size
    }
    override fun getItem(position: Int): String {
        return listePersonnes[position]
    }
    override fun getItemId(position: Int): Long {
        return position.toLong()
    }
    override fun getView(position: Int, convertView: View?, vGroup: ViewGroup?): View {
        var maView: View? = convertView
        if (maView == null) {
            // Gonflage de la vue
            maView = LayoutInflater.from(context).inflate(R.layout.ligne, vGroup, false)
        }
        // Affectation des valeurs aux champs
        val champ1 = maView!!.findViewById<TextView>(R.id.tv_champ1)
        val champ2 = maView.findViewById<TextView>(R.id.tv_champ2)
        champ1.text = getItem(position)[1].toString()
        champ2.text = getItem(position).substring(3)
        return maView
    }
    fun ajoute(valeur : String) {
        listePersonnes.add(valeur)
        notifyDataSetChanged()
    }
    fun setTask(NewTasks : Array<String>){
        listePersonnes.clear()
        listePersonnes.addAll(NewTasks)
        notifyDataSetChanged()
    }
    fun supprime(position: Int) {
        if (position >= 0 && position < listePersonnes.size) {
            listePersonnes.removeAt(position)
            notifyDataSetChanged()
        }
    }

}