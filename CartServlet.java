package com.shop.servlet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/cart")
public class CartServlet extends HttpServlet{
	protected void doPost(HttpServletRequest req,HttpServletResponse res) throws IOException {
		String product = req.getParameter("product");
		HttpSession session = req.getSession();
		List<String> cart = (List<String>) session.getAttribute("cart");
		if(cart==null) {
			cart = new ArrayList<>();
		}
		cart.add(product);
		session.setAttribute("cart", cart);
		res.sendRedirect("cart.jsp");
	}

}
/