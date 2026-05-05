package com.to_do_app.database;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseInitializer {
    public static void createTable() throws SQLException{
        String sql ="""
                CREATE TABLE IF NOT EXISTS tasks (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    name TEXT NOT NULL,
                    completed BOOLEAN DEFAULT false
                )
                """;
        try( Connection conn = Connectdb.getConnection();
            Statement stm = conn.createStatement()){
                stm.execute(sql);
            }
            catch(SQLException e){
                e.printStackTrace();
            }
    }
}
