package com.todolist.controllers;

import com.todolist.util.InputUtil;
import com.todolist.enums.*;
import com.todolist.model.Task;

import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;

public class SearchHMI {
    public static void search(Scanner input) {
        SearchHMI.implementionOptions(input);
    }
    
    private static void searchOptions() {
        System.out.println(
        "Enter the search way you want:\n" +
        "1. Search by ID\n" +
        "2. Search by description\n" +
        "3. Search by priority\n" +
        "4. Search by status\n" +
        "5. Search by date\n" +
        "0. Back \n"
        );
    }
    
    private static int chooseSearchOption(Scanner input) {
        SearchHMI.searchOptions();
        int option = InputUtil.chooseOption(input, 6);
        return option;
    }
    
    private static void implementionOptions(Scanner input) {
        int choice = chooseSearchOption(input);
        switch (choice) {
            case 1 :
                SearchHMI.searchById(input);
                break;
            case 2 :
                SearchHMI.searchByDescription(input);
                break;
            case 3 :
                SearchHMI.searchByPriority(input);
                break;
            case 4 :
                SearchHMI.searchByStatus(input);
                break;
            case 5 :
                SearchHMI.searchByDateTime(input, DateTime.DATE);
                break;
            case 0 :
                // Come back to home screan.
                HMI.implementationOptions(input);
                break;
        }
    }
    
    private static void searchById(Scanner input) {
        int id = InputUtil.inputId(input);
        if (HMI.toDoListServices.validateId(id) != null) {
            HMI.toDoListServices.validateId(id).displayInformation();
            System.out.println("\n************* Successful display *************\n");
        } else { 
            // if we don't' have a task in this id.
            DisplayHMI.displayExceptionMessage("**** Sorry, There is no task with this id ****");
        }
    }
    
    private static void searchByDescription(Scanner input) {
        StringBuilder description = InputUtil.inputDescription(input, false);
        if (HMI.toDoListServices.validateDescription(description) != null) {
            HMI.toDoListServices.validateDescription(description).displayInformation();
            System.out.println("\n************* Successful display *************\n");
        } else { 
            // if we don't have a task in this description.
            DisplayHMI.displayExceptionMessage("-Sorry, There is no task with this description");
        }
    }
    
    private static void searchByStatus(Scanner input) {
        Status status = EditHMI.chosenStatus(input);
        if (status != null ) {
            ArrayList<Task> specificStatusTasks = HMI.toDoListServices.getTasksByStatus(status);
            if (specificStatusTasks != null) {
                DisplayHMI.displayTasksList(specificStatusTasks);
            } else { 
                // in case the lest is empty or no tasks in choosen status.
                DisplayHMI.displayExceptionMessage("**** Sorry, There are no tasks available ****");
            }
        } else {
            SearchHMI.comeBackToSearchOptions(input);
        }
    }
    
    private static void searchByPriority(Scanner input) {
        Priority priority = AddHMI.checkPriority(input, false); // false mean the last option it will be "Back".
        if (priority != null) {
            ArrayList<Task> specificPriorityTasks = HMI.toDoListServices.getTasksByPriority(priority);
            if (specificPriorityTasks != null) {
                DisplayHMI.displayTasksList(specificPriorityTasks);
            } else { 
                // in case the lest is empty or no tasks in choosen priority.
                DisplayHMI.displayExceptionMessage("**** Sorry, There are no tasks available ****");
            }
        } else {
            SearchHMI.comeBackToSearchOptions(input);
        }
    }
    
    private static void searchByDateTime(Scanner input, DateTime dateTime) {
        LocalDate date = (LocalDate) AddHMI.validateDateTime(input, dateTime);
        if (date != null) {
            ArrayList<Task> specificDateTasks = HMI.toDoListServices.getTasksByDate(date);
            if (specificDateTasks != null) {
                DisplayHMI.displayTasksList(specificDateTasks);
            } else { 
                // in case the lest is empty or no tasks in this specific date.
                DisplayHMI.displayExceptionMessage("**** Sorry, There are no tasks available ****");
            }
        } else {
            SearchHMI.comeBackToSearchOptions(input);
        }
    }
    
    private static void comeBackToSearchOptions(Scanner input) {
        // come back one step to search list cause the user choose 0.
        SearchHMI.implementionOptions(input);
    }
    
}