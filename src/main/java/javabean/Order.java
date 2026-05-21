package javabean;

import java.util.Date;

public class Order {
	private String id = "6f591522-7a2a-4a31-899d-ef1181c72f5f";
	private double money = 0;
	private String receiverAddress = "test in javabean";
	private String receiverName = "test in javabean";
	private String receiverPhone = "test in javabean";
	private int paystate = 0;
	private Date ordertime = null;
	private int user_id = 0;
	private User user;
	
	public void setId(String id) {
		this.id = id;}
	public String getId() {
		return id;}
	
	public void setMoney(double money) {
		this.money = money;}
	public double getMoney() {
		return money;}
	
	public void setReceiverName(String receiverName ){
		this.receiverName = receiverName;}
	public String getReceiverName() {
		return receiverName;}
	
	public void setReceiverPhone(String receiverPhone ){
		this.receiverPhone = receiverPhone;}
	public String getReceiverPhone() {
		return receiverPhone;}
	
	public void setReceiverAddress(String receiverAddress ){
		this.receiverAddress = receiverAddress;}
	public String getReceiverAddress() {
		return receiverAddress;}
	
	public void setPaystate(int paystate) {
		this.paystate = paystate;}
	public int getPaystate() {
		return paystate;}
	
	public Date getOrdertime() {
		return ordertime;}
	public void setOrdertime(Date ordertime) {
		this.ordertime = ordertime;}
	
	public void setUser_id(int user_id) {
		this.user_id = user_id;}
	public int getUser_id() {
		return user_id;}
	
	public void setUser(User user) {
		this.user = user;}
	public User getUser() {
		return user;}
	
	public Order() {
		// TODO 自动生成的构造函数存根
	}

}
