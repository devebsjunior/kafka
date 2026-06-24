package br.com.db.kafka.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import br.com.db.kafka.dto.OrderEvent;
import br.com.db.kafka.repository.OrderRepository;
import jakarta.annotation.PostConstruct;

@Service
public class OrderConsumerService {

	@Autowired
	private  OrderRepository repository;
	
    @Autowired
	private OrderService service;
    
 


	@PostConstruct
	public void init() {
    System.out.println("  OrderConsumerService carregado!");
	}


	@KafkaListener(topics = "orders-topic" )
	public void consumerOrder(OrderEvent event) {
	 System.out.println("RECEBENDO o PEDIDO -->CONSUMER");
     System.out.println("ESTOU NO ORDER ....Pedido recebido: " + event.getUserId());
  
	}

}