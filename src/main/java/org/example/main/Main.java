package org.example.main;

import org.example.model.Usuario;
import org.example.service.DAO.UsuarioDAO;
import org.example.view.MenuView;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MenuView menuView = new MenuView();
        menuView.exibirMenu();

    }
}