package br.edu.fatecpg.revisao.view;
import br.edu.fatecpg.revisao.model.Aluno;

public class MainAluno {

	public static void main(String[] args) {
		Aluno al = new Aluno();
		al.setNome("Ale");
		al.setMatricula("FP04777");
		al.setNotaFinal(9.5);
		
		System.out.println("========EXIBINDO AS INFORMAÇÕES========");
		System.out.println("Nome: " + al.getNome() + "\n"+
		                   "Matricula: " + al.getMatricula() + "\n" +
				            "Nota Final: " + al.getNotaFinal() + "\n"
				           );

	}

}
