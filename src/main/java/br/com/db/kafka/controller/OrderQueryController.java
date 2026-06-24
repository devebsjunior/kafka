  package br.com.db.kafka.controller;

	import org.springframework.web.bind.annotation.*;

	import java.util.List;

	import br.com.db.kafka.model.Order;
 	import org.springframework.web.bind.annotation.*;
	import java.util.List;
	import br.com.db.kafka.model.Order;
	import br.com.db.kafka.repository.OrderRepository;

	@RestController
	@RequestMapping("/orders")
	public class OrderQueryController {

	    private final OrderRepository repository;

	    public OrderQueryController(OrderRepository repository) {
	        this.repository = repository;
	    }

	    @GetMapping("/{id}")
	    public Order getById(@PathVariable Long id) {
	        return repository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));
	    }

	    @GetMapping
	    public List<Order> list() {
	        return repository.findAll();
	    }
	}