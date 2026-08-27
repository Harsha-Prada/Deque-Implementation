package list;

public class Order {
	
	int orderId;
	long mobile;
	String orders;
	
	public Order(int orderId, long mobile, String orders) {
		super();
		this.orderId = orderId;
		this.mobile = mobile;
		this.orders = orders;
	}
	
	@Override
	public String toString() {
		return "Order [orderId=" + orderId + ", mobile=" + mobile + ", orders=" + orders + "]";
	}
	
	public int getOrderId() {
		return orderId;
	}
	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}
	public long getMobile() {
		return mobile;
	}
	public void setMobile(long mobile) {
		this.mobile = mobile;
	}
	public String getOrders() {
		return orders;
	}
	public void setOrders(String orders) {
		this.orders = orders;
	}

	
}
