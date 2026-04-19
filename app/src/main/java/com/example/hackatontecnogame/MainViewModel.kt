package com.example.hackatontecnogame

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

data class ReportedIssue(
    val id: Int,
    val title: String,
    val category: String,
    val description: String,
    val date: String,
    val status: String,
    val points: String? = null
)

class MainViewModel : ViewModel() {
    var userPoints by mutableStateOf(2450)
    
    val reportedIssues = mutableStateListOf(
        ReportedIssue(1, "Buraco na rua", "Zeladoria", "Buraco grande na Av. Paulista", "15/04/2026", "Concluído", "+50 pts"),
        ReportedIssue(2, "Poste apagado", "Zeladoria", "Poste sem luz há 3 dias", "17/04/2026", "Em análise"),
        ReportedIssue(3, "Lixo acumulado", "Zeladoria", "Acúmulo de lixo orgânico na calçada", "16/04/2026", "Concluído", "+30 pts")
    )

    fun addIssue(title: String, category: String, description: String) {
        reportedIssues.add(0, ReportedIssue(
            id = reportedIssues.size + 1,
            title = title,
            category = category,
            description = description,
            date = "Hoje",
            status = "Em análise"
        ))
    }

    fun addPoints(amount: Int) {
        userPoints += amount
    }

    fun updateIssueStatus(id: Int, newStatus: String) {
        val index = reportedIssues.indexOfFirst { it.id == id }
        if (index != -1) {
            val issue = reportedIssues[index]
            reportedIssues[index] = issue.copy(status = newStatus)
        }
    }
}
