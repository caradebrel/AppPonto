package com.tcc.model;

import java.time.LocalDate;
import java.util.UUID;

public class UsuarioGeral {

    private UUID id;

    private String nome;

    private String cpf;

    private LocalDate dataNascimento;

    private String telefone;

    private String endereco;

    private String email;

    private String senha;

    private String jwtToken;

    private Boolean autorizacaoTerminal;

    UsuarioGeral(){

    }

    // Getters and Setters

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getJwtToken() {
        return jwtToken;
    }

    public void setJwtToken(String jwtToken) {
        this.jwtToken = jwtToken;
    }

    public Boolean isAutorizacaoTerminal() {
        return autorizacaoTerminal;
    }

    public void setAutorizacaoTerminal(Boolean autorizacaoTerminal) {
        this.autorizacaoTerminal = autorizacaoTerminal;
    }

    @Override
    public String toString() {
        return "UsuarioGeal{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", cpf='" + cpf + '\'' +
                ", dataNascimento=" + dataNascimento +
                ", telefone='" + telefone + '\'' +
                ", endereco='" + endereco + '\'' +
                ", email='" + email + '\'' +
                ", senha='" + senha + '\'' +
                ", jwtToken='" + jwtToken + '\'' +
                ", autorizacaoTerminal=" + autorizacaoTerminal +
                '}';
    }
}