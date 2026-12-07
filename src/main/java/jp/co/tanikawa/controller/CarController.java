package jp.co.tanikawa.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import jp.co.tanikawa.model.CarDAO;

@Controller
public class CarController {
	
	
	//car
	
	@RequestMapping("car_system/car_insert")
	public String car_insert(HttpServletRequest req,HttpSession s) {
	
		String car_no1 = req.getParameter("car_no");
		int car_no = Integer.parseInt(car_no1);
		
		String manu = req.getParameter("manu");
		String name = req.getParameter("name");
		
		String price1 = req.getParameter("price");
		int price = Integer.parseInt(price1);
		
		String type_no1 = req.getParameter("type_no");
		int type_no = Integer.parseInt(type_no1);
		
		String fuel_no1 = req.getParameter("fuel_no");
		int fuel_no = Integer.parseInt(fuel_no1);
		
		s.setAttribute("car_no", car_no);
		s.setAttribute("manu", manu);
		s.setAttribute("name", name);
		s.setAttribute("price", price);
		s.setAttribute("type_no", type_no);
		s.setAttribute("fuel_no", fuel_no);
		
		
		
		
		return "car_system/car_insert_kakunin";
	}
	
	@RequestMapping("car_system/car_insert_ok")
	public String car_insert_ok(HttpSession s) {
	
		int car_no = (int) s.getAttribute("car_no");
		String manu = (String) s.getAttribute("manu");
		String name = (String) s.getAttribute("name");
		int price = (int) s.getAttribute("price");
		int type_no = (int) s.getAttribute("type_no");
		int fuel_no = (int) s.getAttribute("fuel_no");

	
		CarDAO.insert(car_no, manu, name, price, type_no, fuel_no);
		
		
		return "car_system/car_insert_result";
	}
	
	
	@RequestMapping("car_system/car_insert_no")
	public String car_insert_no(HttpSession s) {
		
		
		return "car_system/car_insert_input";
	}
	
	
	@RequestMapping("car_system/car_select_all")
	public String car_select_all(HttpSession s) {
		
		s.setAttribute("list", CarDAO.allSelect());;
		
		return "car_system/car_selectAll_result";
	}
	
	@RequestMapping("car_system/car_updata")
	public String updata(HttpServletRequest req,HttpSession s) {
	
		
		String car_no1 = req.getParameter("car_no");
		int car_no = Integer.parseInt(car_no1);
		String manu = req.getParameter("manu");
		String name = req.getParameter("name");
		
		String price1 = req.getParameter("price");
		int price = Integer.parseInt(price1);
		
		String type_no1 = req.getParameter("type_no");
		int type_no = Integer.parseInt(type_no1);
		
		String fuel_no1 = req.getParameter("fuel_no");
		int fuel_no = Integer.parseInt(fuel_no1);
		
		s.setAttribute("car_no", car_no);
		s.setAttribute("manu", manu);
		s.setAttribute("name", name);
		s.setAttribute("price", price);
		s.setAttribute("type_no", type_no);
		s.setAttribute("fuel_no", fuel_no);
		
		
		return "car_system/car_selectAll_updata";
	}
	
	@RequestMapping("car_system/car_selectAll_updata_kakunin")
	public String car_selectAll_updata_kakunin(HttpServletRequest req,HttpSession s) {
	
		
		String manu = req.getParameter("manu");
		String name = req.getParameter("name");
		
		String price1 = req.getParameter("price");
		int price = Integer.parseInt(price1);
		String type_no1 = req.getParameter("type_no");
		int type_no = Integer.parseInt(type_no1);
		String fuel_no1 = req.getParameter("fuel_no");
		int fuel_no = Integer.parseInt(fuel_no1);
		
		
		s.setAttribute("manu", manu);
		s.setAttribute("name", name);
		s.setAttribute("price", price);
		s.setAttribute("type_no", type_no);
		s.setAttribute("fuel_no", fuel_no);
		
		
		return "car_system/car_selectAll_updata_kakunin";
	}
	
	@RequestMapping("car_system/car_updata_ok")
	public String car_updata_ok(HttpSession s) {
	
		int car_no = (int) s.getAttribute("car_no");
		String manu = (String) s.getAttribute("manu");
		String name = (String) s.getAttribute("name");
		int price = (int) s.getAttribute("price");
		int type_no = (int) s.getAttribute("type_no");
		int fuel_no = (int) s.getAttribute("fuel_no");

	
		CarDAO.updata(car_no,manu, name, price,type_no, fuel_no);
		
		
		return "car_system/car_updata_result";
	}
	
	@RequestMapping("car_system/car_updata_no")
	public String car_updata_no(HttpSession s) {
		
		
		return "car_system/car_selectAll_updata";
	}
	
	
	@RequestMapping("car_system/car_delete")
	public String car_delete(HttpServletRequest req, HttpSession s) {
		
		String car_no1 = req.getParameter("car_no");
		int car_no = Integer.parseInt(car_no1);
		String manu = req.getParameter("manu");
		String name = req.getParameter("name");
		
		String price1 = req.getParameter("price");
		int price = Integer.parseInt(price1);
		
		String type_no1 = req.getParameter("type_no");
		int type_no = Integer.parseInt(type_no1);
		
		String fuel_no1 = req.getParameter("fuel_no");
		int fuel_no = Integer.parseInt(fuel_no1);
		
		s.setAttribute("car_no", car_no);
		s.setAttribute("manu", manu);
		s.setAttribute("name", name);
		s.setAttribute("price", price);
		s.setAttribute("type_no", type_no);
		s.setAttribute("fuel_no", fuel_no);
		
		
		
		return "car_system/car_delete_kakunin";
	}
	
	@RequestMapping("car_system/car_delete_ok")
	public String car_delete_ok(HttpSession s) {
	
		int car_no = (int) s.getAttribute("car_no");
		

	
		CarDAO.delete(car_no);
		
		
		return "car_system/car_delete_result";
	}
	
	@RequestMapping("car_system/car_select_innerjoin")
	public String car_select_innerjoin(HttpSession s) {
		
		s.setAttribute("list", CarDAO.SelectInnerjoin());
		
		return "car_system/car_select_innerjoin_result";
	}
	
	
	@RequestMapping("car_system/car_search")
	public String car_search(HttpServletRequest req,HttpSession s) {
		
		String manu = req.getParameter("manu");
		String type_no1 = req.getParameter("type_no");
		int type_no = Integer.parseInt(type_no1);
		
		String fuel_no1 = req.getParameter("fuel_no");
		int fuel_no = Integer.parseInt(fuel_no1);
		
		s.setAttribute("manu", manu);
		s.setAttribute("type_no", type_no);
		s.setAttribute("fuel_no", fuel_no);
		
		s.setAttribute("list", CarDAO.SearchInnerjoin(manu,type_no,fuel_no));
		
		return "car_system/car_select_innerjoin_result";
	}
	
}
	
	
