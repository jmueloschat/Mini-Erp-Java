package models;

public class Produto {
	
	private int id;
	private String descricao;
	
	public Produto() {}
	
	public Produto(int id, String nome) {
		super();
		this.id = id;
		this.descricao = nome;
	}
	
	@Override
	public String toString() {
		return "Produto [id=" + id + ", nome=" + descricao + "]";
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNome() {
		return descricao;
	}

	public void setNome(String nome) {
		this.descricao = nome;
	}
	


}
