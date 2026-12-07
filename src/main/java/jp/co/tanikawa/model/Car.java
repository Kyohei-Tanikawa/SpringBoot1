package jp.co.tanikawa.model;

public class Car {
	
	private int car_no;
	private String manu;
	private String name;
	private int price;
	//private int type_no;
	private Type type = new Type();
	private Fuel fuel = new Fuel();
	
	//合同表示
	public Car(int car_no,String manu, String name, int price,Type type,Fuel fuel) {
		setCar_no(car_no);
		setManu(manu);
		setName(name);
		setPrice(price);
		setType(type);
		setFuel(fuel);
		/*
		type.setType_no(type_no);
		fuel.setFuel_no(fuel_no);
		type.setType_no(type);
		fuel.setFuel_no(fuel);
		*/
	}
	
	public Car() {
	
	}
	
	public Car(int car_no,String manu, String name, int price,int type_no,int fuel_no) {
		setCar_no(car_no);
		setManu(manu);
		setName(name);
		setPrice(price);
		type.setType_no(type_no);
		fuel.setFuel_no(fuel_no);
	}
	
	public int getCar_no() {
		return car_no;
	}
	
	public String getManu() {
		return manu;
	}
	
	public String getName() {
		return name;
	}
	
	public int getPrice() {
		return price;
	}
	/*
	public int getType_no() {
		return type.getType_no();
	}
	
	public String getType() {
		return type.getType();
	}
	*/
	
	
	
	public void setCar_no(int car_no) {
		this.car_no = car_no;
	}

	public Type getType() {
		return type;
	}
	
	public Fuel getFuel() {
		return fuel;
	}
	public void setFuel(Fuel fuel) {
		this.fuel = fuel;
	}

	public void setType(Type type) {
		this.type = type;
	}

	public void setManu(String manu) {
		this.manu = manu;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public void setPrice(int price) {
		this.price = price;
	}
	/*
	public void setType_no(int type_no) {
		this.type.setType_no(type_no);
	}
	
	public void setType(Type type) {
		this.type = type;
	}
	
	
*/
}
