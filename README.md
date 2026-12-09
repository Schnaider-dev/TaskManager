# Overview

This project is a command-line task manager written in Kotlin. Users can add tasks with a name and description, list tasks, edit a task, and remove a task. Tasks are kept in memory while the program is running.

I built this project to develop my software engineering skills by practicing Kotlin in a working application. It helped me learn to use Kotlin data classes, classes, functions, mutable lists, nullability, loops, and `when` expressions.

The demonstration shows the task manager running and walks through the `Task` data class, the `TaskManager`, the main menu, and the task operations.

[Software Demo Video](https://youtu.be/OcZr6yeGMfE)

# Development Environment

The project is set up as a Kotlin/JVM application and uses Maven to build it. The Maven configuration specifies Kotlin 2.4.21 and targets JVM 1.8.

The application uses the Kotlin standard library. The Maven configuration also includes Kotlin test and JUnit 5 dependencies for testing.

# Useful Websites

- [Kotlin Official Website](https://kotlinlang.org/)
- [Kotlin (programming language) — Wikipedia](https://en.wikipedia.org/wiki/Kotlin_(programming_language))
- [Full 2025 Kotlin Crash Course for Beginners — Philipp Lackner](https://www.youtube.com/watch?v=dzUc9vrsldM&t=1810s)

# Future Work

- Save tasks to a file so they remain available after the program closes.
- Add automated tests for task creation, editing, removal, and invalid task indexes.
- Make console input and cancellation behavior more consistent.
