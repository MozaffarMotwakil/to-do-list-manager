package com.todolist.controllers;

import com.todolist.model.Task;
import com.todolist.util.InputUtil;

import java.util.Scanner;
import java.util.ArrayList;

public class DisplayHMI {
    public static void display(Scanner input) {
        DisplayHMI.implementionOptions(input);
    }
    
    private static void displayOptions() {
        System.out.println(
        "1. Display all tasks\n" +
        "0. Back\n"
        );
    }
    
    private static int chooseDisplayOption(Scanner input) {
        DisplayHMI.displayOptions();
        int option = InputUtil.chooseOption(input, 2);
        return option;
    }
    
    private static void implementionOptions(Scanner input) {
        int choice = chooseDisplayOption(input);
        switch (choice) {
            case 1 :
                DisplayHMI.displayAllTasks();
                break;
            case 0 :
                // Come back to home screan.
                HMI.implementationOptions(input);
        }
    }
    
    private static void displayAllTasks() {
        ArrayList<Task> tasksList = HMI.toDoListServices.getTasksList();
        DisplayHMI.displayTasksList(tasksList);
    }
    
    public static void displayTasksList(ArrayList<Task> tasks) {
        if (tasks != null && tasks.size() != 0) {
            DisplayHMI.printTasksList(tasks);
        } else {
            DisplayHMI.displayExceptionMessage("**** Sorry, There are no tasks available ****");
        }
    }
    
    private static void printTasksList(ArrayList<Task> tasks) {
        int counter = 1;
        System.out.println("Available tasks :");
        for (Task task : tasks) {
            System.out.printf("%d. %s.\n", counter++, task.getShortInformation());
        }
        System.out.println("\n************* Successful display *************\n");
    }
    
    public static void displayExceptionMessage(String message) {
        System.out.println(message);
        DisplayHMI.starsLine();
    }
    
    public static void starsLine() {
        System.out.println("\n**********************************************\n");
    }
}