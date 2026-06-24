package br.com.db.kafka.controller;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.db.kafka.dto.PaymentEvent;
import br.com.db.kafka.service.OrderService;
import br.com.db.kafka.service.PaymentConsumer;

 
 

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @Autowired
    private  OrderService orderService;
    @Autowired
    private PaymentConsumer  service;
    
    
    @PostMapping
    public String processPayment(@RequestParam Long userId,
                                 @RequestParam String status) {
        orderService.updateByUser(userId, status);
        System.out.println("Pagamento enviado para Kafka");
        PaymentEvent event = new PaymentEvent(userId,status);
        service.processPayment(event);
        return "Pagamento enviado para processamento";
      }
}
