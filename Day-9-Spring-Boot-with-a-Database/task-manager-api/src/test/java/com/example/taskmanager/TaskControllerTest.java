
package com.example.taskmanager;

import com.example.taskmanager.model.Task;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@WebMvcTest(TaskController.class)
class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TaskService taskService;

    @Test
    void getAllTasksShouldReturnTasks() throws Exception {
        Task task = new Task();
        task.setId(1L);
        task.setTitle("Learn Spring Boot");

        when(taskService.getAllTasks())
                .thenReturn(Arrays.asList(task));

        mockMvc.perform(get("/api/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title")
                        .value("Learn Spring Boot"));
    }

    @Test
    void getTaskByIdShouldReturnTask() throws Exception {
        Task task = new Task();
        task.setId(1L);
        task.setTitle("Learn Java");

        when(taskService.getTaskById(1L))
                .thenReturn(Optional.of(task));

        mockMvc.perform(get("/api/tasks/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title")
                        .value("Learn Java"));
    }

    @Test
    void getTaskByIdShouldReturnNotFound() throws Exception {
        when(taskService.getTaskById(99L))
                .thenReturn(Optional.empty());

        mockMvc.perform(get("/api/tasks/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void createTaskShouldReturnCreatedTask() throws Exception {
        Task task = new Task();
        task.setId(1L);
        task.setTitle("Learn Mockito");
        task.setDescription("Practice testing");
        task.setCompleted(false);

        when(taskService.createTask(any(Task.class)))
                .thenReturn(task);

        mockMvc.perform(post("/api/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"Learn Mockito\",\"description\":\"Practice testing\",\"completed\":false}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title")
                        .value("Learn Mockito"));
    }

    @Test
    void deleteTaskShouldReturnSuccessMessage() throws Exception {
        when(taskService.deleteTask(1L))
                .thenReturn(true);

        mockMvc.perform(delete("/api/tasks/1"))
                .andExpect(status().isOk());
    }
}
