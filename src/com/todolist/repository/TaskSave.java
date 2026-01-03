package com.todolist.repository;

import com.todolist.model.Task;
import com.todolist.controllers.DisplayHMI;

import java.io.File;
import java.io.ObjectOutputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.io.PrintWriter;

public class TaskSave {
    private File folder;
    private File fileOfTasks;
    private File fileToCountOfTasks;
    
    {
        folder = new File("Files");
        fileOfTasks = new File(folder, "All Tasks Data.txt");
        fileToCountOfTasks = new File(folder, "Number of counter.txt");
    }
    
    public TaskSave() {
    }
    
    public void saveTasks(ArrayList<Task> tasks) {
        try (ObjectOutputStream dataWriting = new ObjectOutputStream(new FileOutputStream(fileOfTasks))) {
            dataWriting.writeObject(tasks);
            dataWriting.flush();
        } catch (FileNotFoundException e) {
            DisplayHMI.displayExceptionMessage("Sorry, The file is not found.");
        } catch (IOException exception) {
            DisplayHMI.displayExceptionMessage("Error : " + exception);
        } catch (Exception exception) {
            DisplayHMI.displayExceptionMessage(
            "Error : " + exception + "\n" +
            "Sorry, An unexpected error.. please try later."
            );
        }
    }
    
    public void savaTheCounterOfTask() {
        try (PrintWriter writerTheLastCountInFile = new PrintWriter(fileToCountOfTasks)) {
            writerTheLastCountInFile.print(Task.getCountOfAllTasks());
            writerTheLastCountInFile.flush();
        } catch (FileNotFoundException e) {
            DisplayHMI.displayExceptionMessage("Sorry, The file is not found.");
        } catch (Exception exception) {
            DisplayHMI.displayExceptionMessage(
            "Error : " + exception + "\n" +
            "Sorry, An unexpected error... please try later."
            );
        }
    }
    
}