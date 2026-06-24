package br.com.db.kafka.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.db.kafka.dto.PaymentEvent;
import br.com.db.kafka.model.Order;
import br.com.db.kafka.repository.OrderRepository;

@Service
public class OrderStatusConsumer {

   @Autowired
    private  OrderRepository repository;

	    


	    public void updateOrder(PaymentEvent event) {

	        System.out.println(" Atualizando pedido: " + event.getOrderId());

	        Order order = repository.findById(event.getOrderId())
	                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));

	        order.setStatus(event.getStatus());  

	        repository.save(order);

	        System.out.println("  Pedido atualizado para " + event.getStatus());
	    }

}
	