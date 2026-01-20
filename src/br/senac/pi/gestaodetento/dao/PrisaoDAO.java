package br.senac.pi.gestaodetento.dao;

import br.senac.pi.gestaodetento.model.Prisao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class PrisaoDAO {
    public List<Prisao> listar() throws SQLException {
    List<Prisao> lista = new ArrayList<>();
    String sql = "SELECT id_prisao, nome_prisao FROM prisao";

    try (Connection con = ConexaoDAO.conectar();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            Prisao p = new Prisao();
            p.setId_prisao(rs.getInt("id_prisao"));
            p.setNome_prisao(rs.getString("nome_prisao"));
            lista.add(p);
        }
    }
    return lista;
}
}
