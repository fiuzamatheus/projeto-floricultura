package cadastro_floricultura.entities;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Pedido {
	
	SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
	
	private Date data;
	private Cliente cliente;
	private List<Planta> plantas = new ArrayList<Planta>();
	
	public Pedido() {
		
	}

	public Pedido(Date data, Cliente cliente) {
		this.data = data;
		this.cliente = cliente;
	}


	public Date getData() {
		return data;
	}

	public void setData(Date data) {
		this.data = data;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	public void addPlanta(Planta planta) {
		plantas.add(planta);
	}

	public void removePlanta(Planta planta) {
		plantas.remove(planta);
	}
	
	public double valorTotal() {
		double soma = 0;
		for(Planta p : plantas) {
			soma += p.subTotal();
		}
		return soma;
	}
	
	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("DADOS DO PEDIDO: \n");
		sb.append("\n");
		sb.append("DATA: " + sdf.format(data) + "\n");
		sb.append(cliente + "\n");
		sb.append("\n");
		sb.append("PLANTAS: " + "\n");
		for(Planta pl : plantas) {
			sb.append(pl + "\n");
		}
		sb.append("\n");
		sb.append("VALOR TOTAL: R$");
		sb.append(String.format("%.2f", valorTotal()));
		return sb.toString();
		
		
		
	}

}
