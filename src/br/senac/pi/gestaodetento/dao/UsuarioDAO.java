package br.senac.pi.gestaodetento.dao;
import br.senac.pi.gestaodetento.model.TipoPermissao;
import br.senac.pi.gestaodetento.model.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO  {
  public Usuario login(String usuario, String senhaHash) {
    String sql = "SELECT * FROM usuario WHERE login=? AND senha_hash=?";
    Usuario u = null;

    try (Connection con = ConexaoDAO.conectar();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, usuario);
        ps.setString(2, senhaHash);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            u = new Usuario();
            u.setIdUsuario(rs.getInt("id_usuario"));
            u.setNome(rs.getString("nome_usuario"));
            u.setLogin(rs.getString("login"));
            u.setSenhaHash(rs.getString("senha_hash")); 
        String permissao = rs.getString("Tipo");
            u.setTipoPermissao(TipoPermissao.valueOf(permissao)); 
        
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return u;  
    
    }
}
