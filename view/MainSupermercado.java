package br.edu.fatecpg.revisao.view;
import br.edu.fatecpg.revisao.model.Supermercado;

public class MainSupermercado {
    public static void main(String[] args) {
        Supermercado mercado = new Supermercado(0);

        System.out.println("=== Lista Inicial de Produtos ===");
        mercado.listar();

        System.out.println("=== Total e Total com Desconto ===");
        mercado.total();

        System.out.println("=== Maior Economia ===");
        mercado.MaiorEconomia();

        System.out.println("=== Comprando Produto (índice 1) ===");
        mercado.comprarProduto(1);
        mercado.listar();

        System.out.println("=== Total após Compra ===");
        mercado.total();

        System.out.println("=== Maior Economia após Compra ===");
        mercado.MaiorEconomia();

        System.out.println("=== Repondo Produto ===");
        mercado.reporProduto("Macarrão", 12.0, 6);
        mercado.listar();
        mercado.total();
        mercado.MaiorEconomia();
    }
}
