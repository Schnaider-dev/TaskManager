package org.example

class TaskManager {
    val tasks : MutableList<Task> = mutableListOf()
    val taskCount : Int get() = tasks.size

    fun addNewTAsk(name : String, description: String) : Boolean {
        val newTask = Task(
            description = description,
            name = name,
        )
        return this.tasks.add(newTask)
    }

    fun removeTask(index: Int) : Boolean {
        try {
            this.tasks.removeAt(index)
            return true
        } catch (_: IndexOutOfBoundsException) {
            return false
        }
    }

    fun editTask(index: Int, task: Task) {
        tasks[index] = task
    }

    fun getTask(index: Int) : Task {
        return tasks[index]
    }

    fun listTask() {
        println("${" ".repeat(20)}MY TASKS ($taskCount)")
        println("%-4s | %-20s | %s".format("#", "Name", "Description"))
        println("-".repeat(4) + "-+-" + "-".repeat(20) + "-+-" + "-".repeat(40))
        for ((index, task) in this.tasks.withIndex()) {
            println("%-4s | %-20s | %s".format(index+1, task.name, task.description))
            println("-".repeat(70))
        }
    }
}