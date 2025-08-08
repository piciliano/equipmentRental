package service;

import java.util.ArrayList;
import java.util.List;

import model.Client;

public class ClientManager {
	private List<Client> clients;

	public ClientManager() {
		clients = new ArrayList<Client>();
	}

	public void addClient(Client client) {
		clients.add(client);
	}

	public Client findById(int id) {
		for (Client item : clients) {
			if (item.getId() == id) {
				return item;
			}
		}
		return null;
	}

	public boolean isEmpty() {
		return clients.isEmpty();
	}
}
