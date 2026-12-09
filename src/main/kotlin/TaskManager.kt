package org.example

class TaskManager {
    val tasks : MutableList<Task> = mutableListOf()
    val taskCount : Int get() = tasks.size

    /** Adds a task with the supplied name and description.
     * @param name the task name
     * @param description the task description
     * @return whether the task was added
     */
    fun addNewTAsk(name : String, description: String) : Boolean {
        val newTask = Task(
            description = description,
            name = name,
        )
        return this.tasks.add(newTask)
    }

    /** Removes the task at the given zero-based index.
     * @param index the zero-based position of the task to remove
     * @return `true` if the task was removed, or `false` if the index is invalid
     */
    fun removeTask(index: Int) : Boolean {
        try {
            this.tasks.removeAt(index)
            return true
        } catch (_: IndexOutOfBoundsException) {
            return false
        }
    }

    /** Replaces the task at the given zero-based index.
     * @param index the zero-based position of the task to replace
     * @param task the replacement task
     * @throws IndexOutOfBoundsException if the index is outside the task list
     */
    fun editTask(index: Int, task: Task) {
        tasks[index] = task
    }

    /** Returns the task at the given zero-based index.
     * @param index the zero-based position of the task to retrieve
     * @return the task at the specified index
     * @throws IndexOutOfBoundsException if the index is outside the task list
     */
    fun getTask(index: Int) : Task {
        return tasks[index]
    }

    /** Prints all tasks with their list positions, names, and descriptions. */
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