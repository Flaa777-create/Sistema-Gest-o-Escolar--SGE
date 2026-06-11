package br.com.sge.dao;

import br.com.sge.model.Aluno;
import br.com.sge.util.Conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Date;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class AlunoDAO {

    public void salvar(Aluno aluno) {

        String sql =
            "INSERT INTO alunos " +
            "(nome_completo, data_nascimento, nome_responsaveis, cpf, telefone, TURMAS_id_TURMAS) " +
            "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            DateTimeFormatter formato =
                    DateTimeFormatter.ofPattern("dd-MM-yyyy");
    
            LocalDate data =
                    LocalDate.parse(aluno.getDataNascimento(), formato);

            stmt.setString(1, aluno.getNome());
            stmt.setDate(2, Date.valueOf(data));
            stmt.setString(3, aluno.getNomeResponsaveis());
            stmt.setString(4, aluno.getCpf());
            stmt.setString(5, aluno.getTelefone());
            stmt.setInt(6, aluno.getTurmaId());

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar aluno no banco de dados", e);
        }
    }
}