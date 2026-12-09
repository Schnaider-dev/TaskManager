import org.example.Task
import org.example.TaskManager

var flashMessage : String? = null

/** Runs the interactive task manager menu until the user chooses to quit. */
fun main() {
    var isRunning = true

    val manager = TaskManager()
   do {
       clearTerminal()
       if (flashMessage != null) showFlashMessage()
       showMenu()
       print("Choose an option (1-5): ")
       when(readlnOrNull()) {

           "1" -> {
               clearTerminal()
               print("Enter a task name: ")
               val name = readlnOrNull()

               if (name.isNullOrBlank()) {
                   flashMessage = "Task name cannot be blank. Please enter a name."
                   continue
               }
               print("Enter a task description: ")
               val description = readlnOrNull()

               if (description.isNullOrBlank()) {
                   flashMessage = "Task description cannot be blank. Please enter a description."
                   continue
               }
               val isSuccess = manager.addNewTAsk(name = name, description = description)
               if (!isSuccess) {
                   flashMessage = "Could not add the task. Please try again."
                   continue
               }
               flashMessage = "Task added successfully."
               continue
           }
           "2" -> {
               clearTerminal()
               if (manager.taskCount == 0) {
                   flashMessage = "No tasks available yet."
                   continue
               }

               manager.listTask()
               println()
               print("Press Enter to return to the menu...")
               readlnOrNull()
           }
           "3" -> {
               var proceed = false
               do {
                   clearTerminal()
                   if(flashMessage != null) showFlashMessage()

                    if (manager.taskCount == 0) {
                        flashMessage = "No tasks available yet."
                        proceed = true
                        continue
                    }

                   manager.listTask()
                   println()
                   println("Enter the number of the task you want to edit.")
                   print("Press Enter to return to the menu: ")
                   val input = readln()
                   if (input.isBlank()) {
                       proceed = true
                       continue
                   }
                   val taskIndex = input.toIntOrNull()
                   if (taskIndex == null) {
                       flashMessage = "Invalid input. Input must be an integer or a positive integer."
                       continue
                   }

                   val isValidIndex = taskIndex > 0 && taskIndex < manager.taskCount + 1
                   if (!isValidIndex) {
                       flashMessage = "Invalid task number. Please choose a number from the list."
                       continue

                   }

                   val task = manager.getTask(index = taskIndex -1)

                   clearTerminal()
                   println("Name: ${task.name}")
                   println("Description: ${task.description}")
                   println()
                   
                   println("To cancel editing, press Enter at both prompts below.")
                   print("Enter a new name, or press Enter to keep the current name: ")
                   val newName = readlnOrNull()
                   print("Enter a new description, or press Enter to keep the current description: ")
                   val newDescription = readlnOrNull()

                   if(newName.isNullOrBlank() && newDescription.isNullOrBlank()) {
                       proceed = true
                       continue
                   }

                   val updatedName = if(newName.isNullOrBlank()) task.name else newName
                   val updatedDescription = if(newDescription.isNullOrBlank()) task.description else newDescription
                   
                   if(updatedName.isNotBlank() && updatedDescription.isNotBlank()) {
                       val newTask = Task(name = updatedName, description = updatedDescription)
                       flashMessage = "Task update was successful"
                       manager.editTask(taskIndex - 1, newTask)
                       proceed = true
                       continue
                   }
                   
               }while(!proceed)
           }
           "4" -> {
               var proceed = false
               do {
                   clearTerminal()
                   if (flashMessage != null) showFlashMessage()

                   if (manager.taskCount == 0) {
                        flashMessage = "No tasks available yet."
                        proceed = true
                        continue
                   }

                   manager.listTask()
                   println()
                   println("Enter the number of the task you want to remove.")
                   print("Or press Enter to return to the menu: ")
                   val input = readln()

                   val taskIndex = when {
                       input.isBlank() -> -1
                       input.toIntOrNull() != null -> {input.toInt()}
                       else -> null
                   }

                   if (taskIndex == null) {
                       flashMessage = "Invalid input. Input must be an integer or a positive integer."
                       continue

                   }

                   if(taskIndex < 0) {
                       proceed = true
                       continue
                   }

                   val isValidIndex = taskIndex > 0 && taskIndex < manager.taskCount + 1
                   if (!isValidIndex) {
                       flashMessage = "Invalid task number. Please choose a number from the list."
                       continue
                   }

                   val isRemoved = manager.removeTask(taskIndex-1)
                   if(!isRemoved) {
                       flashMessage = "Task removal failed!"
                       continue
                   }

                   flashMessage = "Task removed successfully."
                    proceed = true
                   continue
               }while(!proceed)
           }
           "5" -> isRunning = false
       }
   } while (isRunning)
}

/** Prints the numbered options available in the main menu. */
fun showMenu() {
    val menu : List<String> = listOf("Add Task", "List Tasks", "Edit Task", "Remove Task", "Quit")
    println("TASK MANAGER")
    for ((index, menuItem) in menu.withIndex()) {
        println("${index + 1}. $menuItem")
    }
}

/** Displays the pending flash message, waits for acknowledgement, and clears it. */
fun showFlashMessage() {
    println(flashMessage)
    println()
    print("Press Enter to continue...")
    readln()
    flashMessage = null
    clearTerminal()
}

/** Clears the terminal using ANSI escape sequences. */
fun clearTerminal() {
    print("\u001B[2J\u001B[H")
    System.out.flush()
}
