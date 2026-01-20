package br.senac.pi.gestaodetento.dao;

import br.senac.pi.gestaodetento.model.Detento;
import br.senac.pi.gestaodetento.model.Relatorio;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RelatorioDAO {

    public List<Relatorio> listarTodos() {

        List<Relatorio> lista = new ArrayList<>();

        String sql =
            "SELECT r.id_relatorio, d.nome_detento, r.titulo_relatorio, r.data " +
            "FROM relatorio r " +
            "JOIN detento d ON r.id_detento = d.id_detento " +
            "ORDER BY r.data DESC";

        try {
            Connection con = ConexaoDAO.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Relatorio r = new Relatorio();
                r.setIdRelatorio(rs.getInt("id_relatorio"));
                r.setNomeDetento(rs.getString("nome_detento"));
                r.setTitulo(rs.getString("titulo_relatorio"));
                r.setData(rs.getDate("data").toLocalDate());
                
                Detento d = new Detento();
                d.setNome(rs.getString("nome_detento"));
                r.setDetento(d);
                lista.add(r);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }


    public List<Relatorio> buscarPorNomeDetento(String nome) {

        List<Relatorio> lista = new ArrayList<>();

        String sql =
            "SELECT r.id_relatorio, d.nome_detento, r.titulo_relatorio, r.data " +
            "FROM relatorio r " +
            "JOIN detento d ON r.id_detento = d.id_detento " +
            "WHERE d.nome_detento LIKE ? " +
            "ORDER BY r.data DESC";

        try {
            Connection con = ConexaoDAO.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, "%" + nome + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Relatorio r = new Relatorio();
                r.setIdRelatorio(rs.getInt("id_relatorio"));
                r.setNomeDetento(rs.getString("nome_detento"));
                r.setTitulo(rs.getString("titulo_relatorio"));
                r.setData(rs.getDate("data").toLocalDate());
                lista.add(r);
            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    
    public void remover(int idRelatorio) {

        String sql = "DELETE FROM relatorio WHERE id_relatorio = ?";

        try {
            Connection con = ConexaoDAO.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idRelatorio);
            ps.executeUpdate();

            ps.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void salvar(Relatorio r) {

    String sql = """
        INSERT INTO relatorio (id_detento, titulo_relatorio, data, descricao)
        VALUES (?, ?, ?, ?)
    """;

    try (Connection con = ConexaoDAO.conectar();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, r.getDetento().getId());
        ps.setString(2, r.getTitulo());
        ps.setDate(3, java.sql.Date.valueOf(r.getData()));
        ps.setString(4, r.getDescricao());

        ps.executeUpdate();

    } catch (SQLException e) {
        e.printStackTrace();
    }
    }
}
