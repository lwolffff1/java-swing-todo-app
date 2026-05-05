package com.to_do_app;


public class ToDoItem {
    private int id;
    
    
    private String title;
    boolean isCompleted = false;
    
    public ToDoItem(String title, boolean isCompleted) {
        
        this.title = title;
        this.isCompleted = isCompleted;
    }

    public ToDoItem(int id, String title, boolean isCompleted){
        this.id = id;
        this.title = title;
        this.isCompleted = isCompleted;
    }

    public int getid(){
        return id;
    }
    public String getTitle() {
       return title;
    }
    public void setTitle(String set){
        this.title = set;
    }    

    public boolean IsCompleted(){
        return isCompleted;
    }

    public void toggleCompleted(){
        this.isCompleted = !this.isCompleted;
    }

    public void markCompleted() {
        this.isCompleted = true;
    }
    
    public void setCompleted(boolean completed) {
        this.isCompleted = completed;
    }
    @Override
    public String toString() {
        return (IsCompleted() ? "[x] " : "[ ] ") + getTitle();
    }
}
