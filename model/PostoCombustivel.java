package br.edu.fatecpg.revisao.model;

public class PostoCombustivel {
    public String[] tiposCombustivel = {"Gasolina", "Etanol", "Diesel"};
    public double[] precosLitro = {6.5, 5.0, 4.8};
    public int[] litrosDisponiveis = {1000, 800, 1200};
    public int qtd = tiposCombustivel.length;

    public PostoCombustivel() {
        this.qtd = tiposCombustivel.length;
    }

    public void exibirCombustiveis() {
        for (int i = 0; i < qtd; i++) {
            System.out.println("Combustível: " + tiposCombustivel[i] +
                               " | Preço/Litro: R$ " + precosLitro[i] +
                               " | Litros Disponíveis: " + litrosDisponiveis[i]);
        }
    }

    public void valorTotalEstoque() {
        double total = 0;
        for (int i = 0; i < qtd; i++) {
            total += precosLitro[i] * litrosDisponiveis[i];
        }
        System.out.println("Valor total em estoque: R$ " + total);
    }

    public void estoqueMaiorEMenor() {
        if (qtd == 0) {
            System.out.println("Nenhum combustível cadastrado.");
            return;
        }

        int indiceMaior = 0;
        int indiceMenor = 0;

        for (int i = 1; i < qtd; i++) {
            if (litrosDisponiveis[i] > litrosDisponiveis[indiceMaior]) {
                indiceMaior = i;
            }
            if (litrosDisponiveis[i] < litrosDisponiveis[indiceMenor]) {
                indiceMenor = i;
            }
        }

        System.out.println("Maior estoque: " + tiposCombustivel[indiceMaior] +
                           " | Litros: " + litrosDisponiveis[indiceMaior]);
        System.out.println("Menor estoque: " + tiposCombustivel[indiceMenor] +
                           " | Litros: " + litrosDisponiveis[indiceMenor]);
    }

    public void venderCombustivel(int indice, int litros) {
        if (indice >= 0 && indice < qtd) {
            if (litrosDisponiveis[indice] >= litros) {
                litrosDisponiveis[indice] -= litros;
                double valor = litros * precosLitro[indice];
                System.out.println("Vendidos " + litros + " litros de " + tiposCombustivel[indice] +
                                   " | Valor total: R$ " + valor);
            } else {
                System.out.println("Não há litros suficientes em estoque!");
            }
        } else {
            System.out.println("Índice inválido!");
        }
    }

    public void reabastecerCombustivel(int indice, int litros) {
        if (indice >= 0 && indice < qtd) {
            litrosDisponiveis[indice] += litros;
            System.out.println("Reabastecidos " + litros + " litros de " + tiposCombustivel[indice] +
                               " | Estoque atual: " + litrosDisponiveis[indice] + " litros");
        } else {
            System.out.println("Índice inválido!");
        }
    }
}
