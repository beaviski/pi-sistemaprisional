package br.senac.pi.gestaodetento.dao;

import br.senac.pi.gestaodetento.model.Detento;
import br.senac.pi.gestaodetento.model.Relatorio;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Date;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class DetentoDAO {
    
private Detento montarDetento(ResultSet rs) throws SQLException {
    Detento d = new Detento();
    d.setId(rs.getInt("id_detento"));
    d.setNome(rs.getString("nome_detento"));
    d.setCpf(rs.getString("cpf"));
    d.setDataNascimento(
        rs.getDate("nascimento_detento").toLocalDate()
    );
    d.setIdPrisao(rs.getInt("id_prisao"));
    d.setUnidadePrisional(rs.getString("unidadeprisional"));
    return d;
}

    public List<Detento> listar() {
        List<Detento> lista = new ArrayList<>();
            String sql = """
        SELECT d.id_detento,
               d.nome_detento,
               d.cpf,
               d.nascimento_detento,
               d.id_prisao,
               p.nome_prisao AS unidadeprisional
        FROM detento d
        JOIN prisao p ON d.id_prisao = p.id_prisao
    """;

        try (Connection con = ConexaoDAO.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
    lista.add(montarDetento(rs));
    }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }
    
    public List<Detento> listar(String filtro) {

    List<Detento> lista = new ArrayList<>();

    String sql = """
    SELECT d.id_detento,
           d.nome_detento,
           d.cpf,
           d.nascimento_detento,
           d.id_prisao,
           p.nome_prisao AS unidadeprisional
    FROM detento d
    JOIN prisao p ON d.id_prisao = p.id_prisao
    WHERE d.nome_detento LIKE ?
    """;


    try (Connection con = ConexaoDAO.conectar();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, "%" + filtro + "%");
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
    lista.add(montarDetento(rs));
}

    } catch (Exception e) {
        e.printStackTrace();
    }

    return lista;
}

    public List<Detento> buscarPorNome(String nome) {
    List<Detento> lista = new ArrayList<>();

    String sql = """
        SELECT d.id_detento,
               d.nome_detento,
               d.cpf,
               d.nascimento_detento,
               d.id_prisao,
               p.nome_prisao AS unidade_prisional
        FROM detento d
        JOIN prisao p ON d.id_prisao = p.id_prisao
        WHERE d.nome_detento LIKE ?
    """;

    try (Connection con = ConexaoDAO.conectar();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, "%" + nome + "%");
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            lista.add(montarDetento(rs));
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return lista;
}
    
    public List<Relatorio> buscarPorNomeDetento(String nome) {

    List<Relatorio> lista = new ArrayList<>();

    String sql = """
        SELECT r.id_relatorio, d.nome, r.titulo, r.data
        FROM relatorio r
        JOIN detento d ON r.id_detento = d.id_detento
        WHERE d.nome LIKE ?
        """;

    try (Connection con = ConexaoDAO.conectar();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, "%" + nome + "%");
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Relatorio r = new Relatorio();
            r.setIdRelatorio(rs.getInt("id_relatorio"));
            r.setNomeDetento(rs.getString("nome"));
            r.setTitulo(rs.getString("titulo"));
            r.setData(rs.getDate("data").toLocalDate());
            lista.add(r);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return lista;
}


    public Detento buscarPorId(int id) {
    String sql = """
        SELECT d.id_detento,
               d.nome_detento,
               d.cpf,
               d.nascimento_detento,
               d.id_prisao,
               p.nome_prisao AS unidade_prisional
        FROM detento d
        JOIN prisao p ON d.id_prisao = p.id_prisao
        WHERE d.id_detento = ?
    """;

    Detento d = null;

    try (Connection con = ConexaoDAO.conectar();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            d = montarDetento(rs);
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
    
    public List<Detento> listarTodos() {

    List<Detento> lista = new ArrayList<>();

    String sql = "SELECT id_detento, nome_detento FROM detento";

    try (Connection con = ConexaoDAO.conectar();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            Detento d = new Detento();
            d.setId(rs.getInt("id_detento"));
            d.setNome(rs.getString("nome_detento"));
            lista.add(d);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return lista;
    }
}
