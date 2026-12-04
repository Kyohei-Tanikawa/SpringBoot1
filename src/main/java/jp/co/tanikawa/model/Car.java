package jp.co.tanikawa.model;

public class Car {
	
	private int car_no;
	private String manu;
	private String name;
	private int price;
	//private int type_no;
	private Type type = new Type();
	
	public Car(int car_no,String manu, String name, int price,Type type) {
		setCar_no(car_no);
		setManu(manu);
		setName(name);
		setPrice(price);
		setType(type);
	}
	
	public Car() {
	
	}
	
	public Car(int car_no,String manu, String name, int price,int type_no) {
		setCar_no(car_no);
		setManu(manu);
		setName(name);
		setPrice(price);
		type.setType_no(type_no);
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
