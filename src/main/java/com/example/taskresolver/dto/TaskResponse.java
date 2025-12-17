package com.example.taskresolver.dto;
import java.util.List;

public class TaskResponse {
    private List<String>executionOrder;
    public TaskResponse(){
        public TaskResponse(List<String>executionOrder){
            this.executionOrder = executionOrder;
        }
        public List<String>getexecutionOrder(){
            return executionOrder;
        }
        public void SetexecutionOrder(List<String>executionOrder){
            this.executionOrder=executionOrder;
        }
    }
