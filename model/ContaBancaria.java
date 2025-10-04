package br.edu.fatecpg.revisao.model;

public class ContaBancaria {
private String titular;
private int numeroConta;
private double saldo;

  public String getTitular() {
	return this.titular;
}

  public void setTitular(String t) {
	  this.titular=t;
  }
  
  public int getNumeroConta() {
	  return this.numeroConta;
  }
  
  public void setNumeroConta(int n) {
	  this.numeroConta=n;
  }
  
  public double getSaldo() {
	  return this.saldo;
  }
  
  public void setSaldo(double s) {
	  this.saldo = s;
  }

}
