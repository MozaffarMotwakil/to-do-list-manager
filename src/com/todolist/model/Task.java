package com.todolist.model;

import com.todolist.enums.*;
import com.todolist.repository.TaskRetrieve;
import com.todolist.util.DateTimeUtil;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;

public class Task implements Serializable {
    private static final long serialVersionUID = 6856051812791919204L;
    private static TaskRetrieve taskRetrieve = new TaskRetrieve();
    private static int countOfTasks = 0;
    
    private final int id;
    private StringBuilder description;
    private Status status;
    private Priority priority;
    private LocalDate creationDate;
    private LocalTime creationTime;
    private LocalDate dueDate;
    private LocalTime dueTime;
    
    {
        // Retrieve the last count of the tasks.
        countOfTasks = taskRetrieve.retrieveTheCounterOfTask() + 1;
        description = new StringBuilder();
    }
    
    public Task(StringBuilder description) {
        this.description = description;
        this.id = countOfTasks;
        this.status = Status.INCOMPLETE;
        this.creationDate = LocalDate.now();
        this.creationTime = LocalTime.now().plusHours(2);
        this.priority = null;
        this.dueDate = null;
        this.dueTime = null;
    }
    
    public Task(StringBuilder description, Priority priority) {
        this(description);
        this.priority = priority;
    }
    
    public Task(StringBuilder description, Priority priority, LocalDate entitlementDate) {
        this(description, priority);
        this.dueDate = entitlementDate;
    }
    
    public Task(StringBuilder description, Priority priority, LocalDate entitlementDate, LocalTime etitlementTime) {
        this(description, priority, entitlementDate);
        this.dueTime = etitlementTime;
    }
    
    public static int getCountOfAllTasks() {
        return countOfTasks;
    }
    
    public int getId() {
        return id;
    }
    
    public void setDescription(StringBuilder description) {
        this.description = description;
    }
    
    public StringBuilder getDescription() {
        return description;
    }
    
    public void setStatus(Status status) {
        this.status = status;
    }
    
    public Status getStatus() {
        return status;
    }
    
    public void setPriority(Priority priority) {
        this.priority = priority;
    }
    
    public Priority getPriority() {
        return priority;
    }
    
    public void setCreationDate(LocalDate creationDate) {
        this.creationDate = creationDate;
    }
    
    public LocalDate getCreationDate() {
        return creationDate;
    }
    
    public void setCreationTime(LocalTime creationTime) {
        this.creationTime = creationTime;
    }
    
    public LocalTime getCreationTime() {
        return creationTime;
    }
    
    
    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }
    
    public LocalDate getDueDate() {
        return dueDate;
    }
    
    public void setDueTime(LocalTime dueTime) {
        this.dueTime = dueTime;
    }
    
    public LocalTime getDueTime() {
        return dueTime;
    }
    
    public String getShortInformation() {
        return String.format("[ID : %d] [Description : %s]", this.getId(), this.getDescription().toString()); // We use .toString() cause StringBuilder isn't normal String, We need casting it to String.
    }
    
    public void displayInformation() {
        System.out.println(
        "ID : " + this.getId() + "\n" +
        "Description : " + this.getDescription().toString() + "\n" + // We use .toString() cause StringBuilder isn't normal String, We need casting it to String.
        "Status : " + this.getStatus() + "\n" +
        "Priority : " + (this.getPriority() == null ? "No details" : this.getPriority()) + "\n" +
        "Creation date : " + this.getCreationDate() + "\n" +
        "Creation time : " + DateTimeUtil.timeFormat(this, DateTime.CREATION) + "\n" +
        "Due date : " + (this.getDueDate() == null ? "No details" : this.getDueDate()) + "\n" +
        "Due time : " + DateTimeUtil.timeFormat(this, DateTime.DUE)
        );
    }
}