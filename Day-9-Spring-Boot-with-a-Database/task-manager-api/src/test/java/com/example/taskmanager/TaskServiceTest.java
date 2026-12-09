
package com.example.taskmanager;

import com.example.taskmanager.model.Task;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    // Test 1: Get all tasks
    @Test
    void getAllTasksShouldReturnAllTasks() {
        Task task1 = new Task();
        task1.setTitle("Learn Java");

        Task task2 = new Task();
        task2.setTitle("Learn Spring Boot");

        List<Task> expectedTasks = Arrays.asList(task1, task2);

        when(taskRepository.findAll()).thenReturn(expectedTasks);

        List<Task> actualTasks = taskService.getAllTasks();

        assertEquals(2, actualTasks.size());
        assertEquals("Learn Java", actualTasks.get(0).getTitle());
        assertEquals("Learn Spring Boot", actualTasks.get(1).getTitle());

        verify(taskRepository, times(1)).findAll();
    }

    // Test 2: Get task by ID
    @Test
    void getTaskByIdShouldReturnTask() {
        Task task = new Task();
        task.setTitle("Learn JUnit");

        when(taskRepository.findById(1L))
                .thenReturn(Optional.of(task));

        Optional<Task> result = taskService.getTaskById(1L);

        assertTrue(result.isPresent());
        assertEquals("Learn JUnit", result.get().getTitle());

        verify(taskRepository, times(1)).findById(1L);
    }

    // Test 3: Create a task
    @Test
    void createTaskShouldSaveTask() {
        Task task = new Task();
        task.setTitle("Learn Mockito");

        when(taskRepository.save(task)).thenReturn(task);

        Task result = taskService.createTask(task);

        assertNotNull(result);
        assertEquals("Learn Mockito", result.getTitle());

        verify(taskRepository, times(1)).save(task);
    }

    // Test 4: Update a task
    @Test
    void updateTaskShouldUpdateExistingTask() {
        Task existingTask = new Task();
        existingTask.setTitle("Old Title");
        existingTask.setDescription("Old Description");

        Task updatedTask = new Task();
        updatedTask.setTitle("New Title");
        updatedTask.setDescription("New Description");
        updatedTask.setCompleted(true);

        when(taskRepository.findById(1L))
                .thenReturn(Optional.of(existingTask));

        when(taskRepository.save(existingTask))
                .thenReturn(existingTask);

        Optional<Task> result =
                taskService.updateTask(1L, updatedTask);

        assertTrue(result.isPresent());
        assertEquals("New Title", result.get().getTitle());
        assertEquals("New Description", result.get().getDescription());
        assertTrue(result.get().isCompleted());

        verify(taskRepository, times(1)).findById(1L);
        verify(taskRepository, times(1)).save(existingTask);
    }

    // Test 5: Delete an existing task
    @Test
    void deleteTaskShouldDeleteExistingTask() {
        when(taskRepository.existsById(1L)).thenReturn(true);

        boolean result = taskService.deleteTask(1L);

        assertTrue(result);

        verify(taskRepository, times(1)).existsById(1L);
        verify(taskRepository, times(1)).deleteById(1L);
    }

    // Test 6: Delete a task that does not exist
    @Test
    void deleteTaskShouldReturnFalseWhenTaskDoesNotExist() {
        when(taskRepository.existsById(2L)).thenReturn(false);

        boolean result = taskService.deleteTask(2L);

        assertFalse(result);

        verify(taskRepository, times(1)).existsById(2L);
        verify(taskRepository, never()).deleteById(2L);
    }
}
