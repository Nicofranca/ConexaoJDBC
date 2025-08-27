package org.example.service.DAO;

import org.example.config.Conexao;
import org.example.model.Aluno;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AlunoDAO {

    public  void cadastrarAluno(Aluno aluno){
        String sql = "INSERT INTO alunos (nome, matricula, curso) VALUE (?, ?, ?)";

        try(Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setString(1, aluno.getNome());
            stmt.setString(2, aluno.getMatricula());
            stmt.setString(3, aluno.getCurso());
            stmt.executeUpdate();

            System.out.println("Aluno cadastrado!");

        } catch (SQLException e){
            e.printStackTrace();
        }
    }

    public void atualizarCurso(String matricula, String novoCurso){
        String sql = "UPTADE usuarios SET curso = ? where matricula = ?";

        try(Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setString(1, novoCurso);
            stmt.setString(2, matricula);
            stmt.executeUpdate();

            System.out.println("Curso atualizado!");

        } catch (SQLException e){
            e.printStackTrace();
        }
    }
}
