package com.example.taskmanager.service;

import com.example.taskmanager.model.Task;
import com.example.taskmanager.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {
    @Autowired
    private TaskRepository taskRepository;
    public List<Task>getAlltasks(){
        return taskRepository.findAll();
    }
    public Optional<Task>getTask(Long id){
        return taskRepository.findById(id);
    }
    public Task addTask(String title, String description) {
        Task task = new Task();
        task.setTitle(title);
        task.setDescription(description);
        task.setCompleted(false);
        return taskRepository.save(task);
    }

    public Task updateTask(Long id, String title, String description, Boolean completed) {
        Task task = taskRepository.findById(id).orElseThrow();
        if (title != null) task.setTitle(title);
        if (description != null) task.setDescription(description);
        if (completed != null) task.setCompleted(completed);
        return taskRepository.save(task);
    }

    public boolean deleteTask(Long id) {
        taskRepository.deleteById(id);
        return true;
    }
}
