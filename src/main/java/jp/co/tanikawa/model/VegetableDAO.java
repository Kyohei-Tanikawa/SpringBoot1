package jp.co.tanikawa.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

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

}
