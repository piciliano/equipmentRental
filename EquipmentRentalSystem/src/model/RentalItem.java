package model;

public class RentalItem {
	private Equipment equipment;
	private int quantity;
	private int days;

	public RentalItem(Equipment equipment, int quantity, int days) {
		this.equipment = equipment;
		this.quantity = quantity;
		this.days = days;
	}

	public Equipment getEquipment() {
		return equipment;
	}

	public int getQuantity() {
		return quantity;
	}

	public int getDays() {
		return days;
	}

	public double calculateSubtotal() {
		return equipment.getPricePerDay() * quantity * days;
	}
}
