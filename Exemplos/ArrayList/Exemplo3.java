package exemplo;

import java.util.ArrayList;

public class Exemplo3 {

	public static void main(String[] args) {
		
		ArrayList<Pessoa> turma = new ArrayList<Pessoa>();
		
		Pessoa p1 = new Pessoa ("Paulo", "Tonho");
		Pessoa p2 = new Pessoa ("Maria", "Tonha");
		Pessoa p3 = new Pessoa ("Tonho", "Tinês");
		
		turma.add(p1);
		turma.add(p2);
		turma.add(p3);
		
		for (int i = 0; i < turma.size(); i++) {
			System.out.println(turma.get(i).getNome() + " " + turma.get(i).getSobrenome());
		}
		
	}

}