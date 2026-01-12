package br.senac.pi.gestaodetento.model;

import java.util.Date;

public class RelatorioPolicial {

    private int idRelatorio;
    private String titulo;
    private String descricao;
    private Date dataCriacao;
    private byte[] arquivoPDFCriptografado;
    
    public RelatorioPolicial(String titulo, String descricao){
        this.titulo = titulo;
        this.descricao = descricao;
        this.dataCriacao = new Date();
   
    }
    
    public int getIdRelatorio(){
        return idRelatorio;
        
    }
}
