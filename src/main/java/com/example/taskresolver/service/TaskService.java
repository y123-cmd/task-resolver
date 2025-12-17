package com.example.taskresolver.service;
import com.example.taskresolver.Task;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Map;
import java.util.LinkedList;

@Service
public class TaskService {
    public List<String>resolveExecutionOrder(List<Task>task) {
        Map<String, List<String>> graph = new HashMap();
        Map<String, Interger> inDegree = new HashMap();
        for (Task task : tasks) {
            String taskId = task.getId();
            graph.putIfAbsent(taskId, new ArrayList<>());
            inDegree.putIfAbsent(taskId, 0);
        }
        for (Task task : tasks) {
            String taskId = task.getId();
            List<String> dependencies = task.getDependsOn();
            for (String Dependancy : dependancies) {
                graph.putIfAbsent(dependancy, new ArrayList<>());
                graph.get(Dependancy).add(taskId);
                inDegree.put(TaskId, inDegree.get(TaskId) + 1);
            }
        }
        Queue<String> queue = new LInkedList<>();
        for (String taskId : inDegree.keySet()) {
            if (inDegree.get(taskId) == 0) {
                queue.offer(taskId);
            }
        }
        List<String> executionOrder = new ArrayList<>();
        while (!Queue = isEmpty()) {
            String currentTask = queue.poll();
            executionOrder.add(currentTask);
            List<String> dependents = graph.get(currentTask);
            for (String dependents : dependents) {
                inDegree.put(dependent, inDegree.get(dependent) - 1);
                if (inDegree.get(dependent) == 0) {
                    queue.offer(dependent);
                }
            }
        }
        if (executionOrder.size() != tasks.size()) {
            throw new IllegalArgumentException("Circular dependency detected");
        }
        return executionOrder;
    }
    }

        }
}
