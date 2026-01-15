package br.senac.pi.gestaodetento;

import br.senac.pi.gestaodetento.model.Usuario;
import br.senac.pi.gestaodetento.model.TipoPermissao;
import br.senac.pi.gestaodetento.service.AutenticacaoService;
import br.senac.pi.gestaodetento.view.TelaLogin;

public class Main {
    
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            new TelaLogin().setVisible(true);
        });
        
      
        AutenticacaoService authService = new AutenticacaoService();
        
       Usuario usuario = authService.autenticar("admin", "123");
        
        if(usuario != null){
            System.out.println("Usuário autenticado com sucesso!");
            
           // if (authService.verificarPermissao(usuario, TipoPermissao.ADMINISTRADOR)){
             //      System.out.println("Perfil: Administrador");
               //    System.out.println("Acesso liberado às funcionalidades administrativas.");
          //  }
        } else {
           System.out.println("Falha na autenticação..");
    }
  }    
}
