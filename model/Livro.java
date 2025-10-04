package br.edu.fatecpg.revisao.model;

public class Livro {
public String titulo;
public String autor;
public int anopublicacao;

public Livro(String titulo, String autor, int ano) {
	this.titulo = titulo;
	this.autor = autor;
	this.anopublicacao = ano;
}

public void info() {
	System.out.println("Livro: " + titulo + "\n"+
			           "Autor: " + autor + "\n" +
			           "Ano de publicação: " + anopublicacao + "\n"
			           );
 }
}
