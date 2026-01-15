package br.senac.pi.gestaodetento.dao;

import br.senac.pi.gestaodetento.model.Detento;
import java.util.ArrayList;
import java.util.List;

public class DetentoDAO {
    
private static List<Detento> lista = new ArrayList<>();

    // simula banco de dados
    static {
        lista.add(new Detento(1,  "Nome Aleatório1", "111.111.111-11", "1990-05-12", "Presídio Central"));
        lista.add(new Detento(2,  "Nome Aleatório2", "222.222.222-22", "1985-03-20", "Presídio Norte"));
        lista.add(new Detento(3, "Nome Aleatório3", "333.333.333-33", "2000-10-01", "Presídio Sul"));
    }

    public List<Detento> listar() {
        return lista;
    }
    
    public List<Detento> listar(String filtro) {
        List<Detento> filtrados = new ArrayList<>();

        for (Detento d : lista) {
            if (String.valueOf(d.getId()).contains(filtro) ||
                d.getNome().toLowerCase().contains(filtro.toLowerCase())) {

                filtrados.add(d);
            }
        }
        return filtrados;   
    }

    public List<Detento> buscarPorNome(String nome) {
        List<Detento> resultado = new ArrayList<>();
        for (Detento d : lista) {
            if (d.getNome().toLowerCase().contains(nome.toLowerCase())) {
                resultado.add(d);
            }
        }
        return resultado;
    }

    public List<Detento> buscarPorId(int id) {
        List<Detento> resultado = new ArrayList<>();
        for (Detento d : lista) {
            if (d.getId() == id) {
                resultado.add(d);
            }
        }
        return resultado;
    }
    
    public void cadastrar(Detento d) {
        lista.add(d);
    }
    
    public void excluir(int id) {
        lista.removeIf(d -> d.getId() == id);
    }

    public void salvar(Detento d) {
        lista.add(d);
    }
}
