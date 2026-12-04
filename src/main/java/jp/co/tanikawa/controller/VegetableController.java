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
	
	
	@RequestMapping("veget_system/item_updata")
	public String item_updata(HttpServletRequest req) {
	
		
		String v_id = req.getParameter("v_id");
		String name = req.getParameter("name");
		String price1 = req.getParameter("price");
		int price = Integer.parseInt(price1);
		
		VegetableDAO.updata(v_id, name, price);
		
		
		return "veget_system/item_updata_result";
	}
	
	
	
	@RequestMapping("veget_system/item_updata2")
	public String item_updata2() {
		
		return "veget_system/item_updata_input2";
	}
	
	@RequestMapping("veget_system/item_updata2_1")
	public String item_updata2_1(HttpServletRequest req,HttpSession s) {
	
		
		String v_id = req.getParameter("v_id");
		String name = req.getParameter("name");
		
		String price1 = req.getParameter("price");
		int price = Integer.parseInt(price1);
		
		s.setAttribute("v_id", v_id);
		s.setAttribute("name", name);
		s.setAttribute("price", price);
		
		
		
		
		
		return "veget_system/item_updata2_kakunin";
	}
	
	@RequestMapping("veget_system/item_updata_ok")
	public String item_updata_ok(HttpSession s) {
	
		String v_id = (String) s.getAttribute("v_id");
		String name = (String) s.getAttribute("name");
		int price = (int) s.getAttribute("price");

	
		VegetableDAO.updata(v_id, name, price);
		
		
		return "veget_system/item_updata_result";
	}
	
	
	@RequestMapping("veget_system/item_updata_no")
	public String item_updata_no(HttpSession s) {
		
		
		return "veget_system/item_updata_input2";
	}
	
	
	@RequestMapping("veget_system/item_select_all")
	public String item_select_all(HttpSession s) {
		
		s.setAttribute("list", VegetableDAO.allSelect());;
		
		return "veget_system/item_select_all_result";
	}
	
	
	@RequestMapping("veget_system/item_selectAll_updata")
	public String selectAll_updata(HttpServletRequest req,HttpSession s) {
	
		String v_id = req.getParameter("v_id");
		String name = req.getParameter("name");
		
		String price1 = req.getParameter("price");
		int price = Integer.parseInt(price1);
		
		s.setAttribute("v_id", v_id);
		s.setAttribute("name", name);
		s.setAttribute("price", price);
		
		
		
		return "veget_system/item_selectAll_updata";
	}
	
	@RequestMapping("veget_system/item_selectAll_updata_kakunin")
	public String item_selectAll_updata_kakunin(HttpServletRequest req,HttpSession s) {
	
		
		
		String name = req.getParameter("name");
		
		String price1 = req.getParameter("price");
		int price = Integer.parseInt(price1);
		
		
		s.setAttribute("name", name);
		s.setAttribute("price", price);
		
		
		
		
		
		return "veget_system/item_selectAll_updata_kakunin";
	}
	
	@RequestMapping("veget_system/item_selectAll_updata_no")
	public String item_selectAll_updata_no(HttpSession s) {
		
		
		return "veget_system/item_selectAll_updata";
	}
	
	
	@RequestMapping("veget_system/item_delete")
	public String item_delete(HttpServletRequest req, HttpSession s) {
		
		String v_id = req.getParameter("v_id");
		String name = req.getParameter("name");
		
		String price1 = req.getParameter("price");
		int price = Integer.parseInt(price1);
		
		
		s.setAttribute("v_id", v_id);
		s.setAttribute("name", name);
		s.setAttribute("price", price);
		
		
		
		return "veget_system/item_delete_kakunin";
	}
	
	@RequestMapping("veget_system/item_delete_ok")
	public String item_delete_ok(HttpSession s) {
	
		String v_id = (String) s.getAttribute("v_id");
		

	
		VegetableDAO.delete(v_id);
		
		
		return "veget_system/item_delete_result";
	}
	
	
	
	

}
