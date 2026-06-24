package br.com.db.kafka.service;
 

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

 
import br.com.db.kafka.dto.PaymentEvent;
 


@Service
public class PaymentProducerService {

	private final KafkaTemplate<String, Object> kafkaTemplate;

    public PaymentProducerService(KafkaTemplate<String, Object> kafkaTemplate) {
            this.kafkaTemplate = kafkaTemplate;
     }

    public void sendPayment(PaymentEvent payment) {
            kafkaTemplate.send("payment-topic", payment);
            System.out.println("Mensagem enviada para payment-topic");
            System.out.println(" Pedido enviado para Kafka .....");
            System.out.println("processando Pagamento .....");
            
    }
    
 
 }
 
