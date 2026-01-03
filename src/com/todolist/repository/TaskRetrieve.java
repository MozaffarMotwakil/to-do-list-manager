package com.todolist.repository;

import com.todolist.model.Task;
import com.todolist.controllers.DisplayHMI;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.io.ObjectInputStream;
import java.io.FileInputStream;
import java.util.Scanner;
import java.util.NoSuchElementException;

public class TaskRetrieve {
    private File folder;
    private File fileOfTasks;
    private File fileToCountOfTasks;
    
    {
        try {
            folder = new File("Files");
            fileOfTasks = new File(folder, "All Tasks Data.txt");
            fileToCountOfTasks = new File(folder, "Number of counter.txt");
            
            if (!folder.exists()) {
                folder.mkdir();
            }
            
            if (!fileOfTasks.exists()) {
                fileOfTasks.createNewFile();
            }
            
            if (!fileToCountOfTasks.exists()) {
                fileToCountOfTasks.createNewFile();
            }
            
        } catch (IOException exception) {
            DisplayHMI.displayExceptionMessage("Error : " + exception);
        } catch (Exception exception) {
            DisplayHMI.displayExceptionMessage(
            "Error : " + exception + "\n" +
            "Sorry, An unexpected error.. please try later."
            );
        }
    }
    
    public TaskRetrieve() {
    }
    
    @SuppressWarnings("unchecked")
    public ArrayList<Task> retrieveTasks() {
        ArrayList<Task> tasks = new ArrayList<Task>();
        try (ObjectInputStream dataReading = new ObjectInputStream(new FileInputStream(fileOfTasks))) {
            tasks = (ArrayList<Task>) dataReading.readObject();
        } catch (FileNotFoundException e) {
            DisplayHMI.displayExceptionMessage("Sorry, The file in not found.");
        } catch (IOException e) {
            DisplayHMI.displayExceptionMessage("No tasks are available to retrieve. Please add new tasks.");
        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (Exception exception) {
            DisplayHMI.displayExceptionMessage(
            "Error : " + exception + "\n" +
            "Sorry, An unexpected error.. please try later."
            );
        }
        return tasks;
    }
    
    public int retrieveTheCounterOfTask() {
        try (Scanner readTheLastCountFromFile = new Scanner(fileToCountOfTasks)) {
            return readTheLastCountFromFile.nextInt();
        } catch (FileNotFoundException e) {
            DisplayHMI.displayExceptionMessage("Sorry, The file in not found.");
        } catch (NoSuchElementException exception) {
            DisplayHMI.displayExceptionMessage(
            "Note :\n" +
            "* There are no previous tasks available.\n" + 
            "* The task ID will start from 1."
            );
        } catch (Exception exception) {
            DisplayHMI.displayExceptionMessage(
            "Error : " + exception + "\n" +
            "Sorry, An unexpected error.. please try later."
            );
        }
        // In case of an exception.
        return 0;
    }
    
}