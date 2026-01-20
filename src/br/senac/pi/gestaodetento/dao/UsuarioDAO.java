package br.senac.pi.gestaodetento.dao;
import br.senac.pi.gestaodetento.model.TipoPermissao;
import br.senac.pi.gestaodetento.model.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO  {
 public Usuario login(String usuario, String senhaHash) {
     
     String sql = "SELECT * FROM usuario WHERE login = ? AND senha_hash = ?";

    try (Connection con = ConexaoDAO.conectar();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, usuario);
        ps.setString(2, senhaHash);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) { 
            Usuario u = new Usuario();
            u.setIdUsuario(rs.getInt("id_usuario"));
            u.setLogin(rs.getString("login"));
            u.setSenhaHash(rs.getString("senha_hash"));

            String tipo = rs.getString("tipo");
            System.out.println("TIPO RAW = [" + tipo + "]");
            tipo = tipo.trim().toUpperCase();

            u.setTipoPermissao(TipoPermissao.valueOf(tipo));

            return u;
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return null; // usuário não encontrado

}
 
     public List<Usuario> listarUsuarios() {
    List<Usuario> lista = new ArrayList<>();

    String sql = "SELECT id_usuario, login, tipo FROM usuario";

    try (Connection con = ConexaoDAO.conectar();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            Usuario u = new Usuario();
            u.setIdUsuario(rs.getInt("id_usuario"));
            u.setLogin(rs.getString("login"));

            String tipoBanco = rs.getString("tipo");
            

            try {
                u.setTipoPermissao(
                    TipoPermissao.valueOf(tipoBanco.trim().toUpperCase())
                );
            } catch (Exception e) {
                u.setTipoPermissao(TipoPermissao.AGENTE);
            }

            lista.add(u);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return lista;
    }
     
     public boolean removerUsuario(int idUsuario) {
    String sql = "DELETE FROM usuario WHERE id_usuario = ?";

    try (Connection con = ConexaoDAO.conectar();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, idUsuario);
        ps.executeUpdate();
        return true;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
        }
    }
     
     public List<Usuario> buscarPorNome(String nome) {
    List<Usuario> lista = new ArrayList<>();

    String sql = "SELECT id_usuario, login, tipo FROM usuario WHERE login LIKE ?";

    try (Connection con = ConexaoDAO.conectar();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, "%" + nome + "%");
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Usuario u = new Usuario();
            u.setIdUsuario(rs.getInt("id_usuario"));
            u.setLogin(rs.getString("login"));
            u.setTipoPermissao(
                TipoPermissao.valueOf(rs.getString("tipo").trim().toUpperCase())
            );
            lista.add(u);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return lista;
    }
}