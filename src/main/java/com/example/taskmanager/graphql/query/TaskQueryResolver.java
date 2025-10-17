package com.example.taskmanager.graphql.query;

import com.example.taskmanager.model.Task;
import com.example.taskmanager.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TaskQueryResolver {
    @Autowired
    private TaskService taskService;
    @QueryMapping
    public List<Task> tasks(){
        return taskService.getAlltasks();
    }
    @QueryMapping
    public Task task(@Argument Long id) {
        return taskService.getTask(id).orElse(null);
    }
}
