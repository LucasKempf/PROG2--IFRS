package atividade2;

public class Camiseta extends Produto {

	private int codigo;
	private String size;
	
	public Camiseta(String nome, double valor, int codigo, String size) {
		super(nome, valor);
		this.codigo = codigo;
		this.size = size;
	}

	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	public String getSize() {
		return size;
	}

	public void setSize(String size) {
		this.size = size;
	}
	
	public void imprimir () {
		super.imprimir();
		System.out.println("Código: " + this.codigo);
		System.out.println("Tamanho: " + this.size);
	}
	
}
