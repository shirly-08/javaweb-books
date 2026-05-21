package javabean;

public class OrderItem {
	private String order_id;
	private String product_id;
	private int buynum;
	OrderItem orderitem;
	
	public void setOrder_id(String order_id ){
		this.order_id = order_id;}
	public String getOrder_id() {
		return order_id;}
	
	public void setProduct_id(String product_id ){
		this.product_id = product_id;}
	public String getProduct_id() {
		return product_id;}
	
	public void setBuynum(int buynum) {
		this.buynum = buynum;}
	public int getBuynum() {
		return buynum;}
	
	public OrderItem getOrderitem() {
		return orderitem;}
	public void setOrder(OrderItem orderitem) {
		this.orderitem = orderitem;}
	
	public OrderItem() {
		// TODO 自动生成的构造函数存根
	}

}
