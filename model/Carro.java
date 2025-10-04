package br.edu.fatecpg.revisao.model;

public class Carro {
public String marca;
public String modelo;
public int ano;

 public Carro(String m, String mo, int a) {
	 this.marca = m;
	 this.modelo=mo;
	 this.ano=a;
 }
 
 public void info() {
	 System.out.println("Marca: " + this.marca + "\n" +
                        "Modelo: " + this.modelo + "\n" +
			            "Ano: " + this.ano + "\n"
			            );
 }
}
