package magallanes;

public class Item {
	private String code;
	private String name;
	private String quantity;

	public Item(String code, String name, String quantity) {

		this.code = code;

		this.name = name;

		this.quantity = quantity;

	}

	public String toString() {

		return code + " | " + name + " | " + quantity;

	}

	public String getCode() {
		return code;
	}

	public String getName() {
		return name;
	}

	public String getQuantity() {
		return quantity;

	}

}
