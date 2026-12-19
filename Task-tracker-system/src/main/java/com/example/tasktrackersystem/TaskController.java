package com.example.tasktrackersystem;

import org.springframework.web.bind.annotation.*;

import java.util.List;

import java.util.ArrayList;

@RestController
@RequestMapping("/tasks")
public class TaskController {
    private List<Task> tasks = new ArrayList<>();


    @PostMapping("/add")
    public Task addTask(@RequestBody Task task) {
        tasks.add(task);

        return task;
    }

    @GetMapping
    public List<Task> getAllTasks() {

        return tasks;
    }


    @PutMapping("/{id}")
    public Task updateTask(
            @PathVariable int id,
            @RequestBody Task newTask) {

        for (Task task : tasks) {

            if (task.getId() == id) {

                task.setTitle(newTask.getTitle());

                task.setDescription(newTask.getDescription());

                task.setStatus(newTask.isStatus());

                return task;
            }
        }

        return null;
    }


    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable int id) {

        boolean deleted = tasks.removeIf(
                task -> task.getId() == id
        );

        if (deleted) {
            return "Task deleted successfully";
        }

        return "Task not found";
    }


    @PutMapping("/{id}/status")
    public Task changeStatus(
            @PathVariable int id,
            @RequestParam boolean status) {

        for (Task task : tasks) {

            if (task.getId() == id) {

                task.setStatus(status);

                return task;
            }
        }

        return null;
    }


    @GetMapping("/search")
    public Task searchTask(@RequestParam String title) {

        for (Task task : tasks) {

            if (task.getTitle().equalsIgnoreCase(title)) {

                return task;
            }
        }

        return null;
    }


}
