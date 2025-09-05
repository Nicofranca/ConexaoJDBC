package org.example.service;

import org.example.repository.AlunoDAO;

import java.util.Scanner;

public class AlunoController {
    Scanner sc =new Scanner(System.in);
    AlunoDAO alunoDAO = new AlunoDAO();

    public void cadastrarAluno(){
        System.out.println("Digite o nome do Aluno: ");
        String nome = sc.nextLine();

        System.out.println("Digite sua matricula: ");
        String matricula = sc.nextLine();

        System.out.println();
    }
}
