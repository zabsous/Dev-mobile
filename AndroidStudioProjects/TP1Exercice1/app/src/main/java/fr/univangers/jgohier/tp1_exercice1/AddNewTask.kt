package fr.univangers.jgohier.tp1_exercice1

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AddNewTask : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_new_task)

        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val radioHigh = findViewById<RadioButton>(R.id.rb_high)
        val radioMedium = findViewById<RadioButton>(R.id.rb_medium)
        val radioLow = findViewById<RadioButton>(R.id.rb_low)

        radioLow.isChecked = true
        Log.d(tag, "Initial states -> High: ${radioHigh.isChecked}, Medium: ${radioMedium.isChecked}, Low: ${radioLow.isChecked}")

        radioHigh.setOnClickListener {
            radioLow.isChecked = false
            radioMedium.isChecked = false

            this.currentChecked = radioHigh
            Log.d(tag, "Radio High clicked")
        }

        radioMedium.setOnClickListener {
            radioLow.isChecked = false
            radioHigh.isChecked = false

            this.currentChecked = radioMedium
            Log.d(tag, "Radio Medium clicked")
        }

        radioLow.setOnClickListener {
            radioHigh.isChecked = false
            radioMedium.isChecked = false

            this.currentChecked = radioLow

            Log.d(tag, "Radio Low clicked")
        }

        val addButton = findViewById<Button>(R.id.b_addTask)

        addButton.setOnClickListener {
            this.addTask()
            Log.d(tag, "Radio High clicked")
        }

        val cancelButton = findViewById<Button>(R.id.b_canceltask)

        cancelButton.setOnClickListener {
            finish()
        }
    }

    private var currentChecked: RadioButton? = null
    private val tag = "MainActivity"

    fun addTask() {
        var flag = false
        val taskName = findViewById<EditText>(R.id.et_taskName).text.toString()
        val priority = currentChecked?.tag?.toString()

        Log.d(tag, "Task name: $taskName")
        Log.d(tag, "Selected priority: $priority")

        val messageToast = when {
            priority == null -> {
                Log.d(tag, "No priority selected")

                "You must choose a priority!"
            }
            taskName.isEmpty() -> {
                Log.d(tag, "No task name entered")
                "You must enter a task name!"
            }
            else -> {
                Log.d(tag, "Task added -> Name: $taskName, Priority: $priority")
                flag = true
                "Task: $taskName\nPriority: $priority"

            }
        }

        Toast.makeText(this@AddNewTask, messageToast, Toast.LENGTH_SHORT).show()

        if(flag){
            val returnIntent = Intent()
            returnIntent.putExtra("NEW_TASK", "<$priority> $taskName")

            setResult(RESULT_OK,returnIntent)

            finish()
        }


    }
}