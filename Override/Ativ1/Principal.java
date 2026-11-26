package atividade1;

public class Principal {

	public static void main(String[] args) {
		
		Calculadora c1 = new Calculadora();
		
		int res1 = c1.soma(1, 2);
		
		int res2 = c1.soma(1, 2, 3);
		
		double res3 = c1.soma(2.365,3.654);
		
		System.out.println("Soma de 2 Inteiros: " + res1);
		System.out.println("Soma de 3 Inteiros: " + res2);
		System.out.println("Soma de 2 doubles: " + res3);

	}

}