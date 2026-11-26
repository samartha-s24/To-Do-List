# To-Do List

A simple desktop to-do list application built with Java Swing. It allows users to add, complete, and delete tasks through a graphical interface.

## Features

- Add a new task
- Mark a selected task as completed
- Delete a selected task
- Prevent empty tasks from being added
- Display validation messages for invalid actions

## Requirements

- Java Development Kit (JDK) 8 or later
- A desktop environment with Java Swing support

## Getting Started

### 1. Compile the application

Open a terminal in the project directory and run:

```bash
javac ToDoList.java
```

### 2. Run the application

```bash
java ToDoList
```

## How to Use

1. Enter a task in the text field.
2. Click **Add Task** to add it to the list.
3. Select a task and click **Complete Task** to mark it as completed.
4. Select a task and click **Delete Task** to remove it.

## Project Structure

```text
ToDoList.java  # Java Swing application source code
README.md      # Project documentation
```

## Example

```text
Buy groceries
Submit assignment (Completed)
Call the dentist
```

## Notes

- Tasks are stored in memory for the duration of the application session.
- Tasks are not saved after the application window is closed.
