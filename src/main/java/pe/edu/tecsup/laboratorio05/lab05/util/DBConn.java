package pe.edu.tecsup.laboratorio05.lab05.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConn {
    private static final String URL = "jdbc:mysql://localhost:3306/gestion_academica";
    private static final String USER = "root";
    private static final String PASS = "root";

    public static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
