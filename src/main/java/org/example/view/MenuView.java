package org.example.view;

import org.example.repository.UsuarioDAO;
import org.example.service.UsuarioController;

import java.util.Scanner;

public class MenuView {
    Scanner sc = new Scanner(System.in);
    UsuarioDAO usuarioDAO = new UsuarioDAO();
    UsuarioController usuarioController = new UsuarioController();

    public void exibirMenu(){
        int escolha = 11;
        do{
            try {
                System.out.println("Insira a opção: ");
                System.out.println("1 - Gerenciar Usuario");
                System.out.println("2 - Gerenciar Alunos");
                System.out.println("3 - Gerenciar Produtos");
                System.out.println("4 - Gerenciar Pedidos");
                System.out.println("5 - Gerenciar Livros");
                System.out.println("6 - Gerenciar Funcionarios");
                System.out.println("0 - Encerrar");
                escolha = Integer.parseInt(sc.nextLine());

                switch (escolha){
                    case 1 -> exibirMenuUsuario();
                    case 2 -> exibirMenuAluno();
                    case 3 -> exibirMenuProduto();
                    case 4 -> exibirMenuPedido();
                    case 5 -> exibirMenuLivro();
                    case 6 -> exibirMenuFuncionario();
                    case 0 -> System.out.println("Sistema Encerrado");
                }

            }catch (NumberFormatException e ){
                System.out.println("INsira um numero valido!");
            }

        }while (escolha!=0);
    }

    public void exibirMenuUsuario(){
        int escolha = 10;

        do {
            System.out.println("Insira a opção: ");
            System.out.println("1 - Cadastrar Usuario");
            System.out.println("2 - Atualizar email");
            System.out.println("3 - Deletar Usuario");
            System.out.println("4 - Listar Todos");
            System.out.println("5 - Listar por ID");
            System.out.println("0 - Encerrar");
            escolha = sc.nextInt();

            switch (escolha){
                case 1 -> usuarioController.cadastrarUsuario();
                case 2 -> usuarioController.atualizarEmailUsuario();
                case 3 -> usuarioController.deletarUsuario();
                case 4 -> usuarioController.listar();
                case 5 -> usuarioController.listarID();
                case 0 -> System.out.println("Sistema encerrado");
            }
        } while (escolha != 0);
    }

    public void exibirMenuAluno(){

    }

    public void exibirMenuProduto(){

    }

    public void exibirMenuPedido(){

    }

    public void exibirMenuLivro(){

    }

    public void exibirMenuFuncionario(){

    }
}
