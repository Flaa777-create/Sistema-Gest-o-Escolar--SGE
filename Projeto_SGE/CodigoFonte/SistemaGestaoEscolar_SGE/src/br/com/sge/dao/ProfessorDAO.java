package br.com.sge.dao;

import br.com.sge.model.Professor;
import br.com.sge.util.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ProfessorDAO {
    private Connection con;

    public ProfessorDAO() {
        this.con = new Conexao().getConnection();
    }

    public void salvar(Professor p) {
        // Substitua os nomes das colunas pelos que estão no seu banco (ex: nome, cpf...)
        String sql = "INSERT INTO PROFESSORES (nome, cpf, area_atuacao, telefone) VALUES (?, ?, ?, ?)";
        
        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, p.getNome());
            stmt.setString(2, p.getCpf());
            stmt.setString(3, p.getArea());
            stmt.setString(4, p.getTelefone());
            stmt.execute();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar: " + e.getMessage());
        }
    }
}
