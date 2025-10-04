package br.edu.fatecpg.revisao.model;

public class Funcionario {
 private String nome;
 private double salario;
 private String cargo;
 
 
  
  public String getNome() {
	  return this.nome;
  }
  
  public void setNome(String n) {
	  this.nome = n;
  }
  
  public double getSalario() {
	  return this.salario;
  }
  
  public void setSalario(double s) {
	  this.salario = s;
  
  }
  
  public String getCargo() {
	  return this.cargo;
  }
  
  public void setCargo(String c) {
	  this.cargo = c;
	  System.out.println(c);
  }
  
  
}
