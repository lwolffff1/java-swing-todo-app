package com.to_do_app;

import java.sql.SQLException;
import java.util.ArrayList;

import com.to_do_app.database.DatabaseInitializer;
import com.to_do_app.taskDAO.TaskDAO;

public class DatabaseConsoleTest {
    public static void main(String[] args) throws SQLException {
        DatabaseInitializer.createTable();
        TaskDAO taskDao = new TaskDAO();

        ToDoItem task = new ToDoItem("Test database task", false);
        taskDao.addTask(task);

        System.out.println("Before delete:");
        printTasks(taskDao.getAllTasks());

        taskDao.deleteTask(1);
        taskDao.updateTaskName(2, "Updated task name");
        System.out.println("After delete:");
        printTasks(taskDao.getAllTasks());
    }

    private static void printTasks(ArrayList<ToDoItem> tasks) {
        System.out.println("===== TASK LIST =====");

        for (ToDoItem item : tasks) {
            System.out.println(
                item.getid() + " | " +
                item.getTitle() + " | " +
                item.IsCompleted()
            );
        }

        System.out.println("=====================");
    }
}
