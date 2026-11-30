package br.edu.unicesumar;

import java.util.ArrayList;
import java.util.List;

public class CarrinhoDeCompras {
    private List<Livro> itens;

    public CarrinhoDeCompras() {
        this.itens = new ArrayList<>();
    }

    public void adicionarItem(Livro livro) {
        if (livro != null) {
            itens.add(livro);
        }
    }

    public void removerItem(Livro livro) {
        itens.remove(livro);
    }

    public void listarItens() {
        System.out.println("=== Itens no Carrinho ===");
        for (Livro livro : itens) {
            System.out.println(livro);
        }
    }

    public double calcularTotal() {
        double total = 0.0;
        for (Livro livro : itens) {
            total += livro.getPreco();
        }
        return total;
    }
}
