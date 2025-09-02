package org.example.config;

import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Connection;

public class Conexao {
    private static final String URL = "jdbc:mysql://localhost:3306/mysqlteste";
    private static final String USER = "root";
    private static final String SENHA = "";

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USER, SENHA);
    }


}
