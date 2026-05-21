package servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.dbutils.handlers.BeanListHandler;

import javabean.*;
import service.OrderService;

/**
 * 订单详情Order+->item->user+product
 */
@WebServlet("/findOrderById")
public class OrderDetailServlet extends HttpServlet {
	/**
	 * 
	 */
	private static final long serialVersionUID = 753778395501171465L;
	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		this.doPost(request, response);
	}
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String id = request.getParameter("id");
		OrderService service=new OrderService();
		//item.buynum
		OrderItem orderitem=service.findOI(id);
		int buynum=orderitem.getBuynum();
		request.setAttribute("buynum", buynum);
		//order
		List<Order> orders=service.findOrder(id);
		Order order=orders.get(0);
		request.setAttribute("order", order);
        //user
		int u_id=order.getUser_id();
		User user=service.findUser(u_id);
		request.setAttribute("user", user);
		//product
		String p_id=orderitem.getProduct_id();
		Product product=service.findProduct(p_id);
		request.setAttribute("product", product);
		request.getRequestDispatcher("/admin/orders/view.jsp").forward(request, response);
	}
		

}
