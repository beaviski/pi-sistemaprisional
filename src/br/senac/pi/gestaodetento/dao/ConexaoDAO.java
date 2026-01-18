package br.senac.pi.gestaodetento.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoDAO {
    private static final String URL = "jdbc:mysql://localhost:3307/sistema_prisional?useSSL=false&serverTimezone=UTC";
    private static final String USER = "admin";   
    private static final String PASS = "123";   

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
        
    }  
}
