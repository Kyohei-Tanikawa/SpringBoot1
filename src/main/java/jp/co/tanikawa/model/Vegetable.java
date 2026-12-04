package jp.co.tanikawa.model;

public class Vegetable {
	
	private String v_id;
	private String name;
	private int price;
	
	public Vegetable(String v_id, String name, int price) {
		setV_id(v_id);
		setName(name);
		setPrice(price);
	}
	
	
	public String getV_id() {
		return v_id;
	}
	
	public String getName() {
		return name;
	}
	
	public int getPrice() {
		return price;
	}
	

	public void setV_id(String v_id) {
		this.v_id = v_id;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public void setPrice(int price) {
		this.price = price;
	}

}
