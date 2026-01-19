package orderservice.dto;

public class OrderCreatedEvent { // DTO



	private String orderId;
	private Double amount;
	private String userId;
	
	public OrderCreatedEvent(String orderId, Double amount, String userId) {
	super();
	this.orderId = orderId;
	this.amount = amount;
	this.userId = userId;
}

	public OrderCreatedEvent() { //FOR SERIALIZATION
	super();
}


	public String getOrderId() {
		return orderId;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

}
