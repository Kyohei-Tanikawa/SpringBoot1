package jp.co.tanikawa.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class FuelDAO {
	
	private static String url = "jdbc:oracle:thin:@//localhost:1521/FREEPDB1";
	private static String user_id = "Kyohei";
	private static String password = "Kyokushin11";
	
	public static void insert(int fuel_no, String fuel) {
		
		String sql = "insert into fuel_type values(?,?);";
		
		
		try(
				Connection con = DriverManager.getConnection(url,user_id,password);
				PreparedStatement ps = con.prepareStatement(sql);
					) {
			
			//?マークの部分を実データに差し替え
			//SQLインジェクションを防ぐ仕組みが中にある
			ps.setInt(1,fuel_no);
			ps.setString(2,fuel);
			;
			
			int num = ps.executeUpdate();
			System.out.println(num +"件のデータを保存しました。");
			
		} catch(Exception e) {
			System.out.println("接続エラーが発生しました。");
			System.out.println(e);
			e.printStackTrace();
			
			
		}
		
		
	}
	
	public static void updata(int fuel_no,String fuel) {
		
		String sql = "update fuel_type set fuel=? where fuel_no = ?;";
		
		try(
				Connection con = DriverManager.getConnection(url,user_id,password);
				PreparedStatement ps = con.prepareStatement(sql);
					) {
			
			//?マークの部分を実データに差し替え
			//SQLインジェクションを防ぐ仕組みが中にある
			ps.setString(1,fuel);
			ps.setInt(2,fuel_no);
			
			
			int num = ps.executeUpdate();
			System.out.println(num +"件のデータを更新しました。");
			
		} catch(Exception e) {
			System.out.println("接続エラーが発生しました。");
			System.out.println(e);
			
			
		}
		
		
		
	}
	
	
	public static ArrayList<Fuel> allSelect() {
		
		String sql = "SELECT * FROM fuel_type ORDER BY fuel_no ASC;";
		ArrayList <Fuel> list = new ArrayList <Fuel> ();
		
		//Vegetable v = null;
		
		try(
			Connection con = DriverManager.getConnection(url,user_id,password);
			PreparedStatement ps = con.prepareStatement(sql);
				) {
					ResultSet rs = ps.executeQuery();
					
				
					while(rs.next())  {
						int fuel_no = rs.getInt("fuel_no");
						String fuel = rs.getString("fuel");
						list.add(new Fuel(fuel_no,fuel));
					}
				
			
			
		} catch(Exception e) {
			System.out.println("接続エラーが発生しました。");
			System.out.println(e);
		}
		
		return list;
		
		
		
		
	}
	
	public static void delete(int fuel_no) {
		
		String sql = "delete from fuel_type where fuel_no = ?;";
		
		try(
				Connection con = DriverManager.getConnection(url,user_id,password);
				PreparedStatement ps = con.prepareStatement(sql);
					) {
			
			//?マークの部分を実データに差し替え
			//SQLインジェクションを防ぐ仕組みが中にある
			ps.setInt(1,fuel_no);
			
			
			int num = ps.executeUpdate();
			System.out.println(num +"件のデータを削除しました。");
			
		} catch(Exception e) {
			System.out.println("接続エラーが発生しました。");
			System.out.println(e);
			
			
		}
	}

}
