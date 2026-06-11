package br.com.sge.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
    
    public static Connection getConexao() {
        try {
            
            String url = "jdbc:mysql://localhost:3306/mydb?useTimezone=true&serverTimezone=UTC";
            String user = "root";
            String password = "123456"; 
            return DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            throw new RuntimeException("Erro na conexão: ", e);
        }
    }

    public Connection getConnection() {
    try {
        
        String url = "jdbc:mysql://localhost:3306/mydb?useTimezone=true&serverTimezone=UTC";
        String user = "root";
        String password = "123456";
        
        return DriverManager.getConnection(url, user, password);
    } catch (SQLException e) {
        throw new RuntimeException("Erro ao conectar no banco de dados", e);
    }
    }
}