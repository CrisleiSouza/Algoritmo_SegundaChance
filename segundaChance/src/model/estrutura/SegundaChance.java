package model.estrutura;

import java.lang.Exception;
import model.estrutura.No;

public class SegundaChance<String> {
	private No<String> inicio = null;
	private No<String> ultimo = null;
	
	// acessar: recebe um endereco acessado, referenciando o no como true
	//enqueue:	adiciona um elemento no fim da fifo
	//dequeue:	remove o primeiro elemento da fifo
	
	public void acessar (String endereco) throws IllegalArgumentException {
		if (this.inicio == null)
			throw new IllegalArgumentException("Lista vazia");
		
		No<String> buffer = this.inicio;
		
		do {
			if (buffer.getEndereco() == endereco) {
				buffer.referenciar(true);
				System.out.println("Endereco: " + buffer.getEndereco() + " acessado!");
				break;
			}
			buffer = buffer.getProximo();
		} while (buffer != null);
		
		if (buffer == null)
			throw new IllegalArgumentException("Não foi possivel localizar o endereco " + endereco);
	}
	
	public void enqueue(String endereco) {
		No<String> novo = new No<>(endereco);
		if (this.inicio == null) {
			this.inicio = novo;
		} else {
			this.ultimo.setProximo(novo);
		}
		this.ultimo = novo;
		novo.referenciar(true);
		System.out.println("Endereco adicionado: " + novo.getEndereco());
	}
	
	public No<String> dequeue() throws IllegalArgumentException{
		if (this.inicio == null) {
			throw new IllegalArgumentException("Fila vazia.");
		}
		
		No<String> primeiro = this.inicio;
		this.inicio = primeiro.getProximo();
		
		if (primeiro.getBitR() == true) {
			this.ultimo.setProximo(primeiro);
			this.ultimo = primeiro;
			primeiro.referenciar(false);
			primeiro.setProximo(null);
			System.out.println(primeiro.getEndereco() + " movido para fim da fila.");
			return null;
		} else {
			primeiro.setProximo(null);
			System.out.println("No removido: " + primeiro.getEndereco());
			return primeiro;
		}
	}
}