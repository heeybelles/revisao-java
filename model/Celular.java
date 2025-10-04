package br.edu.fatecpg.revisao.model;

public class Celular {
 public String marca;
 public String modelo;
 public double preco;
 
 public Celular(String ma, String mo, double p) {
	 this.marca = ma;
	 this.modelo = mo;
	 this.preco=p;
 }
  public void mostrar() {
	  System.out.println("Marca: " + this.marca + "\n" +
			             "Modelo: " + this.modelo + "\n" +
			             "Preço: " + this.preco + "\n"
			             );
  }
}
