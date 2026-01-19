package orderservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import orderservice.dto.OrderCreatedEvent;

@Service
public class OrderEventPublisher {
	
	private static final String TOPIC="order-events";
	
	@Autowired
	private KafkaTemplate<String,OrderCreatedEvent> kafkaTemplate;
	
    public void publishOrderCreatedEvent(OrderCreatedEvent event) {
        kafkaTemplate.send(TOPIC, event.getOrderId(), event);
    }



}
