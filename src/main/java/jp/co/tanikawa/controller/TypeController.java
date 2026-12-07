package jp.co.tanikawa.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import jp.co.tanikawa.model.Car;
import jp.co.tanikawa.model.TypeDAO;

@Controller
public class TypeController {
	
	@RequestMapping("car_system/type_insert")
	public String type_insert(HttpServletRequest req,HttpSession s) {
	
		String type_no1 = req.getParameter("type_no");
		int type_no = Integer.parseInt(type_no1);
		
		String type = req.getParameter("type");

		
		s.setAttribute("type_no", type_no);
		s.setAttribute("type", type);

		Car car = new Car();
		car.setCar_no(1);
		
		
		
		return "car_system/type_insert_kakunin";
	}
	
	@RequestMapping("car_system/type_insert_ok")
	public String type_insert_ok(HttpSession s) {
	
		int type_no = (int) s.getAttribute("type_no");
		String type = (String) s.getAttribute("type");

	
		TypeDAO.insert(type_no,type);
		
		
		return "car_system/type_insert_result";
	}
	
	
	@RequestMapping("car_system/type_insert_no")
	public String type_insert_no(HttpSession s) {
		
		
		return "car_system/type_insert_input";
	}
	
	
	@RequestMapping("car_system/type_select_all")
	public String type_select_all(HttpSession s) {
		
		s.setAttribute("list", TypeDAO.allSelect());;
		
		return "car_system/type_selectAll_result";
	}
	
	
	@RequestMapping("car_system/type_updata")
	public String updata(HttpServletRequest req,HttpSession s) {
	
		String type_no1 = req.getParameter("type_no");
		int type_no = Integer.parseInt(type_no1);
		
		String type = req.getParameter("type");
		
		s.setAttribute("type_no", type_no);
		s.setAttribute("type", type);
		
		
		return "car_system/type_updata_input";
	}
	
	@RequestMapping("car_system/type_updata_kakunin")
	public String type_updata_kakunin(HttpServletRequest req,HttpSession s) {
	
		
		String type = req.getParameter("type");
		
		s.setAttribute("type", type);
		
		
		return "car_system/type_updata_kakunin";
	}
	
	@RequestMapping("car_system/type_updata_ok")
	public String type_updata_ok(HttpSession s) {

		int type_no = (int) s.getAttribute("type_no");
		String type = (String) s.getAttribute("type");

	
		TypeDAO.updata(type_no,type);
		
		
		return "car_system/type_updata_result";
	}
	
	@RequestMapping("car_system/type_updata_no")
	public String type_updata_no(HttpSession s) {
		
		
		return "car_system/type_updata_input";
	}
	
	
	
	@RequestMapping("car_system/type_delete")
	public String type_delete(HttpServletRequest req, HttpSession s) {

		
		String type_no1 = req.getParameter("type_no");
		int type_no = Integer.parseInt(type_no1);
		
		String type = req.getParameter("type");
		
		s.setAttribute("type_no", type_no);
		s.setAttribute("type", type);
		
		
		
		return "car_system/type_delete_kakunin";
	}
	
	@RequestMapping("car_system/type_delete_ok")
	public String car_delete_ok(HttpSession s) {
	
		int type_no = (int) s.getAttribute("type_no");
		

	
		TypeDAO.delete(type_no);
		
		
		return "car_system/type_delete_result";
	}
	
}
