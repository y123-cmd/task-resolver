package com.example.taskresolver.dto;
import java.util.List;

public class TaskResponse {
    private List<String>executionOrder;
    public TaskResponse() {
    }
        public TaskResponse(List<String> executionOrder){
            this.executionOrder = executionOrder;
        }
        public List<String>getExecutionOrder(){
            return executionOrder;
        }
        public void setExecutionOrder(List<String> executionOrder){
            this.executionOrder=executionOrder;
        }
    }
