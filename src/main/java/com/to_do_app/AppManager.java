package com.to_do_app;

import java.util.ArrayList;
public class AppManager {
    
    ArrayList<ToDoItem> itemlist = new ArrayList<>();
    
    public void addTask(ToDoItem item) {
        itemlist.add(item);
    }

    /** List in console */
    public void listTask(){
        if (itemlist == null){
            System.out.print("You need to implement task to continue");
        }
        else{
            
            for (int i = 0; i< itemlist.size(); i++){
                System.out.println("Current task: "+ itemlist.get(i).getTitle());
            }
        }
    }

    /* List in Swing */
    public ArrayList<ToDoItem> getAllItems(){

        return itemlist;
    }
    public void deleteTask(ToDoItem chosenItem) {

        itemlist.remove(chosenItem);
    
    }
    public void markCompleted(ToDoItem chosenItem){

        chosenItem.markCompleted();

         
    }

}
