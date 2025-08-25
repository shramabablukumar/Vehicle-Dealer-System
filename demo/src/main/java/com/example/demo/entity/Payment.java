package com.example.demo.entity;

import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Payment {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	private Long dealerId;
	private Double amount;
	private String method;
	private String status;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getDealerId() {
		return dealerId;
	}
	public void setDealerId(Long dealerId) {
		this.dealerId = dealerId;
	}
	public Double getAmount() {
		return amount;
	}
	public void setAmount(Double amount) {
		this.amount = amount;
	}
	public String getMethod() {
		return method;
	}
	public void setMethod(String method) {
		this.method = method;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	@Override
	public int hashCode() {
		return Objects.hash(amount, dealerId, id, method, status);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Payment other = (Payment) obj;
		return Objects.equals(amount, other.amount) && Objects.equals(dealerId, other.dealerId)
				&& Objects.equals(id, other.id) && Objects.equals(method, other.method)
				&& Objects.equals(status, other.status);
	}
	@Override
	public String toString() {
		return "Payment [id=" + id + ", dealerId=" + dealerId + ", amount=" + amount + ", method=" + method
				+ ", status=" + status + "]";
	}
	public Payment(Long id, Long dealerId, Double amount, String method, String status) {
		super();
		this.id = id;
		this.dealerId = dealerId;
		this.amount = amount;
		this.method = method;
		this.status = status;
	}
	public Payment() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	

}
