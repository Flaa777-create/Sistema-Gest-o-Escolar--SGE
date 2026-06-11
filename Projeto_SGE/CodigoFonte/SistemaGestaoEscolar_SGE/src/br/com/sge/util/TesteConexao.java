package br.com.sge.util;

import java.sql.Connection;
import java.sql.SQLException;

public class TesteConexao {
    public static void main(String[] args) {
        try {
            Conexao conexao = new Conexao();
            Connection con = conexao.getConnection();
            
            if (con != null) {
                System.out.println("Sucesso! Conexão estabelecida com o banco de dados.");
                con.close(); // Fecha a conexão após o teste
            }
        } catch (Exception e) {
            System.err.println("Erro ao conectar: " + e.getMessage());
        }
    }
}
