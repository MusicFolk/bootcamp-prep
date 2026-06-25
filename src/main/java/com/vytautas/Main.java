package com.vytautas;

import com.vytautas.taskflow.model.Priority;
import com.vytautas.taskflow.model.Status;
import com.vytautas.taskflow.model.Task;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Task t1 = new Task("Set up project", "Create Maven project",
                Priority.HIGH, Status.DONE,
                null, null);

        Task t2 = new Task("Write Task class", "Fields and constructor",
                Priority.HIGH, Status.IN_PROGRESS,
                LocalDate.now().plusDays(1), null);

        Task t3 = new Task("Learn streams", "Day 2 work",
                 Priority.MEDIUM, Status.TODO,
                LocalDate.now().plusDays(2), null);

        List<Task> tasks = new ArrayList<>();
        tasks.add(t1);
        tasks.add(t2);
        tasks.add(t3);

        for (Task task : tasks) {
            System.out.println(task);
        }
    }
}