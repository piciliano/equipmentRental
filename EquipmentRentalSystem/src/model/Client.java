package model;

public abstract class Client {

	private static int nextId = 1;

	private int id;
	protected String name;

	public Client(String name) {
		this.id = nextId++;
		this.name = name;
	}

	public abstract double applyDiscount(double total);

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}
}