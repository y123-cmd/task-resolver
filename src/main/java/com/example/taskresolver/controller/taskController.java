package com.example.taskresolver.controller;
import com.example.taskresolver.dto.TaskResponse;
import com.example.taskresolver.service.TaskService;
import com.example.taskresolver.model.Task;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.List;
import java.util.Arrays;
@RestController
@RequestMapping("/tasks")
public class taskController {
    @PostMapping("resolve")
    public TaskResponse resolve(@RequestBody List<Task>tasks){
        TakeResponse response = new TaskResponse(executionOrder);
        return response;
    }

}
