package model.estrutura;

public class No<String> {
	private String endereco;
	private boolean bitR;
	private No<String> proximo;
	
	public No(String endereco) {
		this.proximo = null;
		this.endereco = endereco;
	}
	
	public String getEndereco() {
		return this.endereco;
	}
	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}
	
	public No<String> getProximo() {
		return proximo;
	}
	public void setProximo(No<String> proximo) {
		this.proximo = proximo;
	}
	
	public boolean getBitR() {
		return this.bitR;
	}
	public void referenciar(boolean bitR) {
		this.bitR = bitR;
	}
}