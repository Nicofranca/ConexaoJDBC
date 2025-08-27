package org.example.service.DAO;

import org.example.config.Conexao;
import org.example.model.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {
    public void inserirUsuario(Usuario user){
         String query= "INSERT INTO usuarios (nome, email) VALUE(?, ?)";

         try(Connection conn = Conexao.conectar()){
             PreparedStatement stmt = conn.prepareStatement(query);

             stmt.setString(1, user.getNome());
             stmt.setString(2, user.getEmail());
             stmt.executeUpdate();

             System.out.println("Usuario cadastrado");
         } catch (SQLException e){
             e.printStackTrace();
         }
    }

    public void atualizarEmail(String nome, String novoEmail){
        String sql = "UPDATE usuarios SET email = ? WHERE nome = ?";

        try(Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setString(1, novoEmail);
            stmt.setString(2, nome);
            stmt.executeUpdate();

            System.out.println("Email atualizado");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deletarUsuario(String nome){
        String sql = "DELETE FROM usuarios WHERE nome = ?";

        try(Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nome);
            stmt.executeUpdate();

            System.out.println("Usuario deletado!");

        } catch (SQLException e){
            e.printStackTrace();
        }
    }

    public static List<Usuario> listar(){
        String sql = "SELECT id, nome, email FROM usuarios";
        List<Usuario> usuarios = new ArrayList<>();

        try(Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();

            while(rs.next()){
                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                String email = rs.getString("email");

                Usuario usuario = new Usuario(id, nome, email);
                usuarios.add(usuario);
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
        return usuarios;
    }


}
