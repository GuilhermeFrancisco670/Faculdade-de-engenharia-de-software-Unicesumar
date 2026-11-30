package br.edu.unicesumar;

public class Livro {
    private String titulo;
    private double preco;

    public Livro(String titulo, double preco) {
        this.titulo = titulo;
        this.preco = preco;
    }

    public String getTitulo() {
        return titulo;
    }

    public double getPreco() {
        return preco;
    }

    @Override
    public String toString() {
        return titulo + " (R$ " + String.format("%.2f", preco) + ")";
    }
}
