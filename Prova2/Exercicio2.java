package ex2;

import java.util.Scanner;

public class Exercicio2 {

	public static void main(String[] args) {
		
		Scanner leitor = new Scanner (System.in);
		
		System.out.println("---CADASTRO ATLETA---");
		System.out.println("Nome: ");
		String nomeAtleta = leitor.nextLine();
		System.out.println("Idade: ");
		int idadeAtleta = Integer.parseInt(leitor.nextLine());
		System.out.println("Modalidade Esportiva: ");
		String modalidadeEsportivaAtleta = leitor.nextLine();
		
		Atleta atleta = new Atleta(nomeAtleta,idadeAtleta, modalidadeEsportivaAtleta );
		
		System.out.println("---CADASTRO EMPREGADO---");
		System.out.println("Nome: ");
		String nomeEmpregado = leitor.nextLine();
		System.out.println("Idade: ");
		int idadeEmpregado = Integer.parseInt(leitor.nextLine());
		System.out.println("Empresa onde trabalha: ");
		String nomeEmpresaEmpregado = leitor.nextLine();
		
		Empregado empregado = new Empregado (nomeEmpregado, idadeEmpregado, nomeEmpresaEmpregado);
		
		atleta.imprimir();
		empregado.imprimir();
		
		leitor.close();
	}

}
