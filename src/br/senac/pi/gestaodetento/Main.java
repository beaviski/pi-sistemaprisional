package br.senac.pi.gestaodetento;

import br.senac.pi.gestaodetento.model.Usuario;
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
            
                  } else {
           System.out.println("Falha na autenticação..");
    }
  }    
}
