package jp.co.tanikawa.controller;
import java.util.Random;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class MainController {
	
	@RequestMapping("/lesson_01_program")
	public String lesson_01(Model m) {
		
		int r = new Random().nextInt(10);
		m.addAttribute("random_value",r);
		
		
		return "lesson_01_result";
	}
	
	@RequestMapping("/saikoro")
	public String saikoro(Model m) {
		
		int r = new Random().nextInt(6)+1;
		m.addAttribute("saikoro_value", r);
		
		return "saikoro_result";
	}
	
	@RequestMapping("/coupon")
	public String coupon(Model m) {
		
		int r = new Random().nextInt(10);
		String msg = "";
		if(r<=3) {
			msg = "ハズレ";
		}else if(r<=6) {
			msg = "10％offクーポンGet！";
		}else if(r<=8) {
			msg = "20％offクーポンGet！";
		} else {
			msg = "30％offクーポンGet！";
		}
		
		
		m.addAttribute("coupon_value", msg);
		
		return "coupon_result";
	}
	
	@RequestMapping("rate_dollar")
	public String rate_dollar(HttpServletRequest req, Model m, HttpSession s) {
		
		//リクエスト内にある入力値(パラメータ)の受け取り
		String input = req.getParameter("yen");
		System.out.println(input);
		
		//計算
		int yen = Integer.parseInt(input);
		int dollar = yen/159;
		System.out.println(dollar);
		
		//計算結果を保存
		m.addAttribute("yen",yen);
		//m.addAttribute("dollar",dollar);
		
		s.setAttribute("dollar",dollar);
		
		
		return "rate_dollar_result";
	}
	
	@RequestMapping("rate_euro")
	public String rate_euro(HttpServletRequest req, Model m) {
		
		//リクエスト内にある入力値(パラメータ)の受け取り
		String input = req.getParameter("yen");
		System.out.println(input);
		
		//計算
		double yen = Double.parseDouble(input);
		double euro = yen/174;
		double euro1 = Math.round((euro*100)/100.0);
		System.out.println(euro1);
		
		//計算結果を保存
		m.addAttribute("yen",yen);
		m.addAttribute("euro",euro1);
		
		
		return "rate_euro_result";
	}
	
	
	@RequestMapping("toi_1")
	public String toi_1(HttpSession s){
		
		//自分のセッション情報を全消去
		s.invalidate();
		
		return "toi_1_syutudai";
	}
	
	@RequestMapping("toi_2")
	public String toi_2(HttpSession s,HttpServletRequest req){
		
		//問1で選択した情報をセッションへ保存する
		String toi_1 = req.getParameter("yama");
		System.out.println(toi_1);
		s.setAttribute("toi_1", toi_1);
		
		
		return "toi_2_syutudai";
	}
	
	@RequestMapping("toi_3")
	public String toi_3(HttpSession s,HttpServletRequest req){
		
		//問1で選択した情報をセッションへ保存する
		String toi_2 = req.getParameter("jinkou");
		System.out.println(toi_2);
		s.setAttribute("toi_2", toi_2);
		
		
		return "toi_3_syutudai";
	}
	
	@RequestMapping("toi_4")
	public String toi_4(HttpSession s,HttpServletRequest req){
		
		//問1で選択した情報をセッションへ保存する
		String toi_3 = req.getParameter("kutu");
		System.out.println(toi_3);
		s.setAttribute("toi_3", toi_3);
		
		
		return "toi_4_syutudai";
	}
	
	
	@RequestMapping("saiten")
	public String saiiten(HttpSession s,HttpServletRequest req){
		
		//以前セッション内に保存した問1の内容を呼び出す
		String toi_1 = (String) s.getAttribute("toi_1");
		String toi_2 = (String) s.getAttribute("toi_2");
		String toi_3 = (String) s.getAttribute("toi_3");
		//問２mp答えの取得
		String toi_4 = req.getParameter("name");
		s.setAttribute("toi_4", toi_4);
		System.out.println(toi_1);
		System.out.println(toi_2);
		System.out.println(toi_3);
		System.out.println(toi_4);
		//s.setAttribute(toi_2, toi_2);
		
		int num=0;
		if(toi_1.equals("富士山")) {
			num++;
		}
		if(toi_2.equals("東京都")) {
			num++;
		}
		if(toi_3.equals("奥")) {
			num++;
		}
		if(toi_4.equals("こうじ")) {
			num++;
		}
		s.setAttribute("num", num);
		System.out.println(num);
		
		return "saiten";
	}
	
	@RequestMapping("BMI")
	public String BMI(HttpServletRequest req, Model m, HttpSession s) {
		
		//リクエスト内にある入力値(パラメータ)の受け取り
		String h = req.getParameter("h");
		System.out.println(h);
		String w = req.getParameter("w");
		System.out.println(w);
		
		//計算
		Double h1 = Double.parseDouble(h);
		Double height = h1/100;
		Double weight = Double.parseDouble(w);
		Double num1 = weight/height/height;
		double num = Math.round((num1*1000)/1000.0);
		System.out.println(num);
		
		//計算結果を保存
		m.addAttribute("num",num);
		//m.addAttribute("dollar",dollar);
		
		s.setAttribute("num",num);
		
		
		return "bmi_result";
	}
	
	@RequestMapping("janken")
	public String janken(HttpServletRequest req, Model m, HttpSession s) {
		
		//リクエスト内にある入力値(パラメータ)の受け取り
		String pon = req.getParameter("janken");
		System.out.println(pon);
		m.addAttribute("pon", pon);
		int c = new Random().nextInt(3);
		String com = "";
		if(c==0) {
			com = "グー";
		}
		if(c==1) {
			com = "チョキ";
		}
		if(c==2) {
			com = "パー";
		}
		m.addAttribute("com", com);
		
		int result=0;
		
		if(pon.equals("グー")) {
			if(com.equals("グー")) {
				result=2;
			}
			if(com.equals("チョキ")) {
				result=0;
			}
			if(com.equals("パー")) {
				result=1;
			}
		}
		if(pon.equals("チョキ")) {
			if(com.equals("グー")) {
				result=1;
			}
			if(com.equals("チョキ")) {
				result=2;
			}
			if(com.equals("パー")) {
				result=0;
			}
		}
		if(pon.equals("パー")) {
			if(com.equals("グー")) {
				result=0;
			}
			if(com.equals("チョキ")) {
				result=1;
			}
			if(com.equals("パー")) {
				result=2;
			}
		}
		String a="";
		if(result==0) {
			a="あなたの勝ち！";
		}
		if(result==1) {
			a="あなたの負け！";
		}
		if(result==2) {
			a="あいこ！";
		}
		m.addAttribute("a", a);
		
		return "janken_result";
	}

}
