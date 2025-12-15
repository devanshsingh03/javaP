package com.shop.servlet;

import java.io.IOException;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.shop.entity.User;
import com.shop.util.HibernateUtil;


@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException  {
		String user = req.getParameter("username");
		String pass = req.getParameter("password");
		
		Session session = HibernateUtil.getSessionFactory().openSession();
		
		Query<User>q=session.createQuery("FROM User WHERE username=:u AND password=:p",User.class);
		q.setParameter("u", user);
		q.setParameter("p", pass);
		User u = q.uniqueResult();
		session.close();
		if(u !=null) {
			HttpSession hs = req.getSession();
			hs.setAttribute("username", user);
			res.sendRedirect("products");
		}else {
			res.sendRedirect("login.jsp");
		}
	}

}
