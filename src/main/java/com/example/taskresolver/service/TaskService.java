package com.example.taskresolver.service;

import com.example.taskresolver.model.Task;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.LinkedList;

@Service
public class TaskService {

    public List<String> resolveExecutionOrder(List<Task> tasks) {
        // Graph: key = task ID, value = list of tasks that depend on this task
        Map<String, List<String>> graph = new HashMap<>();
        // In-degree: number of dependencies for each task
        Map<String, Integer> inDegree = new HashMap<>();

        // Initialize graph and in-degree
        for (Task task : tasks) {
            String taskId = task.getId();
            graph.putIfAbsent(taskId, new ArrayList<>());
            inDegree.putIfAbsent(taskId, 0);
        }

        // Build graph based on dependencies
        for (Task task : tasks) {
            String taskId = task.getId();
            List<String> dependencies = task.getDependsOn();
            for (String dependency : dependencies) {
                graph.putIfAbsent(dependency, new ArrayList<>());
                graph.get(dependency).add(taskId);
                inDegree.put(taskId, inDegree.get(taskId) + 1);
            }
        }

        // Queue for tasks with zero dependencies
        Queue<String> queue = new LinkedList<>();
        for (String taskId : inDegree.keySet()) {
            if (inDegree.get(taskId) == 0) {
                queue.offer(taskId);
            }
        }

        // List to store execution order
        List<String> executionOrder = new ArrayList<>();

        // Process tasks
        while (!queue.isEmpty()) {
            String currentTask = queue.poll();
            executionOrder.add(currentTask);

            List<String> dependents = graph.get(currentTask);
            for (String dependent : dependents) {
                inDegree.put(dependent, inDegree.get(dependent) - 1);
                if (inDegree.get(dependent) == 0) {
                    queue.offer(dependent);
                }
            }
        }

        // Check for circular dependencies
        if (executionOrder.size() != tasks.size()) {
            throw new IllegalArgumentException("Circular dependency detected");
        }

        return executionOrder;
    }
}
