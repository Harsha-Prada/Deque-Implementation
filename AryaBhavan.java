package list;

import java.util.Scanner;

public class AryaBhavan {

	public static void main(String[] args) {
		
		OrderService ord=new OrderService();
		Scanner sc=new Scanner(System.in);
		int n;
		System.out.println("1.PLACE ORDER 2.SHOW ORDERS 3.REMOVE ORDERS 4.NEXT ORDER");
		do {
			n=sc.nextInt();
			switch(n) {
			case 1:
				System.out.println("id,mobile,order");
				Order newOrder=new Order(sc.nextInt(),sc.nextLong(),sc.next());
				ord.placeOrder(newOrder);
				System.out.println("DONE");
				break;
				
			case 2:
				ord.showAllOrder();
				break;
				
			case 3:
				System.out.println("removed "+ord.nextOrder().getOrderId());
				ord.removeOrder();
				break;
			
			case 4:
				System.out.println(ord.nextOrder());
				break;
				
			}
				
			
		}while(n!=5);
		
		System.out.println("---------------");
	}

}
