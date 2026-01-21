package classes;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class IMC {
	
	public static void main(String[] args) {
		
		Pessoa p1 = new Pessoa("Guilherme", 85.40, 1.70);
		Pessoa p2 = new Pessoa("Yan", 82.10, 1.75);
		Pessoa p3 = new Pessoa("Dhieimes", 54.40, 1.75);
		Pessoa p4 = new Pessoa("Eduardo", 100.40, 1.92);
		
		List<Pessoa> pessoas = Arrays.asList(p1, p2, p3, p4);
		
		Predicate<Pessoa> abaixoDoPeso = p -> p.imc < 18.5;
		Predicate<Pessoa>pesoNormal = p -> p.imc >= 18.5 && p.imc <= 24.9;
		Predicate<Pessoa> acimaDoPeso = p -> p.imc >= 25.0 && p.imc <= 29.9;
		
//		pessoas.stream()
//		.filter(abaixoDoPeso)
//		.forEach(System.out::println);
//		
//		pessoas.stream()
//		.filter(pesoNormal)
//		.forEach(System.out::println);
		
		pessoas.stream()
		.filter(acimaDoPeso)
		.forEach(System.out::println);
		
	}

}
