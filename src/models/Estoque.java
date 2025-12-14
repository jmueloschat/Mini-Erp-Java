package models;

public class Estoque {
	private Produto produto;
	
	private int idDeposito;
	private float vlSaldo;
	
	public Estoque() {
		super();
	}

	public Estoque(Produto produto, int idDeposito, float vlSaldo) {
		super();
		this.produto = produto;
		this.idDeposito = idDeposito;
		this.vlSaldo = vlSaldo;
	}
	
	@Override
	public String toString() {
		return "Estoque [produto=" + produto + ", idDeposito=" + idDeposito + ", vlSaldo=" + vlSaldo + "]";
	}

	public Produto getProduto() {
		return produto;
	}

	public void setIdProduto(Produto produto) {
		this.produto = produto;
	}

	public int getIdDeposito() {
		return idDeposito;
	}

	public void setIdDeposito(int idDeposito) {
		this.idDeposito = idDeposito;
	}

	public float getVlSaldo() {
		return vlSaldo;
	}

	public void setVlSaldo(float vlSaldo) {
		this.vlSaldo = vlSaldo;
	}
	

}
