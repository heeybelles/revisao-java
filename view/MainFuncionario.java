package br.edu.fatecpg.revisao.view;
import br.edu.fatecpg.revisao.model.Funcionario;

public class MainFuncionario {

	public static void main(String[] args) {
		Funcionario f = new Funcionario();
		f.setNome("Ale");
		f.setSalario(6000.0); 
		f.setCargo("Professor");
		
		
		System.out.println("Nome: " + f.getNome() + "\n" + 
                           "Salário: " + f.getSalario() + "\n" + 
                           "Cargo: " + f.getCargo()
                           );		

	}

}
