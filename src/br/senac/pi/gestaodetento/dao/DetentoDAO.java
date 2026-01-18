package br.senac.pi.gestaodetento.dao;

import br.senac.pi.gestaodetento.model.Detento;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Date;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class DetentoDAO {

    public List<Detento> listar() {
        List<Detento> lista = new ArrayList<>();
        String sql = "SELECT * FROM detento";

        try (Connection con = ConexaoDAO.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Detento d = new Detento();
                d.setId(rs.getInt("id_detento"));
                d.setNome(rs.getString("nome_detento"));
                d.setCpf(rs.getString("cpf"));
                d.setDataNascimento(rs.getDate("nascimento_detento").toLocalDate());
                d.setIdPrisao(rs.getInt("id_prisao"));
                lista.add(d);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }
    
    public List<Detento> listar(String filtro) {

    List<Detento> lista = new ArrayList<>();

    String sql = "SELECT * FROM detento WHERE nome_detento LIKE ?";

    try (Connection con = ConexaoDAO.conectar();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, "%" + filtro + "%");
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Detento d = new Detento();
            d.setId(rs.getInt("id_detento"));
            d.setNome(rs.getString("nome_detento"));
            d.setCpf(rs.getString("cpf"));
            d.setDataNascimento(rs.getDate("nascimento_detento").toLocalDate());
            d.setIdPrisao(rs.getInt("id_prisao"));

            lista.add(d);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return lista;
}

    public List<Detento> buscarPorNome(String nome) {
        List<Detento> lista = new ArrayList<>();
        String sql = "SELECT * FROM detento WHERE nome_detento LIKE ?";

        try (Connection con = ConexaoDAO.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + nome + "%");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Detento d = new Detento();
                d.setId(rs.getInt("id_detento"));
                d.setNome(rs.getString("nome_detento"));
                d.setCpf(rs.getString("cpf"));
                d.setDataNascimento(rs.getDate("nascimento_detento").toLocalDate());
                d.setIdPrisao(rs.getInt("id_prisao"));
                lista.add(d);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    public Detento buscarPorId(int id) {
        String sql = "SELECT * FROM detento WHERE id_detento = ?";
        Detento d = null;

        try (Connection con = ConexaoDAO.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                d = new Detento();
                d.setId(rs.getInt("id_detento"));
                d.setNome(rs.getString("nome_detento"));
                d.setCpf(rs.getString("cpf"));
                d.setDataNascimento(rs.getDate("nascimento_detento").toLocalDate());
                d.setIdPrisao(rs.getInt("id_prisao"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return d;
    }

    public void inserir(Detento d) {
        String sql = "INSERT INTO detento (nome_detento, cpf, nascimento_detento, id_prisao) VALUES (?, ?, ?, ?)";

        try (Connection con = ConexaoDAO.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, d.getNome());
            ps.setString(2, d.getCpf());
            ps.setDate(3, Date.valueOf(d.getDataNascimento()));
            ps.setInt(4, d.getIdPrisao());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void excluir(int id) {
        String sql = "DELETE FROM detento WHERE id_detento = ?";

        try (Connection con = ConexaoDAO.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void atualizar(Detento d) {
        String sql = "UPDATE detento SET nome_detento=?, cpf=?, nascimento_detento=?, id_prisao=? WHERE id_detento=?";

        try (Connection con = ConexaoDAO.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, d.getNome());
            ps.setString(2, d.getCpf());
            ps.setDate(3, Date.valueOf(d.getDataNascimento()));
            ps.setInt(4, d.getIdPrisao());
            ps.setInt(5, d.getId());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
