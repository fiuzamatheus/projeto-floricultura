package cadastro_floricultura.program;

import java.math.BigDecimal;
import java.util.Date;
import java.util.Scanner;

import cadastro_floricultura.entities.Cliente;
import cadastro_floricultura.entities.Pedido;
import cadastro_floricultura.entities.Planta;

public class PedidosFloricultura {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try {
			System.out.println("CADASTRO DE PEDIDOS");
			System.out.println();

			Cliente cliente = lerCliente(sc);
			Pedido pedido = new Pedido(new Date(), cliente);

			int numeroPlantas = lerInt(sc, "Informe o numero de plantas: ", 1);

			for (int i = 1; i <= numeroPlantas; i++) {
				System.out.println();
				System.out.println("DADOS DO PEDIDO " + i + ":");
				String tipoPlanta = lerTexto(sc, "TIPO DE PLANTA: ");
				BigDecimal precoPlanta = lerPreco(sc, "PREÇO UNITÁRIO: ");
				int quantidadePlanta = lerInt(sc, "QUANTIDADE: ", 1);

				Planta planta = new Planta(tipoPlanta, precoPlanta, quantidadePlanta);
				pedido.addPlanta(planta);
			}
			System.out.println();
			System.out.println(pedido);
		} finally {
			sc.close();
		}
	}

	private static Cliente lerCliente(Scanner sc) {
		while (true) {
			String nome = lerTexto(sc, "NOME: ");
			long telefone = lerLong(sc, "TELEFONE: ", 1);
			if (!nome.isEmpty()) {
				return new Cliente(nome, telefone);
			}
			System.out.println("Nome inválido. Tente novamente.");
		}
	}

	private static String lerTexto(Scanner sc, String prompt) {
		System.out.print(prompt);
		return sc.nextLine().trim();
	}

	private static long lerLong(Scanner sc, String prompt, long minimo) {
		while (true) {
			System.out.print(prompt);
			String valor = sc.nextLine().trim();
			try {
				long n = Long.parseLong(valor);
				if (n >= minimo) {
					return n;
				}
				System.out.println("Valor deve ser maior ou igual a " + minimo + ".");
			} catch (NumberFormatException e) {
				System.out.println("Valor inválido. Digite um número inteiro.");
			}
		}
	}

	private static int lerInt(Scanner sc, String prompt, int minimo) {
		while (true) {
			System.out.print(prompt);
			String valor = sc.nextLine().trim();
			try {
				int n = Integer.parseInt(valor);
				if (n >= minimo) {
					return n;
				}
				System.out.println("Valor deve ser maior ou igual a " + minimo + ".");
			} catch (NumberFormatException e) {
				System.out.println("Valor inválido. Digite um número inteiro.");
			}
		}
	}

	private static BigDecimal lerPreco(Scanner sc, String prompt) {
		while (true) {
			System.out.print(prompt);
			String valor = sc.nextLine().trim();
			try {
				double preco = Double.parseDouble(valor);
				if (preco >= 0) {
					return BigDecimal.valueOf(preco);
				}
				System.out.println("Preço deve ser maior ou igual a zero.");
			} catch (NumberFormatException e) {
				System.out.println("Valor inválido. Digite um número.");
			}
		}
	}
}
