package cadastro_floricultura.program;


import java.text.ParseException;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;

import cadastro_floricultura.entities.Cliente;
import cadastro_floricultura.entities.Pedido;
import cadastro_floricultura.entities.Planta;

public class PedidosFloricultura {

	public static void main(String[] args) throws ParseException {
		Scanner sc = new Scanner(System.in);
		Locale.setDefault(Locale.US);
		
		System.out.println("CADASTRO DE PEDIDOS");
		System.out.println();
		System.out.println("Informe os dados do cliente: ");
		System.out.print("NOME: ");
		String nome = sc.nextLine();
		System.out.println("TELEFONE: ");
		int telefone = sc.nextInt();
		
		Cliente cliente = new Cliente(nome, telefone);
		
		Pedido pedido = new Pedido(new Date(), cliente);
		
		System.out.println("Informe o numero de plantas: ");
		int N = sc.nextInt();
		
		for(int i=1; i <= N; i++) {
		System.out.print("DADOS DO PEDIDO " + i + ":");
		System.out.println();
		System.out.print("TIPO DE PLANTA: ");
		sc.nextLine();
		String tipoPlanta = sc.nextLine();
		System.out.print("PREÇO UNITÁRIO: ");
		double precoPlanta = sc.nextDouble();
		System.out.print("QUANTIDADE: ");
		int quantidadePlanta = sc.nextInt();
		
		Planta planta = new Planta(tipoPlanta, precoPlanta, quantidadePlanta);
		
		pedido.addPlanta(planta);
	}
		System.out.println();
		System.out.println(pedido);

		
		
	}
}