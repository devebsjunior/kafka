package br.com.db.kafka.dto;
 

 public class PaymentEvent {

	    private Long orderId;
	    private String status; 
	    private Double total;
	    private Long userId;

	    public PaymentEvent() {
	    }

	    public PaymentEvent(Long userId, String status) {
	        this.userId = userId;
	        this.status = status;
	    }
	    
	    

	    public PaymentEvent(Long orderId,Long userId, String status, Double total ) {
	    	this.orderId = orderId;
	    	this.userId = userId;
			this.status = status;
			this.total = total;
			
		}

		public Long getOrderId() {
	        return orderId;
	    }

	    public void setOrderId(Long orderId) {
	        this.orderId = orderId;
	    }

	    public String getStatus() {
	        return status;
	    }

	    public void setStatus(String status) {
	        this.status = status;
	    }

		public Double getTotal() {
			return total;
		}

		public void setTotal(Double total) {
			this.total = total;
		}

		public Long getUserId() {
			return userId;
		}

		public void setUserId(Long userId) {
			this.userId = userId;
		}

	 
	    
	}