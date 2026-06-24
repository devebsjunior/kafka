package br.com.db.kafka.controller;
 

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.db.kafka.dto.OrderEvent;
import br.com.db.kafka.service.OrderConsumerService;
import br.com.db.kafka.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;
    @Autowired
    private OrderConsumerService consumer;

    public OrderController(OrderService service) {
        this.service = service;
    }

    
    //OrderController ele cria Order ( (gravar o userId, Total)
    
    
    @PostMapping
    public OrderEvent createOrder(@RequestParam Long userId,
                             @RequestParam Double total) {

        service.createOrder(userId, total); //criar  PENDIND CREATED
         OrderEvent order=new OrderEvent(userId,"prepared");
        consumer.consumerOrder(order);
      return order;
    }
}

	 
 
