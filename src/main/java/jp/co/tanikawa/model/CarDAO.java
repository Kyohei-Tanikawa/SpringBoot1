package jp.co.tanikawa.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class CarDAO {
	
	private static String url = "jdbc:oracle:thin:@//localhost:1521/FREEPDB1";
	private static String user_id = "Kyohei";
	private static String password = "Kyokushin11";
	
	public static void insert(int car_no, String manu, String name, int price, int type_no) {
		
		String sql = "insert into car values(?,?,?,?,?);";
		
		
		try(
				Connection con = DriverManager.getConnection(url,user_id,password);
				PreparedStatement ps = con.prepareStatement(sql);
					) {
			
			//?マークの部分を実データに差し替え
			//SQLインジェクションを防ぐ仕組みが中にある
			ps.setInt(1,car_no);
			ps.setString(2,manu);
			ps.setString(3,name);
			ps.setInt(4,price);
			ps.setInt(5,type_no);
			
			int num = ps.executeUpdate();
			System.out.println(num +"件のデータを保存しました。");
			
		} catch(Exception e) {
			System.out.println("接続エラーが発生しました。");
			System.out.println(e);
			e.printStackTrace();
			
			
		}
		
		
	}
	
	public static void updata(int car_no,String manu, String name,int price,int type_no) {
		
		String sql = "update car set manufacturer=?,car_name = ?,price = ?,type_no=? where car_no = ?;";
		
		try(
				Connection con = DriverManager.getConnection(url,user_id,password);
				PreparedStatement ps = con.prepareStatement(sql);
					) {
			
			//?マークの部分を実データに差し替え
			//SQLインジェクションを防ぐ仕組みが中にある
			ps.setString(1,manu);
			ps.setString(2,name);
			ps.setInt(3,price);
			ps.setInt(4,type_no);
			ps.setInt(5,car_no);
			
			int num = ps.executeUpdate();
			System.out.println(num +"件のデータを保存しました。");
			
		} catch(Exception e) {
			System.out.println("接続エラーが発生しました。");
			System.out.println(e);
			
			
		}
		
		
		
	}
	
	
	public static ArrayList<Car> allSelect() {
		
		String sql = "SELECT * FROM car ORDER BY car_no ASC;";
		ArrayList <Car> list = new ArrayList <Car> ();
		
		//Vegetable v = null;
		
		try(
			Connection con = DriverManager.getConnection(url,user_id,password);
			PreparedStatement ps = con.prepareStatement(sql);
				) {
					ResultSet rs = ps.executeQuery();
					
				
					while(rs.next())  {
						int car_no = rs.getInt("car_no");
						String manu = rs.getString("manufacturer");
						String name = rs.getString("car_name");
						int price = rs.getInt("price");
						int type_no = rs.getInt("type_no");
						list.add(new Car(car_no,manu, name,price, type_no));
					}
				
			
			
		} catch(Exception e) {
			System.out.println("接続エラーが発生しました。");
			System.out.println(e);
		}
		
		return list;
		
		
		
		
	}
	
	public static void delete(int car_no) {
		
		String sql = "delete from car where car_no = ?;";
		
		try(
				Connection con = DriverManager.getConnection(url,user_id,password);
				PreparedStatement ps = con.prepareStatement(sql);
					) {
			
			//?マークの部分を実データに差し替え
			//SQLインジェクションを防ぐ仕組みが中にある
			ps.setInt(1,car_no);
			
			
			int num = ps.executeUpdate();
			System.out.println(num +"件のデータを削除しました。");
			
		} catch(Exception e) {
			System.out.println("接続エラーが発生しました。");
			System.out.println(e);
			
			
		}
	}
	
	//innerjoin
	public static ArrayList<Car> SelectInnerjoin() {
		
		String sql = "SELECT car.car_no, car.manufacturer, car.car_name, car.price, car.type_no, car_type.type from car inner join car_type on car.type_no = car_type .type_no ORDER BY car_no ASC;";
		ArrayList <Car> list = new ArrayList <Car> ();
		
		//Vegetable v = null;
		
		try(
			Connection con = DriverManager.getConnection(url,user_id,password);
			PreparedStatement ps = con.prepareStatement(sql);
				) {
					ResultSet rs = ps.executeQuery();
					
				
					while(rs.next())  {
						int car_no = rs.getInt("car_no");
						String manu = rs.getString("manufacturer");
						String name = rs.getString("car_name");
						int price = rs.getInt("price");
						int type_no = rs.getInt("type_no");
						String type_name = rs.getString("type");
						Type type = new Type(type_no, type_name);
						list.add(new Car(car_no,manu, name,price, type));
					}
				
			
			
		} catch(Exception e) {
			System.out.println("接続エラーが発生しました。");
			System.out.println(e);
		}
		
		return list;
		
		
		
		
	}
	


}
