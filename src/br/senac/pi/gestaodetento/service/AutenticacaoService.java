package br.senac.pi.gestaodetento.service;

import br.senac.pi.gestaodetento.model.Usuario;
import br.senac.pi.gestaodetento.model.TipoPermissao;

public class AutenticacaoService {
    
    public Usuario autenticar(String login, String senha){
        if (login.equals("admin") && senha.equals("123")){
            return new Usuario(
            "Administrador",
            "admin",
            "hash_ficticio",
            TipoPermissao.ADMINISTRADOR
            );
        }
    
            return null;
}
        public boolean verificarPermissao(Usuario usuario, TipoPermissao permissao) {
            return usuario != null && usuario.getTipoPermissao() == permissao;
            
        }
}
