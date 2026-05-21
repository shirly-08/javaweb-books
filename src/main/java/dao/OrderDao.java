/**
 * 
 */
package dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.ResultSetHandler;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import javabean.*;
import utils.C3p0Utils;

/**
 * 
 */
public class OrderDao {

	//添加订单
	public void addOrder(Order order) throws SQLException {
		QueryRunner qr = new QueryRunner(C3p0Utils.getcpds());
		String sql = "insert into orders(money,receiverAddress,receiverName,receiverPhone,user_id)values(?,?,?,?,?)";
		qr.update(sql,order.getMoney(),order.getReceiverAddress(),order.getReceiverName(),order.getReceiverPhone(),order.getUser().getId());
		
	}
	//根据订单号查找订单
	public List<Order> findOrder(String id) throws SQLException {
		QueryRunner qr = new QueryRunner(C3p0Utils.getcpds());
		String sql = "select * from orders where id = ?";
		List<Order> order =(List<Order>) qr.query(sql,new BeanListHandler<Order>(Order.class),id);
		return order;
	}
	//根据用户名查找所有订单LIST
	public List<Order> findOrders(String receiverName) throws SQLException {
		QueryRunner qr = new QueryRunner(C3p0Utils.getcpds());
		String sql = "select * from orders where receiverName = ?";
		List<Order> orders =(List<Order>) qr.query(sql,new BeanListHandler<Order>(Order.class),receiverName);
		return orders;
	}
	//显示所有订单List
	public List<Order> findAllOrder() throws SQLException {
		QueryRunner qr = new QueryRunner(C3p0Utils.getcpds());
		String sql = "select * from orders";
		List<Order> orders =(List<Order>) qr.query(sql,new BeanListHandler<Order>(Order.class));
		return orders;}
	//根据订单id删除订单
	public void deleteOrder(String id) throws SQLException {
		QueryRunner qr = new QueryRunner(C3p0Utils.getcpds());
		String sql = "delete from orders where id = ?";
		qr.update(sql,id);
	}
	public static void main(String[] args) {
		// TODO 自动生成的方法存根

	}

}
