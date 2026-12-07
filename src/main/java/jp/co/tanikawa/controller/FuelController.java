package jp.co.tanikawa.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import jp.co.tanikawa.model.Car;
import jp.co.tanikawa.model.FuelDAO;

@Controller
public class FuelController {
	
	@RequestMapping("car_system/fuel_insert")
	public String fuel_insert(HttpServletRequest req,HttpSession s) {
	
		String fuel_no1 = req.getParameter("fuel_no");
		int fuel_no = Integer.parseInt(fuel_no1);
		
		String fuel = req.getParameter("fuel");

		
		s.setAttribute("fuel_no", fuel_no);
		s.setAttribute("fuel", fuel);

		Car car = new Car();
		car.setCar_no(1);
		
		
		
		return "car_system/fuel_insert_kakunin";
	}
	
	@RequestMapping("car_system/fuel_insert_ok")
	public String fuel_insert_ok(HttpSession s) {
	
		int fuel_no = (int) s.getAttribute("fuel_no");
		String fuel = (String) s.getAttribute("fuel");

	
		FuelDAO.insert(fuel_no,fuel);
		
		
		return "car_system/fuel_insert_result";
	}
	
	
	@RequestMapping("car_system/fuel_insert_no")
	public String fuel_insert_no(HttpSession s) {
		
		
		return "car_system/fuel_insert_input";
	}
	
	@RequestMapping("car_system/fuel_select_all")
	public String type_select_all(HttpSession s) {
		
		s.setAttribute("list", FuelDAO.allSelect());;
		
		return "car_system/fuel_selectAll_result";
	}
	
	@RequestMapping("car_system/fuel_updata")
	public String updata(HttpServletRequest req,HttpSession s) {
	
		String fuel_no1 = req.getParameter("fuel_no");
		int fuel_no = Integer.parseInt(fuel_no1);
		
		String fuel = req.getParameter("fuel");
		
		s.setAttribute("type_no", fuel_no);
		s.setAttribute("type", fuel);
		
		
		return "car_system/fuel_updata_input";
	}
	
	@RequestMapping("car_system/fuel_updata_kakunin")
	public String fuel_updata_kakunin(HttpServletRequest req,HttpSession s) {
	
		
		String fuel = req.getParameter("fuel");
		
		s.setAttribute("fuel", fuel);
		
		
		return "car_system/fuel_updata_kakunin";
	}
	
	@RequestMapping("car_system/fuel_updata_ok")
	public String type_updata_ok(HttpSession s) {

		int fuel_no = (int) s.getAttribute("fuel_no");
		String fuel = (String) s.getAttribute("fuel");

	
		FuelDAO.updata(fuel_no,fuel);
		
		
		return "car_system/fuel_updata_result";
	}
	
	@RequestMapping("car_system/fuel_updata_no")
	public String type_updata_no(HttpSession s) {
		
		
		return "car_system/fuel_updata_input";
	}
	
	
	
	@RequestMapping("car_system/fuel_delete")
	public String type_delete(HttpServletRequest req, HttpSession s) {

		
		String fuel_no1 = req.getParameter("fuel_no");
		int fuel_no = Integer.parseInt(fuel_no1);
		
		String fuel = req.getParameter("fuel");
		
		s.setAttribute("fuel_no", fuel_no);
		s.setAttribute("fuel", fuel);
		
		
		
		return "car_system/fuel_delete_kakunin";
	}
	
	@RequestMapping("car_system/fuel_delete_ok")
	public String car_delete_ok(HttpSession s) {
	
		int fuel_no = (int) s.getAttribute("fuel_no");
		

	
		FuelDAO.delete(fuel_no);
		
		
		return "car_system/fuel_delete_result";
	}

}
