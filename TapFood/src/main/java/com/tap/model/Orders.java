package com.tap.model;

import java.sql.Timestamp;

public class Orders {

	    private int orderId;
	    private int userId;
	    private int restaurantId;
	    private Timestamp orderDate;  
	    private double totalAmount;
	    private String address;
	    private String status;
	    private String paymentMode;
	    
	    public Orders() {
			
		}

	    public Orders(int userId, int restaurantId, Timestamp orderDate, double totalAmount,
	    		String address, String status, String paymentMode) {
	    	super();
	    	this.userId = userId;
	    	this.restaurantId = restaurantId;
	    	this.orderDate = orderDate;
	    	this.totalAmount = totalAmount;
	    	this.address = address;
	    	this.status = status;
	    	this.paymentMode = paymentMode;
	    }
		public Orders(int orderId, int userId, int restaurantId, Timestamp orderDate, double totalAmount,
				String address, String status, String paymentMode) {
			super();
			this.orderId = orderId;
			this.userId = userId;
			this.restaurantId = restaurantId;
			this.orderDate = orderDate;
			this.totalAmount = totalAmount;
			this.address = address;
			this.status = status;
			this.paymentMode = paymentMode;
		}

		public int getOrderId() {
			return orderId;
		}

		public void setOrderId(int orderId) {
			this.orderId = orderId;
		}

		public int getUserId() {
			return userId;
		}

		public void setUserId(int userId) {
			this.userId = userId;
		}

		public int getRestaurantId() {
			return restaurantId;
		}

		public void setRestaurantId(int restaurantId) {
			this.restaurantId = restaurantId;
		}

		public Timestamp getOrderDate() {
			return orderDate;
		}

		public void setOrderDate(Timestamp orderDate) {
			this.orderDate = orderDate;
		}

		public double getTotalAmount() {
			return totalAmount;
		}

		public void setTotalAmount(double totalAmount) {
			this.totalAmount = totalAmount;
		}

		public String getAddress() {
			return address;
		}

		public void setAddress(String address) {
			this.address = address;
		}

		public String getStatus() {
			return status;
		}

		public void setStatus(String status) {
			this.status = status;
		}

		public String getPaymentMode() {
			return paymentMode;
		}

		public void setPaymentMode(String paymentMode) {
			this.paymentMode = paymentMode;
		}

		@Override
		public String toString() {
			return "Orders [orderId=" + orderId + ", userId=" + userId + ", restaurantId=" + restaurantId
					+ ", orderDate=" + orderDate + ", totalAmount=" + totalAmount + ", address=" + address + ", status="
					+ status + ", paymentMode=" + paymentMode + "]";
		}


}
