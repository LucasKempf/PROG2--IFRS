package exemplo2;

import java.util.ArrayList;
import java.util.Scanner;

public class Exemplo5 {

	public static void main(String[] args) {
		
		Scanner leitor = new Scanner(System.in);
		
		ArrayList<Cidade> cidades = new ArrayList<Cidade>();
		
		for (int i = 0; i < 3; i++) {
			
		
		System.out.println("---CADASTRO CIDADE---");
		System.out.println("Nome: ");
		String nomeCidade = leitor.nextLine();
		
		System.out.println("Prefeito: ");
		String prefeitoCidade = leitor.nextLine();
		
		Cidade c1 = new Cidade(nomeCidade, prefeitoCidade);
		cidades.add(c1);
		
		}
		
		for (int i = 0; i < cidades.size(); i++) {
			System.out.println("---CIDADE---");
			System.out.println("Nome: "+ cidades.get(i).getNome());
			System.out.println("Prefeito: " + cidades.get(i).getPrefeito());
			
		}
		
		leitor.close();
	}

}