package model;

public class Equipment {

	private static int nextId = 1;

	private int id;
	private String name;
	private double pricePerDay;
	private int totalRented;
	private int quantityAvailable;

	public Equipment(String name, double pricePerDay, int quantityAvailable) {
		this.id = nextId++;
		this.name = name;
		this.pricePerDay = pricePerDay;
		this.quantityAvailable = quantityAvailable;
		this.totalRented = 0;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public double getPricePerDay() {
		return pricePerDay;
	}

	public int getTotalRented() {
		return totalRented;
	}

	public int getQuantityAvailable() {
		return quantityAvailable;
	}

	public void decreaseQuantity(int amount) {
		this.quantityAvailable -= amount;
	}

	public void increaseQuantity(int amount) {
		this.quantityAvailable += amount;
	}

	public void incrementTotalRented(int amount) {
		this.totalRented += amount;
	}
}
