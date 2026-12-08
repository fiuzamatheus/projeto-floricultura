package cadastro_floricultura.entities;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Planta {

	private String tipo;
	private BigDecimal preco;
	private int quantidade;

	public Planta() {

	}

	public Planta(String tipo, BigDecimal preco, int quantidade) {
		setTipo(tipo);
		setPreco(preco);
		setQuantidade(quantidade);
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		if (tipo == null || tipo.trim().isEmpty()) {
			throw new IllegalArgumentException("Tipo da planta não pode ser vazio.");
		}
		this.tipo = tipo.trim();
	}

	public BigDecimal getPreco() {
		return preco;
	}

	public void setPreco(BigDecimal preco) {
		if (preco == null || preco.compareTo(BigDecimal.ZERO) < 0) {
			throw new IllegalArgumentException("Preço não pode ser negativo.");
		}
		this.preco = preco.setScale(2, RoundingMode.HALF_UP);
	}

	public int getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(int quantidade) {
		if (quantidade <= 0) {
			throw new IllegalArgumentException("Quantidade deve ser maior que zero.");
		}
		this.quantidade = quantidade;
	}

	public BigDecimal subTotal() {
		return preco.multiply(BigDecimal.valueOf(quantidade));
	}

	@Override
	public String toString() {
		return "TIPO: " + tipo
				+ " | PREÇO: R$" + preco.setScale(2, RoundingMode.HALF_UP).toPlainString()
				+ " | QUANTIDADE: " + quantidade
				+ "\nSUBTOTAL: R$" + subTotal().setScale(2, RoundingMode.HALF_UP).toPlainString();
	}
}
