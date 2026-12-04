package ex1;

import java.util.ArrayList;
import java.util.Scanner;

public class Exercicio1 {

	public static void main(String[] args) {
		
		Scanner leitor = new Scanner(System.in);
		
		ArrayList <Planeta> planetas = new ArrayList <Planeta>();
		
		for (int i = 0; i < 3; i++) {
			System.out.println("---CADASTRO PLANETA " + (i+1) + "---");
			System.out.println("Pressão Atmosfera: ");
			double pressaoPlaneta = Double.parseDouble(leitor.nextLine());
			System.out.println("Nome Planeta: ");
			String nomePlaneta = leitor.nextLine();
			System.out.println("Composição Atmosfera: ");
			String composicaoPlaneta = leitor.nextLine();
			
			
			Planeta p1 = new Planeta (pressaoPlaneta, composicaoPlaneta, nomePlaneta);
			
			planetas.add(p1);
		}
		
		for (int i = 0; i < planetas.size(); i++) {
			System.out.println("Planeta " + (i+1));
			System.out.println("Nome Planeta: " + planetas.get(i).getNome());
			System.out.println("Pressão Atmosfera: " + planetas.get(i).getPressao());
			System.out.println("Composição Atmosfera: " + planetas.get(i).getComposicao());
			
		}

		leitor.close();
	}

}