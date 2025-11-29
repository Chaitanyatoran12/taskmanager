package com.example.taskmanager.service;

import com.example.taskmanager.dto.TaskDto;
import com.example.taskmanager.entity.Task;
import com.example.taskmanager.entity.Task.Status;
import com.example.taskmanager.entity.User;
import com.example.taskmanager.repository.TaskRepository;
import com.example.taskmanager.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    // Create a new Task
    public TaskDto createTask(TaskDto dto) {
        Task task = new Task();
        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());

        // Status conversion: String -> Enum
        task.setStatus(dto.getStatus() != null ? Status.valueOf(dto.getStatus()) : Status.TO_DO);

        // Assign user if provided
        if (dto.getAssignedToUserId() != null) {
            User user = userRepository.findById(dto.getAssignedToUserId()).orElse(null);
            task.setAssignedToUser(user);
        }

        Task saved = taskRepository.save(task);
        return mapToDto(saved);
    }

    // Get all tasks
    public List<TaskDto> getAllTasks() {
        return taskRepository.findAll()
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    // Get task by ID
    public TaskDto getTaskById(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));
        return mapToDto(task);
    }

    // Update task
    public TaskDto updateTask(Long id, TaskDto dto) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());

        // Update status
        if (dto.getStatus() != null) {
            task.setStatus(Status.valueOf(dto.getStatus()));
        }

        // Update assigned user
        if (dto.getAssignedToUserId() != null) {
            User user = userRepository.findById(dto.getAssignedToUserId()).orElse(null);
            task.setAssignedToUser(user);
        } else {
            task.setAssignedToUser(null);
        }

        Task updated = taskRepository.save(task);
        return mapToDto(updated);
    }

    // Delete task
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    // Get tasks by assigned username
    public List<TaskDto> getTasksByUsername(String username) {
        return taskRepository.findByAssignedToUserUsername(username)
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    // Mapper: Task -> TaskDto
    private TaskDto mapToDto(Task task) {
        TaskDto dto = new TaskDto();
        dto.setId(task.getId());
        dto.setTitle(task.getTitle());
        dto.setDescription(task.getDescription());
        dto.setStatus(task.getStatus() != null ? task.getStatus().name() : null);
        dto.setAssignedToUserId(task.getAssignedToUser() != null ? task.getAssignedToUser().getId() : null);
        return dto;
    }
}
