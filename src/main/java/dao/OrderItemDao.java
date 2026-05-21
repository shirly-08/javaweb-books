package dao;

import java.sql.SQLException;
import java.util.List;

import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import javabean.OrderItem;
import javabean.Order;
import utils.C3p0Utils;

public class OrderItemDao {
	//添加订单关联
	public void addOrderitem(OrderItem orderitem) throws SQLException {
		QueryRunner qr = new QueryRunner(C3p0Utils.getcpds());
		String sql = "insert into orderitem(order_id,product_id,buynum)values(?,?,?)";
		qr.update(sql,orderitem.getOrder_id(),orderitem.getProduct_id(),orderitem.getBuynum());
	}
	//查找所有订单关联LIST
	public List<OrderItem> findOrderitem() throws SQLException {
		QueryRunner qr = new QueryRunner(C3p0Utils.getcpds());
		String sql = "select * from ordertiem";
		List<OrderItem> list =(List<OrderItem>) qr.query(sql,new BeanListHandler<OrderItem>(OrderItem.class));
		return list;
	}
	//删除订单关联
	public void deleteOrderitem(String order_id) throws SQLException {
		QueryRunner qr = new QueryRunner(C3p0Utils.getcpds());
		String sql = "delete from orderitem where order_id = ?";
		qr.update(sql,order_id);
	}
	
	
	//根据order_id显示订单详情并查询关系，返回OrderItem类型
	public OrderItem findOrderitem(String order_id) throws SQLException {
		QueryRunner qr = new QueryRunner(C3p0Utils.getcpds());
		String sql = "select * from orderItem where order_id=?";
		OrderItem oi =qr.query(sql,new BeanHandler<OrderItem>(OrderItem.class),order_id);
		return oi;
	}
	public static void main(String[] args) {
		// TODO 自动生成的方法存根

	}

}
