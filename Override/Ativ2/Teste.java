package atividade2;

import java.util.Scanner;

public class Teste {

	public static void main(String[] args) {
		
		Scanner leitor = new Scanner(System.in);
		
		System.out.println("---CADASTRO CAMISETA---");
		
		System.out.println("Nome: ");
		String nomeCamiseta = leitor.nextLine();
		
		System.out.println("Preço: ");
		double valorCamiseta = Double.parseDouble(leitor.nextLine());
				
		System.out.println("Código: ");
		int codigoCamiseta = Integer.parseInt(leitor.nextLine());
		
		System.out.println("Tamanho: ");
		String tamanhoCamiseta = leitor.nextLine();
		
		Produto camisa = new Camiseta(nomeCamiseta, valorCamiseta, codigoCamiseta, tamanhoCamiseta);
		
		System.out.println("---CADASTRO SAPATO---");
		
		System.out.println("Nome: ");
		String nomeSapato = leitor.nextLine();
		
		System.out.println("Preço: ");
		double valorSapato = Double.parseDouble(leitor.nextLine());
		
		System.out.println("Código: ");
		int codigoSapato = Integer.parseInt(leitor.nextLine());
		
		System.out.println("Tamanho: ");
		String tamanhoSapato = leitor.nextLine();
		
		Produto tennis = new Sapato (nomeSapato, valorSapato, codigoSapato, tamanhoSapato);
		
		System.out.println("---CAMISETA---");
		camisa.imprimir();
		System.out.println("---SAPATO---");
		tennis.imprimir();

		leitor.close();
	}

}
