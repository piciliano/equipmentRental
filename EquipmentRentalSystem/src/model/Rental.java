package model;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;

public class Rental {

	private static int nextId = 1;

	private int id;
	private Client client;
	private List<RentalItem> items;
	private Date rentalDate;
	private boolean returned;

	public Rental(Client client) {
		this.id = nextId++;
		this.client = client;
		this.items = new LinkedList<RentalItem>();
		this.rentalDate = new Date();
		this.returned = false;
	}

	public boolean addItem(RentalItem item) {
		Equipment equipment = item.getEquipment();
		int quantity = item.getQuantity();

		if (equipment.getQuantityAvailable() >= quantity) {
			this.items.add(item);
			equipment.decreaseQuantity(quantity);
			equipment.incrementTotalRented(quantity);
			return true;
		} else {
			System.out.println("Equipamento '" + equipment.getName() + "' sem estoque disponível.");
			return false;
		}
	}

	public boolean removeItem(Equipment equipment) {
		for (int i = 0; i < items.size(); i++) {
			RentalItem item = items.get(i);
			if (item.getEquipment().getId() == equipment.getId()) {
				items.remove(i);
				equipment.increaseQuantity(item.getQuantity());
				return true;
			}
		}
		System.out.println("Equipamento '" + equipment.getName() + "' não está neste aluguel.");
		return false;
	}

	public int getId() {
		return id;
	}

	public Client getClient() {
		return client;
	}

	public List<RentalItem> getItems() {
		return items;
	}

	public String getFormattedRentalDate() {
		SimpleDateFormat dateFormatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		return dateFormatter.format(rentalDate);
	}

	public boolean isReturned() {
		return returned;
	}

	public void markReturned() {
		this.returned = true;
	}

	public double calculateTotal() {
		double total = 0;
		for (RentalItem item : items) {
			total += item.calculateSubtotal();
		}
		return client.applyDiscount(total);
	}
}
