package mini_erp_java;

import java.util.Random;

import controls.EstoqueSaldo;
import models.Deposito;
import models.Estoque;
import models.Produto;

public class MiniErp {
	public static void main(String []args ) {
		
		Produto produto1 = new Produto(1, "mouse");
		Produto produto2 = new Produto(2, "teclado");
		Produto produto3 = new Produto(3, "monitor");
		
		Deposito deposito = new Deposito(99, "Geral");
		Random random = new Random();
		
		Estoque estoque1  = new Estoque(produto1, deposito.getId(), random.nextInt(1000) + 1);
		Estoque estoque2  = new Estoque(produto2, deposito.getId(), random.nextInt(1000) + 1);
		Estoque estoque3  = new Estoque(produto3, deposito.getId(), random.nextInt(1000) + 1);
		
		EstoqueSaldo.getInstance().adicionarEstoque(estoque1);
		EstoqueSaldo.getInstance().adicionarEstoque(estoque2);
		EstoqueSaldo.getInstance().adicionarEstoque(estoque3);	
		
		EstoqueSaldo estoqueSaldo = EstoqueSaldo.getInstance();
		
		for (Estoque estoque : estoqueSaldo.getListaEstoque()) {
		    System.out.println(
		        "Produto: " + estoque.getProduto() +
		        " | Depósito: " + estoque.getIdDeposito() +
		        " | Quantidade: " + estoque.getVlSaldo()
		    );
		}
		
		 System.out.println("Buscar por saldo:"+EstoqueSaldo.getInstance().buscarPorSaldo(1, 99));
				
	}
}
