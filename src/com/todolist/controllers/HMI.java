package com.todolist.controllers;

import com.todolist.service.ToDoListServices;
import com.todolist.util.*;
import com.todolist.repository.*;

import java.util.Scanner;

public class HMI {
    public static ToDoListServices toDoListServices;
    private static TaskSave taskSave;
    private static TaskRetrieve taskRetrieve;
    
    static {
        toDoListServices = new ToDoListServices();
        taskSave = new TaskSave();
        taskRetrieve = new TaskRetrieve();
    }
    
    public static void start() {
        Scanner input = new Scanner(System.in);
        System.out.println("****** Welcome in To-Do List Applecation *****\n");
        do {
            // Retrieve the tasks from the file.
            toDoListServices.setTasksList(taskRetrieve.retrieveTasks());
            // The switch statement for choose the option.
            implementationOptions(input);
            // Update and save the tasks in the file after excute any jop.
            taskSave.saveTasks(toDoListServices.getTasksList());
        } while (true);
    }
    
    private static int optionsScreen(Scanner input) {
        System.out.println(
        "1. Add Task\n" +
        "2. Edit Task\n" +
        "3. Delete\n" +
        "4. Search\n" +
        "5. Display\n" +
        "0. Exit\n"
        );
        return InputUtil.chooseOption(input, 5);
    }
    
    public static void implementationOptions(Scanner input) {
        switch (optionsScreen(input)) {
                case 1 :
                    AddHMI.addTask(input);
                    // Update and save the count of the Tasks in the file after add a new task.
                    taskSave.savaTheCounterOfTask();
                    break;
                case 2 :
                    EditHMI.editTask(input);
                    break;
                case 3 :
                    DeleteHMI.delete(input);
                    break;
                case 4 :
                    SearchHMI.search(input);
                    break;
                case 5 :
                    DisplayHMI.display(input);
                    break;
                case 0 :
                    System.exit(0);
            }
    }
}