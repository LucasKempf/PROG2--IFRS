package ex2;

public class Atleta extends Pessoa{

	private String modalidadeEsportiva;

	public Atleta(String nome, int idade, String modalidadeEsportiva) {
		super(nome, idade);
		this.modalidadeEsportiva = modalidadeEsportiva;
	}

	public String getModalidadeEsportiva() {
		return modalidadeEsportiva;
	}

	public void setModalidadeEsportiva(String modalidadeEsportiva) {
		this.modalidadeEsportiva = modalidadeEsportiva;
	}
	
	public void imprimir() {
		super.imprimir();
		System.out.println(this.modalidadeEsportiva);
	}
	
}
