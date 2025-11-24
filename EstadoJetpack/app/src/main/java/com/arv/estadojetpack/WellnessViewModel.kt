package com.arv.estadojetpack

import androidx.lifecycle.ViewModel

data class WellnessTask(val id: Int, val label: String, var checked:
Boolean = false)
class WellnessViewModel : ViewModel() {
    fun changeTaskChecked(item: WellnessTask, checked: Boolean) =
        _tasks.find { it.id == item.id }?.let { task ->
            task.checked = checked
        }
}