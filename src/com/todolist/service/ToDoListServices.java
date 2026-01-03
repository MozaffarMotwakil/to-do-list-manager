package com.todolist.service;

import com.todolist.model.Task;
import com.todolist.enums.*;

import java.util.ArrayList;
import java.time.LocalDate;
import java.time.LocalTime;

public class ToDoListServices {
    private ArrayList<Task> tasksList;
    
    public ToDoListServices() {
        this.tasksList = new ArrayList<Task>();
    }
    
    public void addTask(Task task) {
        this.tasksList.add(task);
    }
    
    public void removeTask(Task task) {
        this.tasksList.remove(task);
    }
    
    public void removeAllTasks() {
        this.tasksList.clear();
    }
    
    public void setTasksList(ArrayList<Task> tasksList) {
        this.tasksList = tasksList;
    }
    
    public ArrayList<Task> getTasksList() {
        return tasksList;
    }
    
    public void updateDescription(Task task, StringBuilder newDescription) {
        task.setDescription(newDescription);
    }
    
    public void updateStatus(Task task, Status newStatus) {
        task.setStatus(newStatus);
    }
    
    public void updatePriority(Task task, Priority priority) {
        task.setPriority(priority);
    }
    
    public void updateCreationDate(Task task, LocalDate newCreationDate) {
        task.setCreationDate(newCreationDate);
    }
    
    public void updateCreationTime(Task task, LocalTime newCreationTime) {
        task.setCreationTime(newCreationTime);
    }
    
    public void updateDueDate(Task task, LocalDate entitlementDate) {
        task.setDueDate(entitlementDate);
    }
    
    public void updateDueTime(Task task, LocalTime entitlementTime) {
        task.setDueTime(entitlementTime);
    }
    
    public Task validateId(int id) {
        if (this.isListEmpty()) return null;
        for (Task task : this.getTasksList()) {
            if (id == task.getId()) {
                return task;
            }
        }
        // in case don't found the task.
        return null;
    }
    
    public Task validateDescription(StringBuilder description) {
        if (this.isListEmpty()) return null;
        for (Task task : this.getTasksList()) {
            // We use .toString() cause StringBuilder isn't normal String, We need casting it to String.
            if (description.toString().trim().equalsIgnoreCase(task.getDescription().toString())) {
                return task;
            }
        }
        // in case don't found the task.
        return null;
    }
    
    public ArrayList<Task> getTasksByStatus(Status status) {
        if (this.isListEmpty()) return null;
        ArrayList<Task> tasksList = new ArrayList<Task>();
        for (Task task : this.getTasksList()) {
            if (status.equals(task.getStatus())) {
                tasksList.add(task);
            }
        }
        return tasksList.size() != 0 ? tasksList : null;
    }
    
    public ArrayList<Task> getTasksByPriority(Priority priority) {
        if (this.isListEmpty()) return null;
        ArrayList<Task> tasksList = new ArrayList<Task>();
        for (Task task : this.getTasksList()) {
            if (priority.equals(task.getPriority())) {
                tasksList.add(task);
            }
        }
        return tasksList.size() == 0 ? null : tasksList;
    }
    
    public ArrayList<Task> getTasksByDate(LocalDate date) {
        if (this.isListEmpty()) return null;
        ArrayList<Task> tasksList = new ArrayList<Task>();
        for (Task task : this.getTasksList()) {
            if (date.equals(task.getCreationDate()) || date.equals(task.getDueDate())) {
                tasksList.add(task);
            }
        }
        return tasksList.size() == 0 ? null : tasksList;
    }
    
    public Status validateStatus(int number) {
        switch (number) {
            case 1 : return Status.COMPLETE;
            case 2 : return Status.INCOMPLETE;
            default : return null; // in case choosed 0.
        }
    }
    
    public Priority validatePriotiry(int number) {
        switch (number) {
            case 1 : return Priority.HIGH;
            case 2 : return Priority.MEDIUM;
            case 3 : return Priority.LOW;
            default : return null; // in case choosed 0.
        }
    }
    
    public DateTime validateDateTimeStatus(int choice) {
        switch (choice) {
            case 1 : return DateTime.CREATION;
            case 2 : return DateTime.DUE;
            default : return null; // in case choosed 0.
        }
    }
    
    public LocalDate dateSplitting(String date) {
        String[] dateSplit = date.split("[ ,/,-,.,:]+");
        int year  = Integer.parseInt(dateSplit[0]);
        int month = Integer.parseInt(dateSplit[1]);
        int day = Integer.parseInt(dateSplit[2]);
        return LocalDate.of(year, month, day);
    }
    
    public LocalTime timeSplitting(String time) {
        String[] timeFromUser = time.split("[ ,:,/,-,.]+");
        int hour = Integer.parseInt(timeFromUser[0]);
        int minute = Integer.parseInt(timeFromUser[1]);
        int second  = Integer.parseInt(timeFromUser[2]);
        return LocalTime.of(hour, minute, second);
    }
    
    public void setConstructor(StringBuilder description, Priority priority, LocalDate dueDate, LocalTime dueTime) {
        if (priority == null && dueDate == null && dueTime == null) {
            this.addTask(new Task(description));
        } else if (dueDate == null && dueTime == null) {
            this.addTask(new Task(description, priority));
        } else if (dueTime == null) {
            this.addTask(new Task(description, priority, dueDate));
        } else {
            this.addTask(new Task(description, priority, dueDate, dueTime));
        }
    }
    
    // Description : false وفي حال لم يكن هناك تاريخ سيتم إرجاع true يجب أن يكون هناك تاريخ ليتم تعيين وقت ، في حالة وجود تاريخ سيتم إرجاع
    public boolean isThereDate(LocalDate dueDate) {
        return dueDate != null;
    }
    
    public boolean isListEmpty() {
        return getTasksList().isEmpty();
    }
    
}