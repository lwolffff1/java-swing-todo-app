package com.to_do_app.taskDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import com.to_do_app.ToDoItem;
import com.to_do_app.database.Connectdb;

public class TaskDAO {
    public void addTask(ToDoItem item){
        
        String sql = "INSERT INTO tasks(name,completed) VALUES (?,?)";

        try( Connection conn = Connectdb.getConnection();
            PreparedStatement stm = conn.prepareStatement(sql)){
                stm.setString(1, item.getTitle());
                stm.setBoolean(2, item.IsCompleted());

                stm.executeUpdate();
                
                System.out.println("Task added!");
            }catch(SQLException e){
                e.printStackTrace();
            }
    }

    public ArrayList<ToDoItem> getAllTasks(){
        ArrayList<ToDoItem> tasks = new ArrayList<>();
        String sql = "SELECT * FROM tasks";

        try (Connection conn = Connectdb.getConnection();
            Statement stm = conn.createStatement()){
                ResultSet rs = stm.executeQuery(sql);
                while(rs.next()){
                    int id = rs.getInt("id");
                    String name = rs.getString("name");
                    boolean completed = rs.getBoolean("completed");
                    ToDoItem item = new ToDoItem(id, name, completed);
                    tasks.add(item);                
                }
                
                
        }catch(SQLException e){
            e.printStackTrace();
            
        }
        return tasks;
    }

    public void deleteTask(int id){
        String sql = "DELETE FROM tasks WHERE id = ?";
        try( Connection conn = Connectdb.getConnection();
            PreparedStatement stm = conn.prepareStatement(sql)){
                stm.setInt(1, id);

                int rows = stm.executeUpdate();

                if (rows > 0) {
                    System.out.println("Delete successful!");
                } else {
                    System.out.println("No task found with this id.");
                }
            } catch(SQLException e){
                e.printStackTrace();
            }
    }

    public void markCompleted(int id){
        String sql = "UPDATE tasks SET completed = 1 WHERE id = ?";
        try (Connection conn = Connectdb.getConnection();
            PreparedStatement stm = conn.prepareStatement(sql)){
           
            stm.setInt(1,id);
            int rows = stm.executeUpdate();
            if (rows > 0) {
                System.out.println("Task marked as completed!");
            } else {
                System.out.println("No task found with id: " + id);
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    public void updateTaskName(int id, String newName){
        String sql ="UPDATE tasks SET name = ? WHERE id = ?";
        try(Connection conn = Connectdb.getConnection();
            PreparedStatement stm = conn.prepareStatement(sql)){
                stm.setString(1, newName);
                stm.setInt(2, id);
                int rows = stm.executeUpdate();
                if (rows > 0) {
                    System.out.println("Task name updated!");
                } else {
                    System.out.println("No task found with id: " + id);
                }
            }catch(SQLException e){
                e.printStackTrace();
            }
    }


}
