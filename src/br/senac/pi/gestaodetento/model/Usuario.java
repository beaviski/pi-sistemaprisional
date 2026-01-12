package br.senac.pi.gestaodetento.model;

public class Usuario {
    private int idUsuario;
    private String nome;
    private String login;
    private String senhaHash;
    private TipoPermissao tipoPermissao;
    
    public Usuario(String nome, String login, String senhaHash, TipoPermissao tipoPermissao){
        this.nome = nome;
        this.login = login;
        this.senhaHash = senhaHash;
        this.tipoPermissao = tipoPermissao;
    }
    
    public int getIdUsuario(){
        return idUsuario;
    }
    
    public TipoPermissao getTipoPermissao(){
        return tipoPermissao;
    }
    
    public String getLogin(){
        return login;
    }
    
    public String getSenhaHash(){
        return senhaHash;
    }
}
