package jp.co.tanikawa.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import jp.co.tanikawa.model.VegetableDAO;

@Controller
public class VegetableController {
	
	@RequestMapping("veget_system/item_insert")
	public String item_insert(HttpServletRequest req) {
	
		
		String v_id = req.getParameter("v_id");
		String name = req.getParameter("name");
		String price1 = req.getParameter("price");
		int price = Integer.parseInt(price1);
		
		VegetableDAO.insert(v_id, name, price);
		
		
		return "veget_system/item_insert_result";
	}
	
	
	@RequestMapping("veget_system/item_insert2")
	public String item_insert2(HttpServletRequest req,HttpSession s) {
	
		
		String v_id = req.getParameter("v_id");
		String name = req.getParameter("name");
		
		String price1 = req.getParameter("price");
		int price = Integer.parseInt(price1);
		
		s.setAttribute("v_id", v_id);
		s.setAttribute("name", name);
		s.setAttribute("price", price);
		
		
		
		
		
		return "veget_system/item_insert2_kakuni";
	}
	
	@RequestMapping("veget_system/item_insert_ok")
	public String item_insert_ok(HttpSession s) {
	
		String v_id = (String) s.getAttribute("v_id");
		String name = (String) s.getAttribute("name");
		int price = (int) s.getAttribute("price");

	
		VegetableDAO.insert(v_id, name, price);
		
		
		return "veget_system/item_insert_result";
	}
	
	@RequestMapping("veget_system/item_insert_no")
	public String item_insert_no(HttpSession s) {
		
		
		return "veget_system/item_insert_input2";
	}
	
	

}
