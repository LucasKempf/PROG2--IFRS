package arrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class Atividade02 {

	public static void main(String[] args) {
		
		Scanner leitor = new Scanner(System.in);
		
		ArrayList <Pessoa> pessoas = new ArrayList<Pessoa>();
		
		int opcao = -1;
		
		while(opcao!=0) {
		
		  System.out.println("\n===== SISTEMA DE PESSOAS =====");
          System.out.println("1 - Inserir pessoa");
          System.out.println("2 - Remover pessoa pelo CPF");
          System.out.println("3 - Remover todas as pessoas");
          System.out.println("4 - Mostrar todas as pessoas");
          System.out.println("5 - Buscar pessoa pelo CPF");
          System.out.println("0 - Sair");
          System.out.println("Escolha uma opção:");
		
          opcao = Integer.parseInt(leitor.nextLine());
          
          switch (opcao) {
          
          case 1:
        	  
        	System.out.println("---CADASTRO PESSOA---");
      		
  			System.out.println("CPF :");
  			long cpfPessoa = Long.parseLong(leitor.nextLine());
  			
  			System.out.println("Nome: ");
  			String nomePessoa = leitor.nextLine();
  				
  			System.out.println("Idade: ");
  			int idadePessoa = Integer.parseInt(leitor.nextLine());
  		
  			Pessoa p1 = new Pessoa(cpfPessoa, nomePessoa, idadePessoa);
  			pessoas.add(p1);
  			
  			System.out.println("Pessoa Cadastrada!");
  			
  			break;
  			
          case 2:
        	  
        	  System.out.println("Digite o CPF: ");
        	  cpfPessoa = Long.parseLong(leitor.nextLine());
        	  
        	  boolean encontrou = false;
        	  
        	  for (int i = 0; i < pessoas.size(); i++) {
        		  if (pessoas.get(i).getCpf() == (cpfPessoa)) {
        			  pessoas.remove(i);
        			  
        			  encontrou = true;
        			  
        			  System.out.println("Pessoa Removida!");
        			  
        			  break;
        		  }
				
			}
        	  if (encontrou == false) {
        		  System.out.println("CPF não Encontrado!");
        	  }
        	  
        	  break;
        	  
          case 3:
        	  
        	  pessoas.clear();
        	  
        	  System.out.println("Todas as pessoas foram removidas!");
        	  
        	  break;
        	  
          case 4:
        	  
        	  if (pessoas.isEmpty()) {

                  System.out.println("Não existem pessoas cadastradas!");

              } else {
            	  
              
        	  for (int i = 0; i < pessoas.size(); i++) {
      			System.out.println("---PESSOA "+(i+1)+"---");
      			System.out.println("CPF: " + pessoas.get(i).getCpf());
      			System.out.println("Nome: " + pessoas.get(i).getNome());
      			System.out.println("Idade: " + pessoas.get(i).getIdade());
        	 
        	  	}
              }
        	  
        	  break;
        	  
          case 5:

        	    System.out.println("Digite o CPF: ");
        	    cpfPessoa = Long.parseLong(leitor.nextLine());

        	    boolean achou = false;

        	    for (int i = 0; i < pessoas.size(); i++) {

        	        if (pessoas.get(i).getCpf() == cpfPessoa) {

        	            System.out.println("--- PESSOA " + (i+1) + " ---");
        	            System.out.println("CPF: " + pessoas.get(i).getCpf());
        	            System.out.println("Nome: " + pessoas.get(i).getNome());
        	            System.out.println("Idade: " + pessoas.get(i).getIdade());

        	            achou = true;

        	            break;
        	        }
        	    }

        	    if (achou == false) {
        	        System.out.println("CPF não encontrado!");
        	    }

        	    break;
          }
	}
		leitor.close();
	}
}