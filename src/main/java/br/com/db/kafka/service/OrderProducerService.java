package br.com.db.kafka.service;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import br.com.db.kafka.dto.OrderEvent;


@Service
public class OrderProducerService {

    private final KafkaTemplate<String, Object> kafkaTemplate;
   
    public OrderProducerService(KafkaTemplate<String, Object> kafkaTemplate) {
            this.kafkaTemplate = kafkaTemplate;
     }
    
  
    public void sendOrder(OrderEvent order) {
            kafkaTemplate.send("orders-topic", order);
            System.out.println(" ENVIAR --->Producer Pedido enviado para Kafka .....");
    }
    
   
 }
 
