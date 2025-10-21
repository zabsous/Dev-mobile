package com.example.exo1td2


import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.ListView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    private object FakeData {
        /**
         * Cette méthode retourne une liste de données de test
         *
         * @return Une liste de tâches
         */
        fun getTasks(): Array<String> {
            return arrayOf(
                "<1> Acheter des piles",
                "<3> Sortir les poubelles",
                "<2> Changer l'ampoule du salon",
                "<2> Inviter Seb",
                "<2> Prendre les billets d'avion",
                "<2> Réserver un hôtel",
                "<1> Payer le loyer",
                "<3> Réparer le mixeur",
                "<2> Mettre à jour l'ordinateur",
                "<1> Programmer l'enregistrement de Dr Who",
                "<2> Acheter du paracétamol",
                "<3> Prendre rendez-vous chez le coiffeur",
                "<2> Sortir le chien",
                "<2> Faire la révision de la voiture",
                "<1> Finir mon TP du jour",
                "<2> Augmenter mon niveau à GW2",
                "<3> Acheter des glaces",
                "<3> S'inscrire au repas de fin d'année",
                "<2> Lire le rapport d'activités",
                "<1> Écrire le bilan",
                "<2> Classer les factures",
                "<3> Peindre la porte de la chambre",
                "<1> Réparer le pneu crevé",
                "<3> Acheter un disque dur",
                "<2> Faire les sauvegardes mensuelles",
                "<3> Prendre des nouvelles des parents",
                "<2> Faire le ménage de mes flux RSS",
                "<1> Corriger les copies",
                "<3> Nettoyer la machine à café",
                "<3> Faire la liste de cadeaux d'anniversaire",
                "<2> Ramener le jeu prêté par David",
                "<3> Emprunter un nouveau livre à la bibliothèque",
                "<2> Renouveler mon abonnement train",
                "<1> Commander un nouveau chèquier",
                "<1> Réservez la baby sitter pour samedi",
                "<1> Appeler pour réserver le restaurant",
                "<3> Changer la voiture de place",
                "<2> Vérifier le niveau d'eau de la chaudière",
                "<1> Renouveler la carte de parking",
                "<2> Sortir le chat de la voisine",
                "<1> Acheter des piles",
                "<3> Sortir les poubelles",
                "<2> Changer l'ampoule du salon",
                "<2> Inviter Seb",
                "<2> Prendre les billets d'avion",
                "<2> Réserver un hôtel",
                "<1> Payer le loyer",
                "<3> Réparer le mixeur",
                "<2> Mettre à jour l'ordinateur",
                "<1> Programmer l'enregistrement de Dr Who",
                "<2> Acheter du paracétamol",
                "<3> Prendre rendez-vous chez le coiffeur",
                "<2> Sortir le chien",
                "<2> Faire la révision de la voiture",
                "<1> Finir mon TP du jour",
                "<2> Augmenter mon niveau à GW2",
                "<3> Acheter des glaces",
                "<3> S'inscrire au repas de fin d'année",
                "<2> Lire le rapport d'activités",
                "<1> Écrire le bilan",
                "<2> Classer les factures",
                "<3> Peindre la porte de la chambre",
                "<1> Réparer le pneu crevé",
                "<3> Acheter un disque dur",
                "<2> Faire les sauvegardes mensuelles",
                "<3> Prendre des nouvelles des parents",
                "<2> Faire le ménage de mes flux RSS",
                "<1> Corriger les copies",
                "<3> Nettoyer la machine à café",
                "<3> Faire la liste de cadeaux d'anniversaire",
                "<2> Ramener le jeu prêté par David",
                "<3> Emprunter un nouveau livre à la bibliothèque",
                "<2> Renouveler mon abonnement train",
                "<1> Commander un nouveau chèquier",
                "<1> Réservez la baby sitter pour samedi",
                "<1> Appeler pour réserver le restaurant",
                "<3> Changer la voiture de place",
                "<2> Vérifier le niveau d'eau de la chaudière",
                "<1> Renouveler la carte de parking",
                "<2> Sortir le chat de la voisine", "<1> Acheter des piles",
                "<3> Sortir les poubelles",
                "<2> Changer l'ampoule du salon",
                "<2> Inviter Seb",
                "<2> Prendre les billets d'avion",
                "<2> Réserver un hôtel",
                "<1> Payer le loyer",
                "<3> Réparer le mixeur",
                "<2> Mettre à jour l'ordinateur",
                "<1> Programmer l'enregistrement de Dr Who",
                "<2> Acheter du paracétamol",
                "<3> Prendre rendez-vous chez le coiffeur",
                "<2> Sortir le chien",
                "<2> Faire la révision de la voiture",
                "<1> Finir mon TP du jour",
                "<2> Augmenter mon niveau à GW2",
                "<3> Acheter des glaces",
                "<3> S'inscrire au repas de fin d'année",
                "<2> Lire le rapport d'activités",
                "<1> Écrire le bilan",
                "<2> Classer les factures",
                "<3> Peindre la porte de la chambre",
                "<1> Réparer le pneu crevé",
                "<3> Acheter un disque dur",
                "<2> Faire les sauvegardes mensuelles",
                "<3> Prendre des nouvelles des parents",
                "<2> Faire le ménage de mes flux RSS",
                "<1> Corriger les copies",
                "<3> Nettoyer la machine à café",
                "<3> Faire la liste de cadeaux d'anniversaire",
                "<2> Ramener le jeu prêté par David",
                "<3> Emprunter un nouveau livre à la bibliothèque",
                "<2> Renouveler mon abonnement train",
                "<1> Commander un nouveau chèquier",
                "<1> Réservez la baby sitter pour samedi",
                "<1> Appeler pour réserver le restaurant",
                "<3> Changer la voiture de place",
                "<2> Vérifier le niveau d'eau de la chaudière",
                "<1> Renouveler la carte de parking",
                "<2> Sortir le chat de la voisine"
            )
        }
    }

    private lateinit var todoList: TextView
    private lateinit var listViewAdapter : MonAdapter


    @SuppressLint("SetTextI18n")
    val childActivityRes = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()) {
            result -> when (result.resultCode) {
        RESULT_OK -> {
            val intent = result.data
            val newTask = intent?.getStringExtra("NEW_TASK")
            listViewAdapter.ajoute(newTask.toString())

        }
        else -> {}
    }}

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_load -> {
                listViewAdapter.setTask(FakeData.getTasks())
                true
            }
            R.id.action_add -> {
                val intent = Intent(this, AddNewTask::class.java)
                childActivityRes.launch(intent)
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val itemTouchHelperCallback = object : ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT) {
            override fun onMove(
                recyclerView: RecyclerView,
                viewHolder: RecyclerView.ViewHolder,
                target: RecyclerView.ViewHolder
            ): Boolean {
                return false // on ne gère pas le déplacement
            }

            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                val position: Int = viewHolder.itemView.tag as Int
                listViewAdapter.supprime(position)
            }
        }
        val m_lv_ma_liste = findViewById<RecyclerView>(R.id.rv_nomprenom)
        m_lv_ma_liste.layoutManager= LinearLayoutManager(this)
        listViewAdapter= MonAdapter(this)
        m_lv_ma_liste.adapter= listViewAdapter
        listViewAdapter.setTask(FakeData.getTasks())
        val itemTouchHelper = ItemTouchHelper(itemTouchHelperCallback)
        itemTouchHelper.attachToRecyclerView(m_lv_ma_liste)
    }
    

}