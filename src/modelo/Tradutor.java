package modelo;

import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class Tradutor {
	
	// Atributos privados
	private ArrayList<String> palavrasIngles = new ArrayList<>();
	private ArrayList<String> palavrasPortugues = new ArrayList<>();
	
	// Construtor - carrega o arquivo palavras.txt
	public Tradutor() {
		try {
			Scanner arquivo = new Scanner(new File("src/dados/palavras.txt"));
			
			while (arquivo.hasNextLine()) {
				String linha = arquivo.nextLine().trim();
				
				if (linha.isEmpty()) continue; // Pula linhas vazias
				
				String[] partes = linha.split("/");
				
				if (partes.length == 2) {
					palavrasIngles.add(partes[0].trim());
					palavrasPortugues.add(partes[1].trim());
				}
			}
			
			arquivo.close();
			
		} catch (Exception e) {
			System.out.println("Erro ao carregar arquivo: " + e.getMessage());
		}
	}
	
	// Traduz de inglês para português - retorna "inglês/português"
	public ArrayList<String> toPortugues(String palavraing) {
		ArrayList<String> resultado = new ArrayList<>();
		
		if (palavraing == null || palavraing.trim().isEmpty()) {
			return resultado;
		}
		
		// Separa por espaços para traduzir frases
		String[] palavras = palavraing.trim().split("\\s+");
		
		for (String palavra : palavras) {
			boolean encontrou = false;
			
			// Busca TODAS as traduções 
			for (int i = 0; i < palavrasIngles.size(); i++) {
				if (palavrasIngles.get(i).equalsIgnoreCase(palavra.trim())) {
					String par = palavrasIngles.get(i) + "/" + palavrasPortugues.get(i);
					resultado.add(par);
					encontrou = true;
					
				}
			}
			
			// Se não encontrou nenhuma tradução
			if (!encontrou && !palavra.trim().isEmpty()) {
				resultado.add(palavra + "/[não encontrada]");
			}
		}
		
		return resultado;
	}
	
	// Traduz de português para inglês - retorna "português/inglês"
	public ArrayList<String> toIngles(String palavraport) {
		ArrayList<String> resultado = new ArrayList<>();
		
		if (palavraport == null || palavraport.trim().isEmpty()) {
			return resultado;
		}
		
		// Separa por espaços para traduzir frases
		String[] palavras = palavraport.trim().split("\\s+");
		
		for (String palavra : palavras) {
			boolean encontrou = false;
			
			// Busca TODAS as traduções (SEM break!)
			for (int i = 0; i < palavrasPortugues.size(); i++) {
				if (palavrasPortugues.get(i).equalsIgnoreCase(palavra.trim())) {
					String par = palavrasPortugues.get(i) + "/" + palavrasIngles.get(i);
					resultado.add(par);
					encontrou = true;
					// NÃO TEM break aqui! Continua buscando outras traduções
				}
			}
			
			// Se não encontrou nenhuma tradução
			if (!encontrou && !palavra.trim().isEmpty()) {
				resultado.add(palavra + "/[não encontrada]");
			}
		}
		
		return resultado;
	}
	
	// Retorna todos os pares "português/inglês"
	public ArrayList<String> getPortugues() {
		ArrayList<String> resultado = new ArrayList<>();
		
		for (int i = 0; i < palavrasPortugues.size(); i++) {
			String par = palavrasPortugues.get(i) + "/" + palavrasIngles.get(i);
			resultado.add(par);
		}
		
		return resultado;
	}
	
	// Retorna todos os pares "inglês/português"
	public ArrayList<String> getIngles() {
		ArrayList<String> resultado = new ArrayList<>();
		
		for (int i = 0; i < palavrasIngles.size(); i++) {
			String par = palavrasIngles.get(i) + "/" + palavrasPortugues.get(i);
			resultado.add(par);
		}
		
		return resultado;
	}
}