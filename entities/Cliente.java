package cadastro_floricultura.entities;

public class Cliente {
	
	private String nome;
	private Integer telefone;
	
	public Cliente() {
		
	}

	public Cliente(String nome, Integer telefone) {
		this.nome = nome;
		this.telefone = telefone;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Integer getTelefone() {
		return telefone;
	}

	public void setTelefone(Integer telefone) {
		this.telefone = telefone;
	}
	
	@Override
	public String toString() {
		return "NOME: "
				+ nome + "\n" 
				+ "TELEFONE: "
				+ telefone;
	}
	
}
