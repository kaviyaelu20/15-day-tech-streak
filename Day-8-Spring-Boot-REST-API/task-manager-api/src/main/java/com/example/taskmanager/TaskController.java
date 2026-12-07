
package com.example.taskmanager;

import com.example.taskmanager.model.Task;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private List<Task> tasks = new ArrayList<>();

    // GET - View all tasks
    @GetMapping
    public List<Task> getAllTasks() {
        return tasks;
    }

    // POST - Add a new task
    @PostMapping
    public Task addTask(@RequestBody Task task) {
        tasks.add(task);
        return task;
    }

    // PUT - Update an existing task
    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id, @RequestBody Task updatedTask) {

        for (Task task : tasks) {
            if (task.getId().equals(id)) {
                task.setTitle(updatedTask.getTitle());
                task.setDescription(updatedTask.getDescription());
                task.setCompleted(updatedTask.isCompleted());
                return task;
            }
        }

        return null;
    }

    // DELETE - Remove a task
    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable Long id) {

        boolean removed = tasks.removeIf(task -> task.getId().equals(id));

        if (removed) {
            return "Task deleted successfully!";
        }

        return "Task not found!";
    }
}
