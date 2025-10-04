package br.edu.fatecpg.revisao.model;

public class Supermercado {
    public String[] nomesProduto = {"Arroz", "Feijão", "Café", "Leite"};
    public double[] precos = {10.0, 16.5, 18.9, 20.0};
    public double[] porcentagem = {5, 3, 4, 7};
    public double[] comDesconto = new double[nomesProduto.length];
    public double total;
    public double totalComdesc;
    public int qtd = nomesProduto.length;

    public Supermercado(int qtd) {
        this.qtd = this.nomesProduto.length;
    }

    public void listar() {
        for (int a = 0; a < qtd; a++) {
            comDesconto[a] = precos[a] * (1 - porcentagem[a] / 100.0);
            System.out.println("Produto: " + nomesProduto[a] +
                               "\nPreço Original: " + precos[a] +
                               "\nPreço com Desconto: " + comDesconto[a] + "\n");
        }
    }

    public void total() {
        total = 0;
        totalComdesc = 0;
        for (int a = 0; a < qtd; a++) {
            total += precos[a];
            totalComdesc += comDesconto[a];
        }
        System.out.println("Total: " + total +
                           "\nTotal com Desconto: " + totalComdesc + "\n");
    }

    public void MaiorEconomia() {
        double maior = 0;
        String maiorProduto = "";
        for (int a = 0; a < qtd; a++) {
            double economia = precos[a] - comDesconto[a];
            if (economia > maior) {
                maior = economia;
                maiorProduto = nomesProduto[a];
            }
        }
        System.out.println("Maior Economia: " + maior +
                           "\nProduto: " + maiorProduto + "\n");
    }

    public void comprarProduto(int indice) {
        if (indice >= 0 && indice < qtd) {
            for (int i = indice; i < qtd - 1; i++) {
                nomesProduto[i] = nomesProduto[i + 1];
                precos[i] = precos[i + 1];
                porcentagem[i] = porcentagem[i + 1];
                comDesconto[i] = comDesconto[i + 1];
            }
            nomesProduto[qtd - 1] = null;
            precos[qtd - 1] = 0;
            porcentagem[qtd - 1] = 0;
            comDesconto[qtd - 1] = 0;
            qtd--;
        }
    }

    public void reporProduto(String nome, double preco, double porcent) {
        if (qtd < nomesProduto.length) {
            nomesProduto[qtd] = nome;
            precos[qtd] = preco;
            porcentagem[qtd] = porcent;
            comDesconto[qtd] = preco * (1 - porcent / 100.0);
            qtd++;
        }
    }
}
