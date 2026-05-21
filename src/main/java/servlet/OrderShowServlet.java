package servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import javabean.Order;
import service.OrderService;

@WebServlet("/showOrders")
public class OrderShowServlet extends HttpServlet {
	/**
	 * 显示所有订单Orders
	 */
	private static final long serialVersionUID = -6584832028704910544L;
	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		this.doPost(request, response);
	}
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		OrderService service=new OrderService();
		List<Order> orders=service.findAllOrder();
		request.setAttribute("orders", orders);//导入jar包后，改为“orders”
		request.getRequestDispatcher("/admin/orders/list.jsp").forward(request,response);
	}
}