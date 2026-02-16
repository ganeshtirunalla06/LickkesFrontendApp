//Sale.java
package com.lickees.entity;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "sales")
public class Sale {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private Double totalAmount;

	//private String paymentMode; // "CASH" or "UPI"
	
	@Enumerated(EnumType.STRING)
	private PaymentMode paymentMode;


	private LocalDateTime saleDate;

	@OneToMany(cascade = CascadeType.ALL)
	@JoinColumn(name = "sale_id") // Creates a Foreign Key in sale_items table
	private List<SaleItem> items;
}