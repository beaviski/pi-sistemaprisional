package br.senac.pi.gestaodetento.model;

public class Detento {
    private int id;
    private String nome;
    private String cpf;
    private String dataNascimento;
    private String unidadePrisional;
    
     public Detento() {
    }
     
    public Detento(int id, String nome, String cpf, String dataNascimento, String unidadePrisional){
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
    public String getDataNascimento(){
         return dataNascimento;
    }
    public void setDataNascimento(String dataNascimento){
        this.dataNascimento = dataNascimento;
    } 
    public String getUnidadePrisional(){
        return unidadePrisional;
    }
    public void setUnidadePrisional(String UnidadePrisional){
        this.unidadePrisional = unidadePrisional;
    }
}