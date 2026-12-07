package jp.co.tanikawa.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class TypeDAO {
	
	private static String url = "jdbc:oracle:thin:@//localhost:1521/FREEPDB1";
	private static String user_id = "Kyohei";
	private static String password = "Kyokushin11";
	
	public static void insert(int type_no, String type) {
		
		String sql = "insert into car_type values(?,?);";
		
		
		try(
				Connection con = DriverManager.getConnection(url,user_id,password);
				PreparedStatement ps = con.prepareStatement(sql);
					) {
			
			//?マークの部分を実データに差し替え
			//SQLインジェクションを防ぐ仕組みが中にある
			ps.setInt(1,type_no);
			ps.setString(2,type);
			;
			
			int num = ps.executeUpdate();
			System.out.println(num +"件のデータを保存しました。");
			
		} catch(Exception e) {
			System.out.println("接続エラーが発生しました。");
			System.out.println(e);
			e.printStackTrace();
			
			
		}
		
		
	}
	
	public static void updata(int type_no,String type) {
		
		String sql = "update car_type set type=? where type_no = ?;";
		
		try(
				Connection con = DriverManager.getConnection(url,user_id,password);
				PreparedStatement ps = con.prepareStatement(sql);
					) {
			
			//?マークの部分を実データに差し替え
			//SQLインジェクションを防ぐ仕組みが中にある
			ps.setString(1,type);
			ps.setInt(2,type_no);
			
			
			int num = ps.executeUpdate();
			System.out.println(num +"件のデータを更新しました。");
			
		} catch(Exception e) {
			System.out.println("接続エラーが発生しました。");
			System.out.println(e);
			
			
		}
		
		
		
	}
	
	
	public static ArrayList<Type> allSelect() {
		
		String sql = "SELECT * FROM car_type ORDER BY type_no ASC;";
		ArrayList <Type> list = new ArrayList <Type> ();
		
		//Vegetable v = null;
		
		try(
			Connection con = DriverManager.getConnection(url,user_id,password);
			PreparedStatement ps = con.prepareStatement(sql);
				) {
					ResultSet rs = ps.executeQuery();
					
				
					while(rs.next())  {
						int type_no = rs.getInt("type_no");
						String type = rs.getString("type");
						list.add(new Type(type_no,type));
					}
				
			
			
		} catch(Exception e) {
			System.out.println("接続エラーが発生しました。");
			System.out.println(e);
		}
		
		return list;
		
		
		
		
	}
	
	public static void delete(int type_no) {
		
		String sql = "delete from car_type where type_no = ?;";
		
		try(
				Connection con = DriverManager.getConnection(url,user_id,password);
				PreparedStatement ps = con.prepareStatement(sql);
					) {
			
			//?マークの部分を実データに差し替え
			//SQLインジェクションを防ぐ仕組みが中にある
			ps.setInt(1,type_no);
			
			
			int num = ps.executeUpdate();
			System.out.println(num +"件のデータを削除しました。");
			
		} catch(Exception e) {
			System.out.println("接続エラーが発生しました。");
			System.out.println(e);
			
			
		}
	}
	
	
}
