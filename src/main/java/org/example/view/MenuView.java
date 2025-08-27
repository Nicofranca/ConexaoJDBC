package org.example.view;

import org.example.model.Usuario;
import org.example.service.DAO.UsuarioDAO;

import java.util.List;
import java.util.Scanner;

public class MenuView {
    Scanner sc = new Scanner(System.in);

    public void exibirMenu(){
        int escolha = 0;
        do {
            System.out.println("Insira a opção: ");
            System.out.println("1 - Cadastrar Usuario");
            System.out.println("2 - Atualizar email");
            System.out.println("3 - Deletar Usuario");
            System.out.println("4 - Listar Todos");
            System.out.println("0 - Encerrar");


        /*
        System.out.println("2 - Aluno");
        System.out.println("3 - Produto");
        System.out.println("4 - Pedido");
        System.out.println("5 - Livro");
        System.out.println("6 - Funcionario");*/
            escolha = sc.nextInt();

            sc.nextLine();

            switch (escolha){
                case 1 -> cadastrarUsuario();
                case 2 -> atualizarEmailUsuario();
                case 3 -> deletarUsuario();
                case 4 -> listar();
                case 0 -> System.out.println("Sistema encerrado");
            }
        } while (escolha != 0);

    }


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
        for (Usuario u: lista){
            System.out.println(u);
        }
    }
}
