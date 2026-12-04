package jp.co.tanikawa.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class VegetableDAO {
	
	private static String url = "jdbc:oracle:thin:@//localhost:1521/FREEPDB1";
	private static String user_id = "Kyohei";
	private static String password = "Kyokushin11";
	
	public static void insert(String v_id, String name, int price) {
		
		String sql = "insert into vegetable values(?,?,?);";
		
		
		try(
				Connection con = DriverManager.getConnection(url,user_id,password);
				PreparedStatement ps = con.prepareStatement(sql);
					) {
			
			//?マークの部分を実データに差し替え
			//SQLインジェクションを防ぐ仕組みが中にある
			ps.setString(1,v_id);
			ps.setString(2,name);
			ps.setInt(3,price);
			
			int num = ps.executeUpdate();
			System.out.println(num +"件のデータを保存しました。");
			
		} catch(Exception e) {
			System.out.println("接続エラーが発生しました。");
			System.out.println(e);
			e.printStackTrace();
			
			
		}
		
		
	}
	
	public static void updata(String v_id, String name,int price) {
		
		String sql = "update vegetable set name = ?,price = ? where v_id = ?;";
		
		try(
				Connection con = DriverManager.getConnection(url,user_id,password);
				PreparedStatement ps = con.prepareStatement(sql);
					) {
			
			//?マークの部分を実データに差し替え
			//SQLインジェクションを防ぐ仕組みが中にある
			ps.setString(1,name);
			ps.setInt(2,price);
			ps.setString(3,v_id);
			
			int num = ps.executeUpdate();
			System.out.println(num +"件のデータを保存しました。");
			
		} catch(Exception e) {
			System.out.println("接続エラーが発生しました。");
			System.out.println(e);
			
			
		}
		
		
		
	}
	
	
	public static ArrayList<Vegetable> allSelect() {
		
		String sql = "SELECT * FROM vegetable ORDER BY v_id ASC;";
		ArrayList <Vegetable> list = new ArrayList <Vegetable> ();
		
		//Vegetable v = null;
		
		try(
			Connection con = DriverManager.getConnection(url,user_id,password);
			PreparedStatement ps = con.prepareStatement(sql);
				) {
					ResultSet rs = ps.executeQuery();
					
				
					while(rs.next())  {
						String v_id = rs.getString("v_id");
						String name = rs.getString("name");
						int price = rs.getInt("price");
						list.add(new Vegetable(v_id, name,price));
					}
				
			
			
		} catch(Exception e) {
			System.out.println("接続エラーが発生しました。");
			System.out.println(e);
		}
		
		return list;
		
		
		
		
	}
	
	public static void delete(String v_id) {
		
		String sql = "delete from vegetable where v_id = ?;";
		
		try(
				Connection con = DriverManager.getConnection(url,user_id,password);
				PreparedStatement ps = con.prepareStatement(sql);
					) {
			
			//?マークの部分を実データに差し替え
			//SQLインジェクションを防ぐ仕組みが中にある
			ps.setString(1,v_id);
			
			
			int num = ps.executeUpdate();
			System.out.println(num +"件のデータを削除しました。");
			
		} catch(Exception e) {
			System.out.println("接続エラーが発生しました。");
			System.out.println(e);
			
			
		}
	}
			
	

}
