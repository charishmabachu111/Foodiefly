package com.dev.Servlet;

import java.io.IOException;

import com.dev.DAOImpl.UserDAOImpl;
import com.dev.Models.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/callingLogin")
public class LoginServlet extends HttpServlet {
	
	String storedPassword;
	private int count = 3;
	
	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session = request.getSession();
		UserDAOImpl userDAOImpl = new UserDAOImpl();
		String password = request.getParameter("password");
		User user = userDAOImpl.getUserbyEmail(request.getParameter("email"));
			
		if (user == null) {
			RequestDispatcher rd = request.getRequestDispatcher("signin.jsp");
			request.setAttribute("errorMessage", "Account not found, Please Create an Account");
			rd.forward(request, response);
		} else {
			
			if(user.getPassword().equals(password) && count > 0) {
				userDAOImpl.updateUserByEmail(request.getParameter("email"));
				session.setAttribute("user", user);
				count = 3;	
				response.sendRedirect("homePage");
			} else if(!user.getPassword().equals(password) && count > 0) {
				RequestDispatcher rd = request.getRequestDispatcher("signin.jsp");
				request.setAttribute("errorMessage", "Incorrect password " + count + " attempts left.");
				rd.forward(request, response);			
				count--;
			} else {
				RequestDispatcher rd = request.getRequestDispatcher("signin.jsp");
				request.setAttribute("errorMessage", "Account locked, Please contact administrator");
				rd.forward(request, response);			
			}
		}
		
	}
	
}
