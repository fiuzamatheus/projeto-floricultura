package cadastro_floricultura.entities;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Pedido {

	private static final SimpleDateFormat SDF = new SimpleDateFormat("dd/MM/yyyy HH:mm");

	private Date data;
	private Cliente cliente;
	private List<Planta> plantas = new ArrayList<Planta>();

	public Pedido() {

	}

	public Pedido(Date data, Cliente cliente) {
		setData(data);
		setCliente(cliente);
	}

	public Date getData() {
		return data;
	}

	public void setData(Date data) {
		if (data == null) {
			throw new IllegalArgumentException("Data não pode ser nula.");
		}
		this.data = data;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		if (cliente == null) {
			throw new IllegalArgumentException("Cliente não pode ser nulo.");
		}
		this.cliente = cliente;
	}

	public void addPlanta(Planta planta) {
		if (planta == null) {
			throw new IllegalArgumentException("Planta não pode ser nula.");
		}
		plantas.add(planta);
	}

	public void removePlanta(Planta planta) {
		if (planta == null || !plantas.remove(planta)) {
			throw new IllegalArgumentException("Planta não pertence ao pedido.");
		}
	}

	public BigDecimal valorTotal() {
		BigDecimal total = BigDecimal.ZERO;
		for (Planta p : plantas) {
			total = total.add(p.subTotal());
		}
		return total;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("DADOS DO PEDIDO: \n");
		sb.append("DATA: " + SDF.format(data) + "\n");
		sb.append(cliente.toString()).append("\n");
		sb.append("\nPLANTAS: \n");
		for (Planta pl : plantas) {
			sb.append(pl).append("\n");
		}
		sb.append("\nVALOR TOTAL: R$");
		sb.append(valorTotal().setScale(2, RoundingMode.HALF_UP).toPlainString());
		return sb.toString();
	}
}
