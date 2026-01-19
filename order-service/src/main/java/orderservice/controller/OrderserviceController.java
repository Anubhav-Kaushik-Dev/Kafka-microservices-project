package orderservice.controller;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import orderservice.dto.OrderCreatedEvent;
import orderservice.service.OrderEventPublisher;

@RestController
@RequestMapping("/orders")
public class OrderserviceController {

	@Autowired
	private OrderEventPublisher publisher;

	@PostMapping
	public String createOrder() {
		OrderCreatedEvent event = new OrderCreatedEvent(UUID.randomUUID().toString(), 5000.0, "USER123");

		publisher.publishOrderCreatedEvent(event);

		return "Order created and event published";
	}

}
