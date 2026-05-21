package service;

import java.sql.SQLException;
import java.util.List;

import dao.*;
import javabean.*;

public class OrderService {
	private OrderItemDao oidao = new OrderItemDao();
	private OrderDao odao = new OrderDao();
	private ProductDao pdao = new ProductDao();
	private UserDao udao=new UserDao();
	public OrderService() {
		// TODO 自动生成的构造函数存根
	}
	//查找全部订单
	public List<Order> findAllOrder(){
		List<Order> Orders = null;
		try {
			Orders=odao.findAllOrder();
		} catch (SQLException e) {
			// TODO 自动生成的 catch 块
			e.printStackTrace();
		}
		return Orders;
	}
	//根据id查找订单
	public List<Order> findOrder(String id){
		List<Order> order=null;
		try {
			order=odao.findOrder(id);
		} catch (SQLException e) {
			// TODO 自动生成的 catch 块
			e.printStackTrace();
		}
		return order;
	}
	//根据收件人查找订单
	public List<Order> findOrders(String receiverName){
		List<Order> Orders = null;
		try {
			Orders=odao.findOrders(receiverName);
		} catch (SQLException e) {
			// TODO 自动生成的 catch 块
			e.printStackTrace();
		}
		return Orders;
	}
	//根据orderid查找orderitem
	public OrderItem findOI(String o_id) {
		OrderItem orderitem=null;
		try {
			orderitem=oidao.findOrderitem(o_id);
		} catch (SQLException e) {
			// TODO 自动生成的 catch 块
			e.printStackTrace();
		}
		return orderitem;
	}
	//根据userid(int)查找用户
	public User findUser(int u_id) {
		User user=null;
		try {
			user=udao.findUser(u_id);
		} catch (SQLException e) {
			// TODO 自动生成的 catch 块
			e.printStackTrace();
		}
		return user;
	}
	//根据productid查找产品
	public Product findProduct(String p_id) {
		Product product=null;
		try {
			product=pdao.findProductById(p_id);
		} catch (SQLException e) {
			// TODO 自动生成的 catch 块
			e.printStackTrace();
		}
		return product;
	}
}
