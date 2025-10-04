package br.edu.fatecpg.revisao.view;
import br.edu.fatecpg.revisao.model.Farmacia;

public class MainFarmacia {
    public static void main(String[] args) {
        Farmacia farmacia = new Farmacia(0);

        System.out.println("=== Todos os medicamentos ===");
        farmacia.mostrarTudo();

        System.out.println("=== Média de dias para o vencimento ===");
        farmacia.mediaDias();

        System.out.println("=== Medicamentos prestes a vencer ===");
        farmacia.medicamentosPrestesAVencer();

        System.out.println("=== Aplicando desconto para produtos próximos do vencimento ===");
        farmacia.desconto();

        System.out.println("=== Vendendo medicamento índice 1 ===");
        farmacia.venderMedicamento(1);
        farmacia.mostrarTudo();

        System.out.println("=== Medicamentos prestes a vencer após venda ===");
        farmacia.medicamentosPrestesAVencer();
    }
}
