package service;

import java.util.ArrayList;
import java.util.List;

import model.Equipment;

public class EquipmentManager {
	private List<Equipment> equipmentList;

	public EquipmentManager() {
		this.equipmentList = new ArrayList<Equipment>();
	}

	public void addEquipment(Equipment equipment) {
		equipmentList.add(equipment);
	}

	public Equipment findById(int id) {
		for (Equipment item : equipmentList) {
			if (item.getId() == id) {
				return item;
			}
		}
		return null;
	}

	public List<Equipment> getAll() {
		return equipmentList;
	}

	public boolean isEmpty() {
		return equipmentList.isEmpty();
	}
}
