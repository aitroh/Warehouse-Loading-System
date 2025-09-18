package magallanes;

public class Truck {
	private String plate;
	private String driver;

	public Truck(String plate, String driver) {

		this.plate = plate;

		this.driver = driver;

	}

	public String toString() {

		return plate + " | " + driver;

	}

	public String getPlate() {
		return plate;
	}

	public String getDriver() {
		return driver;
	}

}
