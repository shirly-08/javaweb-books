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

/**
 * 根据订单id或收件人查找订单Order
 */
@WebServlet("/findOrder")
public class OrderFindServlet extends HttpServlet {

	/**
	 * 
	 */
	private static final long serialVersionUID = 4663242003891299455L;
	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		this.doPost(request, response);
	}
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String id = request.getParameter("id");
		String receiverName = request.getParameter("receiverName");
		OrderService service=new OrderService();
		List<Order> orders=service.findOrders(receiverName);
		List<Order> order=service.findOrder(id);
		if(id=="") {
			request.setAttribute("orders", orders);//导入jar包后改为“orders”
		}
		else {
			request.setAttribute("orders", order);//导入jar包后改为“orders”
		}
		request.getRequestDispatcher("/admin/orders/list.jsp").forward(request, response);
	}
	
	
	
}
