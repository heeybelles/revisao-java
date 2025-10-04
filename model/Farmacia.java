package br.edu.fatecpg.revisao.model;

public class Farmacia {
    public String[] nomesMedicamentos = {"Dipirona", "Paracetanol", "Ibuprofeno", "Dorflex"};
    public int[] diasParaVencimento = {3, 5, 30, 15};
    public double[] precos = {5.0, 5.5, 7.8, 8.0};
    public int qtd = nomesMedicamentos.length;

    public Farmacia(int qtd) {
        this.qtd = this.nomesMedicamentos.length;
    }

    public void mostrarTudo() {
        for (int i = 0; i < qtd; i++) {
            System.out.println("Medicamento: " + nomesMedicamentos[i] +
                               "\nDias restante para o Vencimento: " + diasParaVencimento[i] +
                               "\nPreços: " + precos[i] + "\n");
        }
    }

    public void mediaDias() {
        if (qtd < 4) {
            System.out.println("Não há medicamentos suficientes para calcular a média de 4 dias.");
            return;
        }
        for (int d = 0; d <= qtd - 4; d++) {
            double media = (diasParaVencimento[d] + diasParaVencimento[d + 1] +
                            diasParaVencimento[d + 2] + diasParaVencimento[d + 3]) / 4.0;
            System.out.println("Média de dias para o vencimento a partir do índice " + d + ": " + media);
        }
    }

    public void medicamentosPrestesAVencer() {
        boolean encontrou = false;

        for (int d = 0; d < qtd; d++) {
            if (diasParaVencimento[d] < 5) {
                System.out.println("Medicamento: " + nomesMedicamentos[d] +
                                   " | Faltam " + diasParaVencimento[d] + " dias");
                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Nenhum medicamento perto de vencer!");
        }
    }

    public void desconto() {
        double desc = 0.5;
        boolean encontrou = false;

        for (int a = 0; a < qtd; a++) {
            if (diasParaVencimento[a] < 5) {
                double resultado = precos[a] * (1 - desc);
                System.out.println("Medicamento: " + nomesMedicamentos[a] +
                                   "\nFaltam: " + diasParaVencimento[a] + " dias para vencer" +
                                   "\nPreço Original: " + precos[a] +
                                   "\nCom desconto (50%): " + resultado + "\n");
                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Nenhum medicamento perto de vencer!");
        }
    }

    public void venderMedicamento(int indice) {
        if (indice >= 0 && indice < qtd) {
            for (int i = indice; i < qtd - 1; i++) {
                nomesMedicamentos[i] = nomesMedicamentos[i + 1];
                precos[i] = precos[i + 1];
                diasParaVencimento[i] = diasParaVencimento[i + 1];
            }
            nomesMedicamentos[qtd - 1] = null;
            precos[qtd - 1] = 0;
            diasParaVencimento[qtd - 1] = 0;
            qtd--;
        }
    }
}
