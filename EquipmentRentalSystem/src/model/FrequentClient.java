package model;

public class FrequentClient extends Client {

	public FrequentClient(String name) {
		super(name);
	}

	@Override
	public double applyDiscount(double total) {
		return total * 0.85;
	}
}
