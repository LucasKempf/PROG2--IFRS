package exemplo;

import java.util.ArrayList;

public class Exemplo2 {

	public static void main(String[] args) {

		//long -> Long
		//int -> Integer
		//double -> Double
		//char -> Character
		//boolean -> Boolean
		
		ArrayList<Integer> numeros = new ArrayList<Integer>();
		
		numeros.add(20);
		numeros.add(50);
		
		int soma = 0;
		
		for (int i = 0; i < numeros.size(); i++) {
			System.out.println(numeros.get(i));
			soma += numeros.get(i);
			
		}
		System.out.println(soma);
		
	}

}