package com.example.projetsyncapp.ui.theme

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projetsyncapp.repository.ProjectRepository
import com.example.projetsyncapp.data.local.Project
import kotlinx.coroutines.launch

class ProjectViewModel(private val repository: ProjectRepository) : ViewModel() {

    var currentProject: Project? = null
        private set

    fun getProjectFromApi(id: String) {
        viewModelScope.launch {
            try {
                currentProject = repository.getProjectFromApi(id)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun getProjectFromLocal(id: String) {
        viewModelScope.launch {
            try {
                currentProject = repository.getProjectFromLocal(id)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun insertProject(project: Project) {
        viewModelScope.launch {
            try {
                repository.insertProject(project)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
