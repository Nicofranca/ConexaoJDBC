package org.example.model;

import java.time.LocalDate;

public class Pedido {
    private int id;
    private String nome;
    private LocalDate dataPedido;
    private double decimal;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDate getDataPedido() {
        return dataPedido;
    }

    public void setDataPedido(LocalDate dataPedido) {
        this.dataPedido = dataPedido;
    }

    public double getDecimal() {
        return decimal;
    }

    public void setDecimal(double decimal) {
        this.decimal = decimal;
    }

    public Pedido(int id, String nome, LocalDate dataPedido, double decimal) {
        this.id = id;
        this.nome = nome;
        this.dataPedido = dataPedido;
        this.decimal = decimal;
    }
}
