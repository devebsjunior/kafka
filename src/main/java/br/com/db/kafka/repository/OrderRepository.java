package br.com.db.kafka.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.db.kafka.model.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

  
    
    List<Order> findByStatus(String status);
    Optional<Order> findByUserId(Long userId);
 
}