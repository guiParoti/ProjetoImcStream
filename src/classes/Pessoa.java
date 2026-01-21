package classes;

public class Pessoa {
	
	final String nome;
	final double peso;
	final double altura;
	final double imc;
	
	public Pessoa(String nome, double peso, double altura) {
		this.nome = nome;
		this.peso = peso;
		this.altura = altura;
		this.imc = peso / (altura * altura);
		
	}
	
	public String toString() {
		return this.nome + " seu imc: " + this.imc;
	}
}
