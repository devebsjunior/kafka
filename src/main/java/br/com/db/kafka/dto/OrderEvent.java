package br.com.db.kafka.dto;

 


public class OrderEvent {
 
	
        private Long orderId;
	    private Long userId;
	    private Double total;
	    private String status;

   	    public OrderEvent() {}
	    public OrderEvent(Long orderId, Long userId, Double total, String status) {
	          this.orderId = orderId;
	          this.userId = userId;
	          this.total = total;
	          this.status = status;
	      }


	    public OrderEvent(Long userId, String status) {
			this.userId = userId;
			this.status = status;
		}
		public Long getOrderId() {
			return orderId;
		}


		public void setOrderId(Long orderId) {
			this.orderId = orderId;
		}


		public Long getUserId() { return userId; }
	    public Double getTotal() { return total; }
	    

	    public void setUserId(Long userId) { this.userId = userId; }
	    public void setTotal(Double total) { this.total = total; }
		public String getStatus() {
			return status;
		}
		public void setStatus(String status) {
			this.status = status;
		}
	   
	}

 
