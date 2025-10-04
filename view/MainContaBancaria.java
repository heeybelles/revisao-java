package br.edu.fatecpg.revisao.view;
import br.edu.fatecpg.revisao.model.ContaBancaria;

public class MainContaBancaria {

	public static void main(String[] args) {
		ContaBancaria conta = new ContaBancaria();
		conta.setTitular("Ale");
		conta.setNumeroConta(122323);
		conta.setSaldo(3000);
		
		System.out.println("===EXIBINDO DADOS===");
		System.out.println("Titular: " + conta.getTitular() + "\n" +
		                   "Número da Conta: " + conta.getNumeroConta() + "\n" +
				           "Saldo: " + conta.getSaldo() + "\n"
				           );
		

	}

}
