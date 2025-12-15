package com.shop.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import org.hibernate.Session;

import com.shop.entity.Product;
import com.shop.util.HibernateUtil;

@WebServlet("/products")
public class ProductServlet extends HttpServlet {
	protected void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException, IOException {
		Session session = HibernateUtil.getSessionFactory().openSession();
		List<Product> products = session.createQuery("FROM Product", Product.class).list();
		req.setAttribute("products", products);
		req.getRequestDispatcher("products.jsp").forward(req, res);
	}

}
