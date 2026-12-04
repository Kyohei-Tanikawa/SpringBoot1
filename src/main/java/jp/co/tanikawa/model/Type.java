package jp.co.tanikawa.model;

public class Type {
	
	private int type_no;
	private String type;
	
	
	public Type(int type_no,String type) {
		
		setType_no(type_no);
		setType(type);
	}
	
	public Type() {
		
		
	}
	
	public int getType_no() {
		return type_no;
	}
	
	public String getType() {
		return type;
	}
	
	
	
	
	public void setType_no(int type_no) {
		this.type_no = type_no;
	}

	public void setType(String type) {
		this.type = type;
	}
	
	

}
