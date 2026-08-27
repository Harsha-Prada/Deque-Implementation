package list;

import java.util.ArrayDeque;
import java.util.Deque;

public class OrderService {
	
	Deque<Order> allOrders=new ArrayDeque<>();
	
	void placeOrder(Order newOrder) {
		allOrders.offer(newOrder);
	}
	
	void showAllOrder() {
		for(Order ord:allOrders) System.out.println(ord);
		System.out.println("-----------------");
	}
	
	void removeOrder() {
		allOrders.poll();
	}
	
	Order nextOrder() {
		return allOrders.peek();
	}
	
}
