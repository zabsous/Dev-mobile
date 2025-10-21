package com.example.exo1td1

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val editTask = findViewById<EditText>(R.id.editTaskName)
        val btnAdd = findViewById<Button>(R.id.btn)
        val groupbtn = findViewById<RadioGroup>(R.id.radioGroupPriority)
        val texte = editTask.text

        btnAdd.setOnClickListener{
            val selectedId = groupbtn.checkedRadioButtonId
            if(!texte.isEmpty() || selectedId != -1){
                val selectedRadio = findViewById<RadioButton>(selectedId)
                val priority = selectedRadio.text.toString()
                Toast.makeText(this, "tache : $texte , prioriter $priority", Toast.LENGTH_SHORT).show()
            }
            else{
                Toast.makeText(this, "tache vide ou manque de prio", Toast.LENGTH_SHORT).show()
            }
        }
    }

}
