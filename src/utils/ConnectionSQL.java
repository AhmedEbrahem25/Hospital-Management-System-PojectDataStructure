package utils;


import java.sql.*;
public class ConnectionSQL{
    public static Connection getConnection() throws SQLException {
        String url = "jdbc:sqlserver://127.0.0.1:1434;databaseName=Hospital;integratedSecurity=true;encrypt=false";
        System.setProperty("java.library.path", "C:\\Windows\\System32\\mssql-jdbc_auth-12.8.1.x64.dll");
        return DriverManager.getConnection(url);

    }
}