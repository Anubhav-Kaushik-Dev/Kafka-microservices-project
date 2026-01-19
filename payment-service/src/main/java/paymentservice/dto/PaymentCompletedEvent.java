package paymentservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;



public  class PaymentCompletedEvent {
	
	private String orderId;
	private String paymentStatus;
	
	
	public PaymentCompletedEvent(String orderId, String paymentStatus) {
		super();
		this.orderId = orderId;
		this.paymentStatus = paymentStatus;
	}


	public PaymentCompletedEvent() {
		super();
	}


	public String getOrderId() {
		return orderId;
	}


	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}


	public String getPaymentStatus() {
		return paymentStatus;
	}


	public void setPaymentStatus(String paymentStatus) {
		this.paymentStatus = paymentStatus;
	}


	@Override
	public String toString() {
		return "PaymentCompletedEvent [orderId=" + orderId + ", paymentStatus=" + paymentStatus + "]";
	}
	
	


}
