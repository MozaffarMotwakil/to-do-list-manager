package com.todolist.controllers;

import com.todolist.model.Task;
import com.todolist.util.*;
import com.todolist.enums.*;

import java.util.Scanner;
import java.time.LocalDate;
import java.time.LocalTime;

public class EditHMI {
    
    public static void editTask(Scanner input) {
        int choice = chooseHowSearch(input);
        if (choice == 1 || choice == 2) {
            // 1 (Search by ID) or 2 (Search by description) no more options.
            EditHMI.validateTask(input, choice);
        } else {
            // come back to home screan cause the user choosed 0.
            HMI.implementationOptions(input);
        }
    }
    
    private static void howSearchOptions() {
        System.out.println(
        "Search for the task you want to edit :\n" +
        "1. Search by ID\n" +
        "2. Search by description\n" +
        "0. Back \n"
        );
    }
    
    public static int chooseHowSearch(Scanner input) {
        EditHMI.howSearchOptions();
        int option = InputUtil.chooseOption(input, 2);
        return option;
    }
    
    /*
    * In case found a task, will display a menu of edit ways.
    * And in case don't found the task will print sorry message and come back to
    * choose a new way to search for a new task or back to main screan.
    */
    private static void validateTask(Scanner input, int howSearch) {
        Task task = searchForTask(input, howSearch);
        if (task != null) {
            excuteEditOptions(input, task);
        } else {
            DisplayHMI.displayExceptionMessage("******* Sorry, The task was not found. *******");
            EditHMI.editTask(input);
        }
    }
    
    private static Task searchForTask(Scanner input, int number) {
        switch (number) {
            case 1 : 
                int id = InputUtil.inputId(input);
                return HMI.toDoListServices.validateId(id);
            case 2 : 
                StringBuilder description = InputUtil.inputDescription(input, false);
                return HMI.toDoListServices.validateDescription(description);
            default : 
                return null;
        }
    }
    
    private static void howEditOptions() {
        System.out.println(
        "Select what you want to edit :\n" +
        "1. Description\n" +
        "2. Status\n" +
        "3. Priority\n" +
        "4. Date\n" + // Date -> 1. Creation date, 2. Due date, 3. Back.
        "5. Time\n" + // Time -> 1. Creation time, 2. Due time, 3. Back.
        "0. Back\n"
        );
    }
    
    private static int chooseHowEdit(Scanner input) {
        EditHMI.howEditOptions();
        int option = InputUtil.chooseOption(input, 5);
        return option;
    }
    
    private static void excuteEditOptions(Scanner input, Task task) {
        int choice = EditHMI.chooseHowEdit(input);
            switch (choice) {
                case 1 :
                    EditHMI.editDescription(input, task);
                    break;
                case 2 :
                    EditHMI.editStatus(input, task);
                    break;
                case 3 :
                    EditHMI.editPriority(input, task);
                    break;
                case 4 :
                    EditHMI.editDateTime(input, task, DateTime.DATE);
                    break;
                case 5 :
                    EditHMI.editDateTime(input, task, DateTime.TIME);
                    break;
                case 0 :
                    // in case the user enter 0 that mean he want come back to search for edit a new task.
                    EditHMI.editTask(input);
                    break;
            }
    }
    
    private static void editDescription(Scanner input, Task task) {
        StringBuilder newDescription = new StringBuilder();
        newDescription = InputUtil.inputDescription(input, true);
        HMI.toDoListServices.updateDescription(task, newDescription);
        System.out.println("\n************** Successful update *************\n");
    }
    
    private static void statusOptions() {
        System.out.println(
        "Select status :\n" +
        "1. Complete\n" +
        "2. Incomplete\n" +
        "0. Back\n" 
        );
    }
    
    private static int chooseStatus(Scanner input) {
        EditHMI.statusOptions();
        int option = InputUtil.chooseOption(input, 2);
        return option;
    }
    
    public static Status chosenStatus(Scanner input) {
        int choice = chooseStatus(input);
        Status status = HMI.toDoListServices.validateStatus(choice);
        return status;
    }
    
    private static void processStatus(Task task, Status status) {
        HMI.toDoListServices.updateStatus(task, status);
        System.out.println("\n************** Successful update *************\n");
    }
    
    public static void editStatus(Scanner input, Task task) {
        Status status = chosenStatus(input);
        if (status != null) {
            processStatus(task, status);
        } else {  
            EditHMI.comeBackToEditOptions(input, task);
        }
    }
    
    private static void editPriority(Scanner input, Task task) {
        // false mean the last option in menu of options it will be "Back" not "Skip".
        Priority priority = AddHMI.checkPriority(input, false);
        if (priority != null) {
            HMI.toDoListServices.updatePriority(task, priority);
            System.out.println("\n************** Successful update *************\n");
        } else {
            EditHMI.comeBackToEditOptions(input, task);
        }
    }
    
    private static void comeBackToEditOptions(Scanner input, Task task) {
        // come back one step cause the user choose 0.
        excuteEditOptions(input, task);
    }
    
    /**
     * Displays options to edit either the creation or due date/time.
     * The state of date or time is either creation or due.
     * @param dateTime Specifies whether to modify the date or the time.
     */
    private static void dateTimeStatusOptions(DateTime dateTime) {
        String dateOrTime = dateTime.equals(DateTime.DATE) ? "date" : "time";
        System.out.println(
        "1. Edit creation " + dateOrTime + "\n" +
        "2. Edit due " + dateOrTime + "\n" +
        "0. Back\n"
        );
    }
    
    private static int chooseDateTimeStatus(Scanner input, DateTime dateTime) {
        EditHMI.dateTimeStatusOptions(dateTime);
        int option = InputUtil.chooseOption(input, 2);
        return option;
    }
    
    private static DateTime choosenDateTimeStatus(Scanner input, DateTime dateTime) {
        int choice = EditHMI.chooseDateTimeStatus(input, dateTime);
        DateTime dateTimeStatus = HMI.toDoListServices.validateDateTimeStatus(choice);
        return dateTimeStatus;
    }
    
    private static Object setDateTime(Scanner input, Task task, DateTime dateTime) {
        Object localDateTime = AddHMI.validateDateTime(input, dateTime);
        if (localDateTime != null) {
            // In case of entering a valid date/time, will return the date/time.
            return localDateTime;
        } else {
            // In the event of an exception, cause entering invalid date/time.
            return null;
        }
    }
    
    private static void editDateTime(Scanner input, Task task, DateTime dateTime) {
        DateTime dateTimeStatus = choosenDateTimeStatus(input, dateTime);
        if (dateTimeStatus != null) {
            /* If the result is not null,it means that either the due date/time
               or creation date/time has been selected for modification. */
            processEditDateTime(input, task, dateTimeStatus, dateTime);
        } else { 
            EditHMI.comeBackToEditOptions(input, task);
        }
    }
    
    private static void processEditDateTime(Scanner input, Task task, DateTime dateTimeStatus, DateTime dateTime) {
        if (dateTime.equals(DateTime.DATE)) {
            processEditDate(input, task, dateTimeStatus);
        } else {
            processEditTime(input, task, dateTimeStatus);
        }
    }
    
    private static void processEditDate(Scanner input, Task task, DateTime dateTimeStatus) {
        LocalDate newLocalDate = (LocalDate) EditHMI.setDateTime(input, task, DateTime.DATE);
        EditHMI.handleDateTime(input, task, newLocalDate, dateTimeStatus, DateTime.DATE);
    }
    
    private static void processEditTime(Scanner input, Task task, DateTime dateTimeStatus) {
        LocalTime newLocalTime = (LocalTime) EditHMI.setDateTime(input, task, DateTime.TIME);
        EditHMI.handleDateTime(input, task, newLocalTime, dateTimeStatus, DateTime.TIME);
    }
    
    private static void handleDateTime(Scanner input, Task task, Object newLocalDateTime, DateTime dateTimeStatus, DateTime dateTime) {
        if (newLocalDateTime != null) {
            EditHMI.updateDateTime(task, newLocalDateTime, dateTimeStatus, dateTime);
        } else {
            /* In case of an exception, the user will be redirected to the option for selecting the date/time
            status to be modified, whether it's the due date/time, creation date/time, or to come back." */
            EditHMI.editDateTime(input, task, dateTime);
        }
    }
    
    private static void updateDateTime(Task task, Object newLocalDateTime, DateTime dateTimeStatus, DateTime dateTime) {
        if (dateTime.equals(DateTime.DATE)) {
            EditHMI.updateDate(task, newLocalDateTime, dateTimeStatus);
        } else {
            EditHMI.updateTime(task, newLocalDateTime, dateTimeStatus);
        }
        System.out.println("\n************** Successful update *************\n");
    }
    
    private static void updateDate(Task task, Object newLocalDateTime, DateTime dateTimeStatus) {
        if (dateTimeStatus.equals(DateTime.CREATION)) {
            HMI.toDoListServices.updateCreationDate(task, (LocalDate) newLocalDateTime);
        } else {
            HMI.toDoListServices.updateDueDate(task, (LocalDate) newLocalDateTime);
        }
    }
    
    private static void updateTime(Task task, Object newLocalDateTime, DateTime dateTimeStatus) {
        if (dateTimeStatus.equals(DateTime.CREATION)) {
            HMI.toDoListServices.updateCreationTime(task, (LocalTime) newLocalDateTime);
        } else {
            HMI.toDoListServices.updateDueTime(task, (LocalTime) newLocalDateTime);
        }
    }
    
}