package jp.co.tanikawa.model;

public class Fuel {
	
	private int fuel_no;
	private String fuel;
	
	
	public Fuel(int fuel_no,String fuel) {
		
		setFuel_no(fuel_no);
		setFuel(fuel);
	}
	
	public Fuel() {
		
		
	}
	
	public int getFuel_no() {
		return fuel_no;
	}
	
	public String getFuel() {
		return fuel;
	}
	
	
	
	
	public void setFuel_no(int fuel_no) {
		this.fuel_no = fuel_no;
	}

	public void setFuel(String fuel) {
		this.fuel = fuel;
	}

}
