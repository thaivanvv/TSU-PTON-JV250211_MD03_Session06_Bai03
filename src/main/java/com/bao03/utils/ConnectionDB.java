package com.bao03.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionDB {
    public static final String Driver = "com.mysql.cj.jdbc.Driver";
    public static final String Url = "jdbc:mysql://localhost:3306/md03_ss06?createDatabaseIfNotExist=true";
    public static final String User = "root";
    public static final String Password = "10122001@";

    public static Connection getConnection(){
        try{
            Class.forName(Driver);

            return DriverManager.getConnection(Url,User,Password);
        } catch (SQLException | ClassNotFoundException e){
            throw new RuntimeException(e);
        }
    }

    public static void closeConnection(Connection conn){
        try{
            if(conn != null){
                conn.close();
            }
        } catch (SQLException e){
            throw new RuntimeException(e);
        }
    }
}
