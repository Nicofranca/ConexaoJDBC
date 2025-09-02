package org.example.service;

import org.example.model.Usuario;
import org.example.repository.UsuarioDAO;

import java.util.List;
import java.util.Scanner;

public class UsuarioController {
    Scanner sc = new Scanner(System.in);
    UsuarioDAO usuarioDAO = new UsuarioDAO();

    public void cadastrarUsuario(){
        System.out.println("Digite seu nome: ");
        String nome = sc.nextLine();

        System.out.println("Digite seu email: ");
        String email = sc.nextLine();

        var user = new Usuario(nome, email);
        var dao = new UsuarioDAO();

        dao.inserirUsuario(user);
    }

    public void atualizarEmailUsuario(){
        System.out.println("Insira o nome: ");
        String nome = sc.nextLine();

        System.out.println("Insira o novo email: ");
        String email = sc.nextLine();

        var userDAO = new UsuarioDAO();

        userDAO.atualizarEmail(nome, email);
    }

    public void deletarUsuario(){
        System.out.println("Insira o nome: ");
        String nome = sc.nextLine();

        var userDAO = new UsuarioDAO();
        userDAO.deletarUsuario(nome);
    }

    public void listar(){
        List<Usuario> lista = UsuarioDAO.listar();
        for (Usuario user: lista){
            System.out.println("-------------------");
            System.out.println(user.getId());
            System.out.println(user.getNome());
            System.out.println(user.getEmail());
        }
    }

    public void listarID(){
        try {
            System.out.println("Insira o ID: ");
            int id = Integer.parseInt(sc.nextLine());

            UsuarioDAO usuarioDAO = new UsuarioDAO();
            Usuario user = usuarioDAO.listarporID(id);

            System.out.println(user.getId());
            System.out.println(user.getNome());
            System.out.println(user.getEmail());

        } catch (NumberFormatException e){
            e.printStackTrace();
        }
    }
}
