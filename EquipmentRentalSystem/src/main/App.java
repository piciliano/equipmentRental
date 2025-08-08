package main;

import java.util.List;
import java.util.Scanner;

import model.Client;
import model.Equipment;
import model.FrequentClient;
import model.RegularClient;
import model.Rental;
import model.RentalItem;
import service.ClientManager;
import service.EquipmentManager;
import service.RentalManager;

public class App {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		ClientManager clientManager = new ClientManager();
		EquipmentManager equipmentManager = new EquipmentManager();
		RentalManager rentalManager = new RentalManager();

		int option;
		do {
			System.out.println("\n=== Sistema de Aluguel de Equipamentos ===");
			System.out.println("1 - Registrar cliente");
			System.out.println("2 - Registrar equipamento");
			System.out.println("3 - Criar aluguel");
			System.out.println("4 - Listar aluguéis");
			System.out.println("5 - Marcar devolução");
			System.out.println("6 - Relatório: Equipamentos mais alugados");
			System.out.println("0 - Sair");
			System.out.print("Escolha uma opção: ");
			option = sc.nextInt();
			sc.nextLine();

			switch (option) {
			case 1:
				System.out.print("Digite o nome do cliente: ");
				String nomeCliente = sc.nextLine();
				System.out.print("Tipo (1 - Comum, 2 - Frequente): ");
				int tipo = sc.nextInt();
				sc.nextLine();

				Client cliente = (tipo == 2) ? new FrequentClient(nomeCliente) : new RegularClient(nomeCliente);
				clientManager.addClient(cliente);
				System.out.println("Cliente registrado com sucesso!");
				break;

			case 2:
				System.out.print("Digite o nome do equipamento: ");
				String nomeEquip = sc.nextLine();
				System.out.print("Preço por dia: ");
				double preco = sc.nextDouble();
				System.out.print("Quantidade disponível: ");
				int qtd = sc.nextInt();
				sc.nextLine();

				Equipment equipamento = new Equipment(nomeEquip, preco, qtd);
				equipmentManager.addEquipment(equipamento);
				System.out.println("Equipamento registrado com sucesso!");
				break;

			case 3:
				if (clientManager.isEmpty() || equipmentManager.isEmpty()) {
					System.out.println("É necessário registrar pelo menos um cliente e um equipamento primeiro!");
					break;
				}

				System.out.print("Digite o ID do cliente: ");
				int idCliente = sc.nextInt();
				sc.nextLine();
				Client clienteAluguel = clientManager.findById(idCliente);
				if (clienteAluguel == null) {
					System.out.println("Cliente não encontrado!");
					break;
				}

				Rental aluguel = new Rental(clienteAluguel);

				char maisItens;
				do {
					List<Equipment> listaEquip = equipmentManager.getAll();
					for (Equipment e : listaEquip) {
						System.out.println(
								e.getId() + " - " + e.getName() + " (Disponível: " + e.getQuantityAvailable() + ")");
					}
					System.out.print("Digite o ID do equipamento: ");
					int idEquip = sc.nextInt();
					sc.nextLine();
					Equipment equipamentoEscolhido = equipmentManager.findById(idEquip);
					if (equipamentoEscolhido == null) {
						System.out.println("Equipamento não encontrado!");
						break;
					}

					System.out.print("Digite a quantidade: ");
					int quantidade = sc.nextInt();
					sc.nextLine();

					System.out.print("Digite a quantidade de dias: ");
					int dias = sc.nextInt();
					sc.nextLine();

					aluguel.addItem(new RentalItem(equipamentoEscolhido, quantidade, dias));

					System.out.print("Adicionar outro item? (s/n): ");
					maisItens = sc.nextLine().charAt(0);
				} while (maisItens == 's' || maisItens == 'S');

				rentalManager.addRental(aluguel);
				System.out.println("Aluguel criado com sucesso! Total: R$ " + aluguel.calculateTotal());
				break;

			case 4:
				if (rentalManager.isEmpty()) {
					System.out.println("Nenhum aluguel registrado.");
					break;
				}
				for (Rental r : rentalManager.getAllRentals()) {
					System.out.println("Aluguel #" + r.getId() + " - Cliente: " + r.getClient().getName() + " | Data: "
							+ r.getFormattedRentalDate() + " | Devolvido: " + (r.isReturned() ? "Sim" : "Não"));
				}
				break;

			case 5:
				System.out.print("Digite o ID do aluguel para marcar devolução: ");
				int idAluguel = sc.nextInt();
				sc.nextLine();
				rentalManager.markAsReturned(idAluguel);
				System.out.println("Aluguel marcado como devolvido.");
				break;

			case 6:
				List<Equipment> listaEquip = equipmentManager.getAll();
				java.util.Collections.sort(listaEquip, new java.util.Comparator<Equipment>() {
					public int compare(Equipment a, Equipment b) {
						return Integer.valueOf(b.getTotalRented()).compareTo(a.getTotalRented());
					}
				});

				System.out.println("=== Relatório: Equipamentos mais alugados ===");
				for (Equipment e : listaEquip) {
					System.out.println(e.getName() + " - Total alugado: " + e.getTotalRented());
				}
				break;

			case 0:
				System.out.println("Encerrando o sistema...");
				break;

			default:
				System.out.println("Opção inválida!");
			}

		} while (option != 0);

		sc.close();
	}
}