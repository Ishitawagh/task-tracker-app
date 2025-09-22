package com.example.task_tracker.service;

import com.example.task_tracker.model.Task;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TaskService {
    private static final Map<Long, Task> tasks = new HashMap<>();
    private static final AtomicLong idGenerator = new AtomicLong();

    public static List<Task> getAllTasks() {
        return new ArrayList<>(tasks.values());
    }

    public static Task addTask(String description) {
        long id = idGenerator.incrementAndGet();
        Task task = new Task(id, description);
        tasks.put(id, task);
        return task;
    }

    public Optional<Task> getTask(Long id) {
        return Optional.ofNullable(tasks.get(id));
    }

    public void deleteTask(Long id) {
        tasks.remove(id);
    }
}
