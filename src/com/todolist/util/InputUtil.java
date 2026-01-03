package com.todolist.util;

import com.todolist.controllers.DisplayHMI;

import java.util.Scanner;
import java.util.InputMismatchException;

public class InputUtil {
   public static int getIntInput(Scanner input, String message) {
        while (true) {
            System.out.print(message);
            try {
                return input.nextInt();
            } catch (InputMismatchException e) {
                DisplayHMI.starsLine();
                DisplayHMI.displayExceptionMessage("* Invalid input, Please enter integer number *");
                input.nextLine();
            }
        }
    }
    
    public static String getStringInput(Scanner input, String message) {
        System.out.print(message);
        return input.nextLine();
    }
    
    public static int rangeOfOptions(Scanner input, int limit, boolean startLine) {
        int choice = InputUtil.getIntInput(input, "Enter a number of option : ");
        if (startLine) DisplayHMI.starsLine();
        while (choice < 0 || choice > limit) {
            System.out.println("Invalid option, Please try again.");
            if (startLine) DisplayHMI.starsLine();
            choice = InputUtil.getIntInput(input, "Enter a number of option : ");
            if (startLine) DisplayHMI.starsLine();
        }
        return choice;
    }
    
    public static int chooseOption(Scanner input, int limit) {
        return InputUtil.rangeOfOptions(input, limit, true);
    }
    
    public static StringBuilder inputDescription(Scanner input, boolean isUpdate) {
        InputUtil.cleanEmptyLine(input);
        String descriptionMessage = isUpdate ? "Enter the new description: " : "Enter the description: ";
        String description = InputUtil.getStringInput(input, descriptionMessage);
        DisplayHMI.starsLine();
        return new StringBuilder(description);
    }
    
    public static int inputId(Scanner input) {
        int id = InputUtil.getIntInput(input, "Enter the task ID : ");
        DisplayHMI.starsLine();
        return id;
    }
    
    public static String inputDate(Scanner input) {
        System.out.println("Note: Follow this format (year/month/day)\n");
        String date = getStringInput(input, "Enter the date : ");
        DisplayHMI.starsLine();
        return date;
    }
    
    public static String inputTime(Scanner input) {
        System.out.println("Note: Follow this format (hour:minute:second)\n");
        String time = getStringInput(input, "Enter the time : ");
        DisplayHMI.starsLine();
        return time;
    }
    
    public static void cleanEmptyLine(Scanner input) {
        // clean the empty line after take a int input and before take String input.
        input.nextLine();
    }
    
}