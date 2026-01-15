package br.senac.pi.gestaodetento.dao;

import br.senac.pi.gestaodetento.model.*;
import java.util.ArrayList;
import java.util.List;

public class RelatorioDAO {

    private static List<Relatorio> lista = new ArrayList<>();

    public List<Relatorio> listar() {
        return lista;
    }

    public void adicionar(Relatorio r) {
        lista.add(r);
    }

    public void remover(int idRelatorio) {
        lista.removeIf(r -> r.getIdRelatorio() == idRelatorio);
    }
}