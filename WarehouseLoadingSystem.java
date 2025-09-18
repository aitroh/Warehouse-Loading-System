package magallanes;

import java.util.*;

public class WarehouseLoadingSystem {

	private static ArrayDeque<Item> warehouseStack = new ArrayDeque<>();

	private static ArrayDeque<Truck> truckQueue = new ArrayDeque<>();

	private static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		int choice;

		do {

			System.out.println("\n --Warehouse Loading System--");

			System.out.println("[1] Store container (push)");

			System.out.println("[2] View warehouse containers");

			System.out.println("[3] Register arriving truck (enqueue)");

			System.out.println("[4] View waiting trucks");

			System.out.println("[5] Load next truck (pop item + poll truck)");

			System.out.println("[0] Exit");

			System.out.print("Choose: ");

			choice = Integer.parseInt(sc.nextLine());

			if (choice == 1) {
				storeItem();
			} else if (choice == 2) {
				viewItem();
			} else if (choice == 3) {
				registerTruck();
			} else if (choice == 4) {
				viewTruck();
			} else if (choice == 5) {
			    loadNextTruck();

			} else if (choice == 0) {

				System.out.println("Exit");

			} else {

				System.out.println("Invalid choice!!!!!!!!!!!!!!");

			}

		} while (choice != 0);

	}

	private static void storeItem() {

		System.out.print("Enter Code: ");

		String code = sc.nextLine();

		System.out.print("Enter Name: ");

		String name = sc.nextLine();

		System.out.print("Enter Quantity: ");

		String quantity = sc.nextLine();

		Item item = new Item(code, name, quantity);

		warehouseStack.push(item);

		System.out.println("\nStored: " + item);

	}

	private static void viewItem() {

		if (warehouseStack.isEmpty()) {

			System.out.println("No item at the truck.");

			return;

		}

		System.out.println("\nTOP →");

		for (Item item : warehouseStack) {

			System.out.printf("%-6s | %-12s | %-6s%n",

					item.getCode(), item.getName(), item.getQuantity());

		}

		System.out.println("← BOTTOM");

	}

	private static void registerTruck() {

		System.out.print("Enter Truck Plate: ");

		String plate = sc.nextLine();

		System.out.print("Enter Driver Name: ");

		String driver = sc.nextLine();

		Truck t = new Truck(plate, driver);

		truckQueue.offer(t);

		System.out.println("\nRegistered: " + t);

	}

	private static void viewTruck() {

		if (truckQueue.isEmpty()) {

			System.out.println("No trucks waiting.");

			return;

		}
		System.out.println("\nFRONT →");
		for (Truck t : truckQueue) {
			System.out.printf("%-6s | %-12s ", t.getPlate(), t.getDriver());

		}
		 System.out.println("←REAR");
	}

	private static void loadNextTruck() {

		if (warehouseStack.isEmpty()) {

			System.out.println("No item available to load!");

			return;

		}

		if (truckQueue.isEmpty()) {

			System.out.println("No ships waiting at the dock!");

			return;

		}

		Item item = warehouseStack.pop();  

		Truck t = truckQueue.poll(); 

		System.out.println("\nLoaded: " + item + " → " + t);

		System.out.println("Remaining items in warehouse: " + warehouseStack.size());

		System.out.println("Remaining trucks waiting: " + truckQueue.size());

	}

}
