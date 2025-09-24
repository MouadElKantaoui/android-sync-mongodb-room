package com.example.projetsyncapp.repository

import com.example.projetsyncapp.data.local.Project
import com.example.projetsyncapp.data.local.ProjectDao
import com.example.projetsyncapp.data.remote.RetrofitInstance

class ProjectRepository(private val dao: ProjectDao) {

    suspend fun getProjectFromApi(id: String): Project {
        return RetrofitInstance.api.getProjectById(id)
    }

    suspend fun getProjectFromLocal(id: String): Project? {
        return dao.getProjectById(id)
    }

    suspend fun insertProject(project: Project) {
        dao.insertProject(project)
    }
}
