package service;

import java.util.ArrayList;
import java.util.List;

import model.Rental;

public class RentalManager {
	private List<Rental> rentals;

	public RentalManager() {
		this.rentals = new ArrayList<Rental>();
	}

	public void addRental(Rental rental) {
		rentals.add(rental);
	}

	public Rental findById(int id) {
		for (Rental item : rentals) {
			if (item.getId() == id) {
				return item;
			}
		}
		return null;
	}

	public void markAsReturned(int id) {
		Rental rental = findById(id);
		if (rental != null && !rental.isReturned()) {
			rental.markReturned();
		}
	}

	public List<Rental> getAllRentals() {
		return rentals;
	}

	public boolean isEmpty() {
		return rentals.isEmpty();
	}

	public List<Rental> getReturnedRentals() {
		List<Rental> list = new ArrayList<Rental>();
		for (Rental item : rentals) {
			if (item.isReturned()) {
				list.add(item);
			}
		}
		return list;
	}
}
