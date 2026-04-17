package menus;

import java.util.List;
import java.util.Scanner;

import controllers.ProdutoController;
import models.Produto;
import services.ProdutoService;

public class Inicial {
	
	public static void showMenu() {
		Scanner scan = new Scanner(System.in);
		
		ProdutoController contProd = new ProdutoController();
		int escolha;
		
		while(true) {
			
		System.out.println("======Menu======");
		System.out.println("1-Ver Armazem");
		System.out.println("2-Adicionar Produto");
		System.out.println("3-Remover Produto");
		System.out.println("4-Procurar Produto por Id");
		escolha = scan.nextInt();
		
		
		switch(escolha) {
		case 1:
			contProd.listAllProdController();
			break;
		case 2:
			contProd.createProdController();
			break;
		case 3:
			contProd.removeProdController();
			break;
		case 4:
			contProd.findByIdProdController();
			break;
		default:
			
			break;
		
		}
		
		
	}
	
}
	
}
