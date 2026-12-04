package ex1;

public class Planeta extends Atmosfera {
	
	private String nome;

	public Planeta(double pressao, String composicao, String nome) {
		super(pressao, composicao);
		this.nome = nome;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}
	
}