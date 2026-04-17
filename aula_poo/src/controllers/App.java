package controllers;

import estoques.ProdutoEstoque;
import menus.Inicial;
import models.Produto;

public class App {

	public static void main(String[] args) {
		
		ProdutoEstoque bancoDados = new ProdutoEstoque();
		bancoDados.uploadEstoque();
		Inicial menuInicial = new Inicial();
		menuInicial.showMenu();
		
		

		
	}

}
