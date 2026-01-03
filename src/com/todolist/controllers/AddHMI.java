package com.todolist.controllers;

import com.todolist.util.*;
import com.todolist.enums.*;

import java.util.Scanner;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.DateTimeException;

public class AddHMI {
    
    public static void addTask(Scanner input) {
        AddHMI.processAdding(input);
        System.out.println("\n************** Successful added **************\n");
    }
    
    private static void processAdding(Scanner input) {
        StringBuilder description = InputUtil.inputDescription(input, false);
        Priority priority = checkPriority(input, true); // true mean the last option it will be "Skip".
        LocalDate dueDate = (LocalDate) setDateTime(input, null, DateTime.DATE);
        LocalTime dueTime = (LocalTime) setDateTime(input, dueDate, DateTime.TIME);
        HMI.toDoListServices.setConstructor(description, priority, dueDate, dueTime);
    }
    
    /*
     * We add boolean argument called isSkip 
     * to display "skip" option in the case of adding a new task
     * or displaying a "back" option in the case of updating an existing task.
     */
    private static void priorityOptions(boolean isSkip) {
        String skipOrBack = isSkip ? "Skip" : "Back";
        System.out.println(
        "Set the task priority :\n" +
        "1. High\n" +
        "2. Medium\n" +
        "3. Low\n" + 
        "0. " + skipOrBack + "\n"
        );
    }
    
    private static int choosePriority(Scanner input, boolean isSkip) {
        // if isSkip == true the last option it will be "Skip" else will be "Back".
        AddHMI.priorityOptions(isSkip); 
        int option = InputUtil.chooseOption(input, 4);
        return option;
    }
    
    public static Priority checkPriority(Scanner input, boolean isSkip) {
        // if isSkip == true the last option it will be "Skip" else will be "Back".
        int choicePriority = choosePriority(input, isSkip);
        Priority priority = HMI.toDoListServices.validatePriotiry(choicePriority);
        return priority;
    }
    
    private static void optionDueDateOrSkip() {
        System.out.println(
        "1. Setting a due date for task\n" +
        "0. Skip\n"
        );
    }
    
    private static int chooseSetDateOrSkip(Scanner input) {
        AddHMI.optionDueDateOrSkip();
        int option = InputUtil.chooseOption(input, 1);
        return option;
    }
    
    private static void optionDueTimeOrSkip() {
        System.out.println(
        "1. Setting a due time for task\n" +
        "0. Skip\n"
        );
    }
    
    private static int chooseSetTimeOrSkip(Scanner input) {
        AddHMI.optionDueTimeOrSkip();
        int option = InputUtil.chooseOption(input, 1);
        return option;
    }
    
    
    private static int checkIsThereDate(Scanner input, LocalDate dueDate) {
        // There must be a date to set the time.
        boolean isThere = HMI.toDoListServices.isThereDate(dueDate);
        if (isThere) {
            int choice = chooseSetTimeOrSkip(input);
            return choice;
        } else { 
            // Cause the user don't entered due date, It will not be require due time.
            return 0;
        }
    }
    
    private static int chooseSetDateTime(Scanner input, LocalDate inputDueDate, DateTime dateOrTime) {
        if (dateOrTime.equals(DateTime.DATE)) {
            return AddHMI.chooseSetDateOrSkip(input);
        } else {
            return AddHMI.checkIsThereDate(input, inputDueDate);
        }
    }
    
    private static Object setDateTime(Scanner input, LocalDate dueDate, DateTime dateTime) {
        Object localDateTime = null;
        while (localDateTime == null) {
            int choice = AddHMI.chooseSetDateTime(input, dueDate, dateTime);
            if (choice == 1) {
                // In case choose set date or time, entered the date or time right will return date or time.
                localDateTime = AddHMI.validateDateTime(input, dateTime);
            } else {
                // in case choose Skip. 
                return null;
            }
        }
        // In the event that no exception occurs and the date or time of the object is added.
        return localDateTime;
    }
    
    public static Object validateDateTime(Scanner input, DateTime dateTime) {
        try {
            InputUtil.cleanEmptyLine(input);
            if (dateTime.equals(DateTime.DATE)) {
                return (LocalDate) AddHMI.processDate(input);
            } else {
                return (LocalTime) AddHMI.processTime(input);
            }
        } catch (NumberFormatException exception) {
            DisplayHMI.displayExceptionMessage("Invalid input, Please enter Integer number.");
        } catch (DateTimeException exception) {
            DisplayHMI.displayExceptionMessage("Invalid input, Please follow the format shown above.");
        } catch (ArrayIndexOutOfBoundsException exception) {
            DisplayHMI.displayExceptionMessage("Invalid input, Please follow the format shown above, and enter all required fields.");
        } catch (Exception exception) {
            DisplayHMI.displayExceptionMessage(
            "Error : " + exception + "\n" +
            "Sorry, An unexpected error.. please try later."
            );
        }
        // In the event of an exception .
        return null;
    }
    
    private static LocalDate processDate(Scanner input) {
        String date = InputUtil.inputDate(input);
        LocalDate localDate = HMI.toDoListServices.dateSplitting(date);
        return localDate;
    }
    
    private static LocalTime processTime(Scanner input) {
        String time = InputUtil.inputTime(input);
        LocalTime localTime = HMI.toDoListServices.timeSplitting(time);
        return localTime;
    }
    
}