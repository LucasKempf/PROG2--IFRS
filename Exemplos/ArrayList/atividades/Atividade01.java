package arrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class Atividade01 {

	public static void main(String[] args) {
		
		Scanner leitor = new Scanner(System.in);
		
		ArrayList <Pessoa> pessoas = new ArrayList<Pessoa>();
		
		for (int i = 0; i < 3; i++) {
							
			System.out.println("---CADASTRO PESSOA---");
		
			System.out.println("CPF :");
			long cpfPessoa = Long.parseLong(leitor.nextLine());
			
			System.out.println("Nome: ");
			String nomePessoa = leitor.nextLine();
				
			System.out.println("Idade: ");
			int idadePessoa = Integer.parseInt(leitor.nextLine());
		
			Pessoa p1 = new Pessoa(cpfPessoa, nomePessoa, idadePessoa);
			pessoas.add(p1);
			
		}
		
		for (int i = 0; i < pessoas.size(); i++) {
			System.out.println("---PESOA "+(i+1)+"---");
			System.out.println("CPF: " + pessoas.get(i).getCpf());
			System.out.println("Nome: " + pessoas.get(i).getNome());
			System.out.println("Idade: " + pessoas.get(i).getIdade());
			
		}
		
		
		leitor.close();
	}

}