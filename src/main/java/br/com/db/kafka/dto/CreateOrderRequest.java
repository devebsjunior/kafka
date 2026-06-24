package br.com.db.kafka.dto;

public class CreateOrderRequest {
 

	    private Long userId;
	    private Double total;

	    public CreateOrderRequest() {}

	    public Long getUserId() { return userId; }
	    public Double getTotal() { return total; }

	    public void setUserId(Long userId) { this.userId = userId; }
	    public void setTotal(Double total) { this.total = total; }
 }
