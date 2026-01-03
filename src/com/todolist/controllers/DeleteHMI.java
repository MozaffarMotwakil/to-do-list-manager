package com.todolist.controllers;

import com.todolist.model.Task;
import com.todolist.util.*;

import java.util.Scanner;

public class DeleteHMI {
    
    public static void delete(Scanner input) {
        int option = DeleteHMI.chooseDeleteWay(input);
        switch (option) {
            case 1 :
                DeleteHMI.deleteOneTask(input);
                break;
            case 2 :
                DeleteHMI.deleteAllTasks(input);
                break;
            case 0 :
                HMI.implementationOptions(input);
                break;
        }
    }
    
    private static void displayDeleteWays() {
        System.out.println(
        "1. Delete one task\n" +
        "2. Delete all tasks\n" +
        "0. Back\n"
        );
    }
    
    private static int chooseDeleteWay(Scanner input) {
        DeleteHMI.displayDeleteWays();
        int option = InputUtil.chooseOption(input, 2);
        return option;
    }
    
    private static void deleteOneTask(Scanner input) {
        if (!HMI.toDoListServices.isListEmpty()) {
            int id = InputUtil.inputId(input);
            Task task = HMI.toDoListServices.validateId(id);
            DeleteHMI.processDelete(input, task);
        } else {
            DeleteHMI.listEmptyException();
        }
        
    }
    
    private static void processDelete(Scanner input, Task task) {
        if (task != null) {
            int choice = chooseDeleteOrNo(input, true);
            DeleteHMI.checkDeleteOrNo(input, task, choice, true);
        } else {
            DisplayHMI.displayExceptionMessage("**** Sorry, There is no task with this id ****");
        }
    }
    
    private static void checkDeleteOrNo(Scanner input, Task task, int choice, boolean isOne) {
        if (choice == 1) {
            if (isOne) {
                HMI.toDoListServices.removeTask(task);
            } else {
                HMI.toDoListServices.removeAllTasks();
            }
            System.out.println("\n************* Successful deleted *************\n");
        } else {
            DeleteHMI.delete(input);
        }
    }
    
    private static void deleteAllTasks(Scanner input) {
        if (!HMI.toDoListServices.isListEmpty()) {
            int choice = DeleteHMI.chooseDeleteOrNo(input, false);
            DeleteHMI.checkDeleteOrNo(input, null, choice, false);
        } else {
            DeleteHMI.listEmptyException();
        }
    }
    
    private static void DeleteOrNo() {
        System.out.println(
        "Are you sure you want to delete?\n" +
        "1. Yes\n" +
        "2. No, and back\n"
        );
    }
    
    private static void displayDeleteOrNo(boolean isOne) {
        if (isOne) {
            DeleteHMI.warningDeleteOneTask();
        } else {
            DeleteHMI.warningDeleteAllTasks();
        }
        DeleteHMI.DeleteOrNo();
    }
    
    private static int chooseDeleteOrNo(Scanner input, boolean isOne) {
        DeleteHMI.displayDeleteOrNo(isOne);
        int choice = InputUtil.chooseOption(input, 2);
        return choice;
    }
    
    private static void warningDeleteAllTasks() {
        DisplayHMI.displayExceptionMessage(
        "Warning :\n" +
        "* You will not be able to retrive tasks again.\n" +
        "* The tasks count will not be returned from 0."
        );
    }
    
    private static void warningDeleteOneTask() {
        DisplayHMI.displayExceptionMessage(
        "Warning :\n" +
        "You will not be able to retrive the task again"
        );
    }
    
    private static void listEmptyException() {
        DisplayHMI.displayExceptionMessage("**** Sorry, There are no tasks available ****");
    }
    
}