package model;

public class RegularClient extends Client {

	public RegularClient(String name) {
		super(name);
	}

	@Override
	public double applyDiscount(double total) {
		return total;
	}
}
