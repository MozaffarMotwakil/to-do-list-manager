package com.todolist.util;

import com.todolist.model.Task;
import com.todolist.enums.DateTime;

import java.time.format.DateTimeFormatter;

public class DateTimeUtil {
    public static String timeFormat(Task task, DateTime creationOrDue) {
        if (creationOrDue.equals(DateTime.CREATION)) {
            String time = task.getCreationTime().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
            return time;
        } else {
            if (task.getDueTime() == null) {
                return "No details";
            }
            String time = task.getDueTime().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
            return time;
        }
    }
    
}