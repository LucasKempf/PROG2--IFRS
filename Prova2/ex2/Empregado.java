package ex2;

public class Empregado extends Pessoa{
	
	private String nomeEmpresa;

	public Empregado(String nome, int idade, String nomeEmpresa) {
		super(nome, idade);
		this.nomeEmpresa = nomeEmpresa;
	}

	public String getNomeEmpresa() {
		return nomeEmpresa;
	}

	public void setNomeEmpresa(String nomeEmpresa) {
		this.nomeEmpresa = nomeEmpresa;
	}

	public void imprimir() {
		super.imprimir();
		System.out.println(this.nomeEmpresa);
	}
}
