package br.senac.pi.gestaodetento.model;

public class Usuario {
    private int idUsuario;
    private String nome;
    private String login;
    private String senhaHash;
    private TipoPermissao tipoPermissao;

    public Usuario() {
    
    }

    public Usuario(String nome, String login, String senhaHash, TipoPermissao tipoPermissao){
        this.nome = nome;
        this.login = login;
        this.senhaHash = senhaHash;
        this.tipoPermissao = tipoPermissao;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public String getNome() {
        return nome;
    }

    public String getLogin() {
        return login;
    }

    public String getSenhaHash() {
        return senhaHash;
    }

    public TipoPermissao getTipoPermissao() {
        return tipoPermissao;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public void setSenhaHash(String senhaHash) {
        this.senhaHash = senhaHash;
    }

    public void setTipoPermissao(TipoPermissao tipoPermissao) {
        this.tipoPermissao = tipoPermissao;
    }
}
