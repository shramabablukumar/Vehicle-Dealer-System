package com.example.demo.entity;



import java.util.Objects;

import com.example.demo.Domain.VehicleStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Vechiles {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String model;

	private Double Price;
	@Enumerated(EnumType.STRING)
	private VehicleStatus status = VehicleStatus.AVAILABLE;
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "dealer_id")
	private Dealer dealer;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getModel() {
		return model;
	}
	public void setModel(String model) {
		this.model = model;
	}
	public Double getPrice() {
		return Price;
	}
	public void setPrice(Double price) {
		Price = price;
	}
	public VehicleStatus getStatus() {
		return status;
	}
	public void setStatus(VehicleStatus status) {
		this.status = status;
	}
	public Dealer getDealer() {
		return dealer;
	}
	public void setDealer(Dealer dealer) {
		this.dealer = dealer;
	}
	@Override
	public int hashCode() {
		return Objects.hash(Price, dealer, id, model, status);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Vechiles other = (Vechiles) obj;
		return Objects.equals(Price, other.Price) && Objects.equals(dealer, other.dealer)
				&& Objects.equals(id, other.id) && Objects.equals(model, other.model) && status == other.status;
	}
	@Override
	public String toString() {
		return "Vechiles [id=" + id + ", model=" + model + ", Price=" + Price + ", status=" + status + ", dealer="
				+ dealer + "]";
	}
	public Vechiles(Long id, String model, Double price, VehicleStatus status, Dealer dealer) {
		super();
		this.id = id;
		this.model = model;
		Price = price;
		this.status = status;
		this.dealer = dealer;
	}
	public Vechiles() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	
}
	
	
	
	
	
	


