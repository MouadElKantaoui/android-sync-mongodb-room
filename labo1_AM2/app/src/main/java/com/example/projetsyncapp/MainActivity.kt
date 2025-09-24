package com.example.projetsyncapp

import android.os.Bundle
import android.widget.*
import androidx.activity.ComponentActivity
import androidx.lifecycle.ViewModelProvider
import com.example.projetsyncapp.data.local.Project
import com.example.projetsyncapp.data.local.ProjectDatabase
import com.example.projetsyncapp.repository.ProjectRepository
import com.example.projetsyncapp.ui.theme.ProjectViewModel
import com.example.projetsyncapp.ui.theme.ProjectViewModelFactory

class MainActivity : ComponentActivity() {

    private lateinit var editTextId: EditText
    private lateinit var textTitle: TextView
    private lateinit var textProgress: TextView
    private lateinit var textDeadline: TextView

    private lateinit var buttonApi: Button
    private lateinit var buttonLocal: Button
    private lateinit var buttonInsert: Button

    private lateinit var viewModel: ProjectViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialiser la base de données, le repository et le viewModel
        val dao = ProjectDatabase.getDatabase(this).projectDao()
        val repository = ProjectRepository(dao)
        val factory = ProjectViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[ProjectViewModel::class.java]

        // Lier les composants de l'interface
        editTextId = findViewById(R.id.editTextId)
        textTitle = findViewById(R.id.textTitle)
        textProgress = findViewById(R.id.textProgress)
        textDeadline = findViewById(R.id.textDeadline)

        buttonApi = findViewById(R.id.buttonApi)
        buttonLocal = findViewById(R.id.buttonLocal)
        buttonInsert = findViewById(R.id.buttonInsert)

        // Actions des boutons
        buttonApi.setOnClickListener {
            val id = editTextId.text.toString()
            viewModel.getProjectFromApi(id)
            afficherProjet()
        }

        buttonLocal.setOnClickListener {
            val id = editTextId.text.toString()
            viewModel.getProjectFromLocal(id)
            afficherProjet()
        }

        buttonInsert.setOnClickListener {
            val currentProject = viewModel.currentProject
            if (currentProject != null) {
                viewModel.insertProject(currentProject)
                Toast.makeText(this, "Projet inséré localement", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Aucun projet à insérer", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun afficherProjet() {
        val project = viewModel.currentProject
        if (project != null) {
            textTitle.text = "Titre : ${project.title}"
            textProgress.text = "Progression : ${project.progress}%"
            textDeadline.text = "Date limite : ${project.deadline}"
        } else {
            textTitle.text = "Projet non trouvé"
            textProgress.text = ""
            textDeadline.text = ""
        }
    }
}
