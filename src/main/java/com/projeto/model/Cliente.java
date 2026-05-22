package com.projeto.model;

public class Cliente {

    private int id;
    private String nome;
    private String email;
    private String cep;
    private String cidade;

    public Cliente() {
    }

    public Cliente(String nome, String email, String cep, String cidade) {
        this.nome = nome;
        this.email = email;
        this.cep = cep;
        this.cidade = cidade;
    }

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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                " | Nome: " + nome +
                " | Email: " + email +
                " | CEP: " + cep +
                " | Cidade: " + cidade;
    }
}