package org.example.repository;

import org.example.config.Conexao;
import org.example.model.Aluno;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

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

    //Atualize o curso de um aluno com base na matrícula.

    public void atualizarCurso(String matricula, String novoCurso){
        String sql = "UPTADE alunos SET curso = ? where matricula = ?";

        try(Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setString(1, novoCurso);
            stmt.setString(2, matricula);
            stmt.executeUpdate();

            System.out.println("Curso atualizado!");

        } catch (SQLException e){
            e.printStackTrace();
        }
    }

    public  void deletarAluno(String matricula){
        String sql = "DELETE alunos WHERE matricula = ?";

        try(Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setString(1, matricula);
            stmt.executeUpdate();

            System.out.println("Aluno deletado");

        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public static List<Aluno> listar(){
        String sql = "SELECT id, nome, matricula, curso FROM alunos";
        List<Aluno> alunos = new ArrayList<>();

        try(Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();

            while (rs.next()){
                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                String matricula = rs.getString("matricula");
                String curso = rs.getString("curso");

                Aluno aluno = new Aluno(id, nome, matricula, curso);
                alunos.add(aluno);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return alunos;
    }

    public static Aluno listarporID(String matricula){
        String sql = "SELECT id, nome, matricula, curso WHERE matricula = ?";
        int id = 0;
        String nome = "";
        String newMatricula = "";
        String curso = "";

        try(Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setString(1, matricula);
            ResultSet rs = stmt.executeQuery();

            if(rs.next()){
                id = rs.getInt("id");
                nome = rs.getString("nome");
                newMatricula = rs.getString("matricula");
                curso = rs.getString("curso");
            }
        } catch (Exception e){
            e.printStackTrace();
        }

        return new Aluno(id,nome, newMatricula, curso);
    }
}
