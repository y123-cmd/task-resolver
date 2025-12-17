package com.example.taskresolver.model;

import java.util.List;
public class Task {
    private String id;
    private List<String> dependsOn;
    public Task(){
    }
        public Task(String id, List<String> dependsOn){
            this.id = id;
            this.dependsOn = dependsOn;
        }
        public String getId(){
            return id;
        }
        public void setId(String id){
            this.id = id;
        }
        public List<String> getDependsOn(){
            return dependsOn;
        }
        public void setDependsOn(List<String>dependsOn){
            this.dependsOn = dependsOn;
        }
    }
