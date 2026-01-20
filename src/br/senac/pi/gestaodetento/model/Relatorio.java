package br.senac.pi.gestaodetento.model;

import java.time.LocalDate;

public class Relatorio {

    private int idRelatorio;
    private String titulo;
    private String descricao;
    private LocalDate data;
    private Detento detento;
    private String nomeDetento;
    
    public Relatorio(String titulo, String descricao){
        this.titulo = titulo;
        this.descricao = descricao;
        
   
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

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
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
    public String getNomeDetento() {
        return nomeDetento;
}
    public void setNomeDetento(String nomeDetento) {
        this.nomeDetento = nomeDetento;
    }
}
