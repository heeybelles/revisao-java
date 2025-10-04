package br.edu.fatecpg.revisao.view;
import br.edu.fatecpg.revisao.model.PostoCombustivel;

public class MainPostoCombustivel {
    public static void main(String[] args) {
        PostoCombustivel posto = new PostoCombustivel();

        System.out.println("=== Estoque Inicial de Combustíveis ===");
        posto.exibirCombustiveis();

        System.out.println("\n=== Valor Total em Estoque ===");
        posto.valorTotalEstoque();

        System.out.println("\n=== Combustível com Maior e Menor Estoque ===");
        posto.estoqueMaiorEMenor();

        System.out.println("\n=== Vendendo 200 litros de Gasolina (índice 0) ===");
        posto.venderCombustivel(0, 200);
        posto.exibirCombustiveis();

        System.out.println("\n=== Reabastecendo 300 litros de Etanol (índice 1) ===");
        posto.reabastecerCombustivel(1, 300);
        posto.exibirCombustiveis();

        System.out.println("\n=== Vendendo 1500 litros de Diesel (índice 2) - estoque insuficiente ===");
        posto.venderCombustivel(2, 1500);

        System.out.println("\n=== Estoque Final de Combustíveis ===");
        posto.exibirCombustiveis();
        posto.valorTotalEstoque();
        posto.estoqueMaiorEMenor();
    }
}
