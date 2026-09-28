package cadastro_floricultura.entities;

public class Planta {
	
	private String tipo;
	private Double preco;
	private Integer quantidade;
	
	public Planta() {
		
	}

	public Planta(String tipo, Double preco, Integer quantidade) {
		this.tipo = tipo;
		this.preco = preco;
		this.quantidade = quantidade;
		
	}
	

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public Double getPreco() {
		return preco;
	}

	public void setPreco(Double preco) {
		this.preco = preco;
	}
	
	public Integer getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(Integer quantidade) {
		this.quantidade = quantidade;
	}
	
	public double subTotal() {
		return preco * quantidade;
	}
		
	@Override
	public String toString() {
		return "TIPO: " 
				+ tipo
				+ " | "
				+ "PREÇO: R$"
				+ String.format("%.2f", preco)
				+ " | "
				+ "QUANTIDADE: "
				+ 	quantidade + "\n"
				+ "SUBTOTAL: R$"
				+ String.format("%.2f", subTotal());
	}

}
