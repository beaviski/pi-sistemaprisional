package br.senac.pi.gestaodetento.dao;

import br.senac.pi.gestaodetento.dao.ConexaoDAO;
import java.sql.Connection;

public class TesteConexao {
    public static void main(String[] args) {
        try {
            Connection con = ConexaoDAO.conectar();
            System.out.println("Conectado com sucesso!");
            con.close();
        } catch (Exception e) {
            System.out.println("Erro ao conectar");
            e.printStackTrace();
        }
    }
}
