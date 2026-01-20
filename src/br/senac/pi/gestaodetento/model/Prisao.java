package br.senac.pi.gestaodetento.model;

public class Prisao {
    private int id_prisao;
    private String nome_prisao;
    
             @Override
    public String toString() {
        return nome_prisao;
    }        

    public int getId_prisao() {
        return id_prisao;
    }

    public void setId_prisao(int id_prisao) {
        this.id_prisao = id_prisao;
    }

    public String getNome_prisao() {
        return nome_prisao;
    }

    public void setNome_prisao(String nome_prisao) {
        this.nome_prisao = nome_prisao;
        

        }
    }

