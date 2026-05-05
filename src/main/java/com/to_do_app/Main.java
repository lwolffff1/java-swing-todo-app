package com.to_do_app;


import java.sql.SQLException;

import javax.swing.SwingUtilities;

import com.to_do_app.database.DatabaseInitializer;
public class Main {
    public static void main(String[] args) throws SQLException {
            DatabaseInitializer.createTable();
            SwingUtilities.invokeLater(() -> {
            ToDoFrame frame = new ToDoFrame();
            frame.setVisible(true);
        });
        
       
    }





}

