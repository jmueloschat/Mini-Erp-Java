package controls;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import models.Estoque;

public class EstoqueSaldo {

    private final List<Estoque> listaEstoque;

    // Construtor privado
    private EstoqueSaldo() {
        this.listaEstoque = new ArrayList<>();
    }

    // Classe interna que garante thread-safety
    private static class InstanceHolder {
        private static final EstoqueSaldo INSTANCE = new EstoqueSaldo();
    }

    // Método de acesso à instância única
    public static EstoqueSaldo getInstance() {
        return InstanceHolder.INSTANCE;
    }

    // Adicionar item ao estoque
    public void adicionarEstoque(Estoque estoque) {
        listaEstoque.add(estoque);
    }

    // Retornar lista somente leitura
    public List<Estoque> getListaEstoque() {
        return Collections.unmodifiableList(listaEstoque);
    }

    public Estoque buscarPorSaldo(int idProduto, int idDeposito) {
        for (Estoque e : listaEstoque) {        	
            if (e.getProduto().getId() == idProduto
                && e.getIdDeposito() == idDeposito) {
                return e;
            }
        }
        return new Estoque();
    }
}
