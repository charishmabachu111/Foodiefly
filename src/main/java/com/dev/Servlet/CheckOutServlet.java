package com.dev.Servlet;

import java.io.IOException;

import com.dev.DAO.OrderDAO;
import com.dev.DAOImpl.OrderDAOImpl;
import com.dev.DAOImpl.OrderItemDAOImpl;
import com.dev.Models.Cart;
import com.dev.Models.CartItem;
import com.dev.Models.Order;
import com.dev.Models.OrderItem;
import com.dev.Models.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/checkout")
public class CheckOutServlet extends HttpServlet{

	private OrderDAO orderDAO;
	private OrderItemDAOImpl orderItemDAOImpl;

	@Override
	public void init() throws ServletException {

		try {
			orderDAO = new OrderDAOImpl();
			orderItemDAOImpl = new OrderItemDAOImpl();
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Failed to initialize OrderDAO", e);
		}
	
	}
	
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		HttpSession session = request.getSession();
		Cart cart = (Cart) session.getAttribute("cart");
		User user = (User) session.getAttribute("user");
		
		if (cart != null && user != null && !cart.getItem().isEmpty()) {
			
			String paymentMethod = request.getParameter("paymentMethod");
			String address = request.getParameter("fullName") + " " +request.getParameter("phoneNumber") +
							 " " + request.getParameter("houseNo") +" " + request.getParameter("address") + 
							 " " + request.getParameter("city") + " " + request.getParameter("pincode"); 
			
			Order order = new Order();
			order.setRestaurantId((int)session.getAttribute("restaurantId"));
			order.setUserId(user.getUserId());
			order.setPaymentMode(paymentMethod);
			order.setAddress(address);
			order.setStatus("Confirmed");
			
			float totalAmount = 0;
			for (CartItem item : cart.getItem().values()) {
				totalAmount += item.getPrice() * item.getQuantity();
			}
			order.setTotalAmount(totalAmount);
			
			int orderId = orderDAO.addOrder(order);
			order.setOrderId(orderId);
			for (CartItem item : cart.getItem().values()) {
				
				OrderItem oi = new OrderItem();
				
				oi.setOrderId(orderId);
				oi.setMenuId(item.getItemiId());
				oi.setQuantity(item.getQuantity());
				oi.setTotalAmount(item.getPrice()*item.getQuantity());
				
				orderItemDAOImpl.addOrderItem(oi);
			}
			
			session.removeAttribute("restaurant");
			session.removeAttribute("cart");
			session.setAttribute("order", order);
			response.sendRedirect("order_confirmation.jsp");
		} else {
			response.sendRedirect("cart.jsp");
		}
	}
	
}
