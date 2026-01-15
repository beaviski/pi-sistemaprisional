package br.senac.pi.gestaodetento.model;

public class Relatorio {

    private int idRelatorio;
    private String titulo;
    private String descricao;
    private String dataCriacao;
    private Detento detento;
    
    public Relatorio(String titulo, String descricao){
        this.titulo = titulo;
        this.descricao = descricao;
        this.dataCriacao = new String();
   
    }
    
    public Relatorio() {
    }
    
public int getIdRelatorio() {
        return idRelatorio;
    }

    public void setIdRelatorio(int idRelatorio) {
        this.idRelatorio = idRelatorio;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(String dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public String getDescricao() {
        return descricao;
    }
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Detento getDetento() {
        return detento;
    }
    public void setDetento(Detento detento) {
        this.detento = detento;
    }
}
