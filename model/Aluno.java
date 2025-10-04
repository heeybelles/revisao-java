package br.edu.fatecpg.revisao.model;

public class Aluno {
private String nome;
private String matricula;
private double notaFinal;

  public String getNome() {
	  return this.nome;
  }
  
  public void setNome(String n){ {}
   this.nome = n;
  }
  
  public String getMatricula() {
	  return this.matricula;
  }
  
  public void setMatricula(String m) {
	  this.matricula=m;
  }
  
  public double getNotaFinal() {
	  return this.notaFinal;
  }
  
  public void setNotaFinal(double nf) {
	  this.notaFinal = nf;
  }
}

