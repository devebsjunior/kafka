package br.com.db.kafka.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.db.kafka.dto.OrderEvent;
import br.com.db.kafka.dto.PaymentEvent;
import br.com.db.kafka.model.Order;
import br.com.db.kafka.repository.OrderRepository;
 

@Service
public class OrderService {

	@Autowired
	private   OrderRepository repository;
	@Autowired
	private   OrderProducerService orderProducer;
	@Autowired
	private PaymentProducerService paymentProducer;

	 
	

	public  Order  findByUserId(Long userId) {

   Optional <Order> resposta= repository.findByUserId(userId);
   if (resposta.isEmpty()) {
       throw new RuntimeException("Nenhum pedido encontrado para o usuário");
   }
     return resposta.get();
	}


	public Order createOrder(Long userId, Double total) {

		Order order = new Order(userId, total);

		order.setStatus("PENDING"); //cria (status) _ PENDIND

		order = repository.save(order);

		System.out.println("Pedido criado: PENDING");

		OrderEvent event = new OrderEvent(order.getId(), order.getUserId(), order.getTotal(), order.getStatus());

		orderProducer.sendOrder(event); //disparo a mensagem depois que gravada

		return order;
	}

	
	public Order updateByUser(Long userId, String status) {

	    Optional<Order> orders = repository.findByUserId(userId);

	    if (orders.isEmpty()) {
	        throw new RuntimeException("Nenhum pedido encontrado para o usuário");
	    }
           Order order = orders.get();
	        order.setStatus("PAYMENT");
	        repository.save(order);

	        System.out.println("Pedido " + order.getId() + " atualizado para " + status);

	        PaymentEvent paymentEvent = new PaymentEvent(
	        		order.getId(), order.getUserId(),  order.getStatus(), order.getTotal()
	        );

	        paymentProducer.sendPayment(paymentEvent);
	  
	    return order;
	}
	 

}