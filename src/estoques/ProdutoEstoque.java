package estoques;

import services.ProdutoService;

/**
 * Classe responsável por popular o sistema com dados iniciais (Seeding).
 * É útil para testes e demonstrações rápidas.
 */
public class ProdutoEstoque {
	
	/**
	 * Carrega uma lista pré-definida de produtos no "armazém" (banco de dados).
	 */
	public static void uploadEstoque() {
		ProdutoService funcProd = new ProdutoService();

		// Adiciona vários produtos de exemplo utilizando a instância do serviço
		funcProd.createProd("Notebook", 4499, 10, "Notebook Gamer");
		funcProd.createProd("Geladeira", 3500, 22, "");
		funcProd.createProd("Mouse", 160, 17, "");
		funcProd.createProd("Teclaco", 312, 15, "");
		funcProd.createProd("Maquina de Lavar", 680, 7, "");
		funcProd.createProd("Mesa", 89.90, 31, "");
		funcProd.createProd("Microondas", 367.89, 15, "");
		funcProd.createProd("Fogão", 550.99, 17, "");
	}
}
