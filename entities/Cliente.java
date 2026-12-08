package cadastro_floricultura.entities;

public class Cliente {

	private String nome;
	private long telefone;

	public Cliente() {
	}

	public Cliente(String nome, long telefone) {
		this.nome = validarNome(nome);
		this.telefone = validarTelefone(telefone);
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = validarNome(nome);
	}

	public long getTelefone() {
		return telefone;
	}

	public void setTelefone(long telefone) {
		this.telefone = validarTelefone(telefone);
	}

	private static String validarNome(String nome) {
		if (nome == null || nome.trim().isEmpty()) {
			throw new IllegalArgumentException("Nome do cliente não pode ser vazio.");
		}
		return nome.trim();
	}

	private static long validarTelefone(long telefone) {
		if (telefone <= 0) {
			throw new IllegalArgumentException("Telefone inválido.");
		}
		return telefone;
	}

	@Override
	public String toString() {
		return "NOME: " + nome + "\nTELEFONE: " + telefone;
	}
}
