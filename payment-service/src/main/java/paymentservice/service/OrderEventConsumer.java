package paymentservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import paymentservice.dto.OrderCreatedEvent;
import paymentservice.dto.PaymentCompletedEvent;

@Service
public class OrderEventConsumer {

	private static final String PAYMENT_TOPIC = "payment-events";

	@Autowired
	private KafkaTemplate<String, Object> kafkaTemplate;

	@KafkaListener(topics = "order-events", groupId = "payment-service-group")
	public void consumeOrderEvent(OrderCreatedEvent event) {
		System.out.println("Received Order Event:" + event);

		String status = event.getAmount() > 0 ? "SUCCESS" : "FAILED";

		PaymentCompletedEvent paymentEvent = new PaymentCompletedEvent(event.getOrderId(), status);

		kafkaTemplate.send(PAYMENT_TOPIC, event.getOrderId(), paymentEvent);

		System.out.println("Payment Event published:" + paymentEvent);

	}

}
