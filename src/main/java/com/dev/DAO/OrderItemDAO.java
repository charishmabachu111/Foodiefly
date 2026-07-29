package com.dev.DAO;

import java.util.List;

import com.dev.Models.OrderItem;

public interface OrderItemDAO {

	void addOrderItem(OrderItem orderitem);
	
	OrderItem getOrderItem(int orderItemId);
	
	void updateOrderItem(OrderItem orderItem);
	
	void deleteOrderItem(int orderItemId);
	
	List<OrderItem> getAllOrderItems();
	
}
