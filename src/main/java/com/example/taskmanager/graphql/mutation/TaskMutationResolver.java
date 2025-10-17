package com.example.taskmanager.graphql.mutation;

import com.example.taskmanager.model.Task;
import com.example.taskmanager.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.stereotype.Component;

@Component
public class TaskMutationResolver {
    @Autowired
    private TaskService taskService;
    @MutationMapping
    public Task addTask(@Argument String title, @Argument String description) {
        return taskService.addTask(title, description);
    }
    @MutationMapping
    public Task updateTask(
            @Argument Long id,
            @Argument String title,
            @Argument String description,
            @Argument Boolean completed) {
        return taskService.updateTask(id, title, description, completed);
    }

    @MutationMapping
    public Boolean deleteTask(@Argument Long id) {
        return taskService.deleteTask(id);
    }
}
