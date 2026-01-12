package br.senac.pi.gestaodetento.util;

public class CripografiaUtil {

    public static String gerarHashSenha(String senha){
        
        return Integer.toHexString(senha.hashCode());
        
    }
}
