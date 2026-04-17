package controllers;

import java.util.List;
import java.util.Scanner;

import models.Produto;
import services.ProdutoService;

public class ProdutoController {
	
	
	public static void createProdController() {
		Scanner scan = new Scanner(System.in);
		ProdutoService funcProd = new ProdutoService();
		
		String nome;
		double valor;
		int unidades;
		String descricao;
		System.out.println("==Criando um Produto==");
		System.out.println("Digite o nome do produto:");
		nome = scan.nextLine();
		System.out.println("Digite o valor do Produto");
		valor = scan.nextDouble();
		System.out.println("Digite o numero de unidades do produto");
		unidades = scan.nextInt();
		System.out.println("Digite a descrição do Produto");
		descricao = scan.nextLine();

		boolean conf = funcProd.createProd(nome, valor, unidades, descricao);
		
		if (conf) {
			System.out.println("Produto gerado com sucesso!!");
		} else {
			System.out.println("Falha ao gerar o Produto");
		}

		scan.close();
	}
	
	
	public static void listAllProdController(){
		ProdutoService funcProd = new ProdutoService();
		System.out.println(funcProd.listAll());
	}
	
	
	
	public static void removeProdController() {
		Scanner scan = new Scanner(System.in);
		ProdutoService funcProd = new ProdutoService();
		int idP;
		System.out.println("Digite o Id do produto que você quer apagar:");
		idP = scan.nextInt();
		funcProd.deleteProd(idP);
	
	}
	
	public static void findByIdProdController() {
		Scanner scan = new Scanner(System.in);
		ProdutoService funcProd = new ProdutoService();
		
		int idP;
		System.out.println("Digite o Id do produto que você quer encontrar");
		idP = scan.nextInt();
		Produto prodFind = funcProd.findById(idP);
		System.out.println(prodFind);
	}
	
	
	
	
	
	
}
