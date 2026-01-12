package br.senac.pi.gestaodetento.model;

public class Detento {
    private int idDetento;
    private String nomeCompleto;
    private String cpf;
    private int idade;
    private String unidadePrisional;
    
    public Detento(String nomeCompleto, String cpf, int idade, String unidadePrisional){
        this.nomeCompleto = nomeCompleto;
        this.cpf = cpf;
        this.idade = idade;
        this.unidadePrisional = unidadePrisional;
        
    }
    
    public int getIdDetento(){
        return idDetento;

    }
}