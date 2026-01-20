package br.senac.pi.gestaodetento.model;

import java.time.LocalDate;

public class Detento {
    private int id;
    private String nome;
    private String cpf;
    private LocalDate dataNascimento;
    private String unidadePrisional;
    private int idPrisao;
    
    
     public Detento() {
    }
     
    public Detento(int id, String nome, String cpf, LocalDate dataNascimento, String unidadePrisional){
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
        this.unidadePrisional = unidadePrisional;
        
    }
    
    public int getId(){
        return id;
    }
    
   public void setId(int id){
       this.id = id;
   }
   
   public String getNome(){
        return nome;
    }
    
    public void setNome(String nome){
        this.nome = nome;
    }
    
    public String getCpf(){
        return cpf;
    }
    
    public void setCpf(String cpf){
        this.cpf = cpf;
    }
    public LocalDate getDataNascimento(){
         return dataNascimento;
    }
    public void setDataNascimento(LocalDate dataNascimento){
        this.dataNascimento = dataNascimento;
    } 
    public String getUnidadePrisional(){
        return unidadePrisional;
    }
    public void setUnidadePrisional(String unidadePrisional){
        this.unidadePrisional = unidadePrisional;
    }
    public int getIdPrisao() {
        return idPrisao;
}
    public void setIdPrisao(int idPrisao) {
        this.idPrisao = idPrisao;
    }
    
    @Override
    public String toString() {
    return nome; 
}
}