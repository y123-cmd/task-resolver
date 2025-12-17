package com.example.taskresolver.controller;
import com.example.taskresolver.dto.TaskResponse;
import com.example.taskresolver.service.TaskService;
import com.example.taskresolver.model.Task;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Arrays;
@RestController
@RequestMapping("/tasks")
public class taskController {
    @Autowired
    private TaskService taskService;

    @PostMapping("resolve")
    public TaskResponse resolve(@RequestBody List<Task>tasks){
        List<String> executionOrder = taskService.resolveExecutionOrder(tasks);
        TaskResponse response = new TaskResponse(executionOrder);
        return response;
    }

}
