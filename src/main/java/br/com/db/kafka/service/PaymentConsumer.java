package br.com.db.kafka.service;

 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
 
import br.com.db.kafka.dto.PaymentEvent;
 

 
@Service
public class PaymentConsumer {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    @Autowired
    private OrderService service;
 
    public PaymentConsumer(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    
    @KafkaListener(topics = "payment-topic")
    public void processPayment(PaymentEvent event) {

        System.out.println("Processando pagamento: " + event.getUserId());

        boolean success = true;

        PaymentEvent paymentEvent;

        if (success) {
            paymentEvent = new PaymentEvent(event.getUserId(),"CONFIRMED");
        } else {
            paymentEvent = new PaymentEvent(event.getUserId(), "FAILED");
        }
 
      
       
    System.out.println("Consumer ... Pagamento efetuado: " + event.getUserId());

    }
}