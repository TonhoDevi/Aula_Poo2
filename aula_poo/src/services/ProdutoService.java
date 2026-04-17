package services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import models.Produto;
import repositorys.ProdutoRepository;

public class ProdutoService {

	public static double valorPorProduto(Produto prod) {
		double valor;
		valor = prod.getValor() * prod.getUnidades();
		return valor;
	}

	public static boolean createProd(String nomeProd, double valorProd, int unidadesProd, String descricaoProd) {
		Produto prod = new Produto();
		ProdutoRepository armazemData = new ProdutoRepository();
		
		
		
		prod.setNome(nomeProd);
		prod.setValor(valorProd);
		prod.setUnidades(unidadesProd);
		prod.setDescricao(descricaoProd);
		
		armazemData.armazem.add(prod);
		
		return true;
	}
	

	
	
	
	
	
	
	public static List<String> listAll() {
		ProdutoRepository armazemData = new ProdutoRepository();
		List<String> nomesProd = new ArrayList<>();

		for (int i = 0; i < armazemData.armazem.size(); i++) {
			nomesProd.add(armazemData.armazem.get(i).getNome());
		}
		return nomesProd;
	}
	
	public static void deleteProd(int idP) {
		ProdutoRepository armazemData = new ProdutoRepository();
		for (int i = 0; i < armazemData.armazem.size(); i++) {

			if (armazemData.armazem.get(i).getID() == idP) {

				armazemData.armazem.remove(i);

				return;
			}

		}
	}
	
	public static Produto findById(int idP) {
		
		ProdutoRepository armazemData = new ProdutoRepository();
		
		for(int i = 0; i<armazemData.armazem.size();i++) {
			if(armazemData.armazem.get(i).getID() == idP) {
				return armazemData.armazem.get(i);
			}
			
		}
		return null;
		
	}
	
	
	

}