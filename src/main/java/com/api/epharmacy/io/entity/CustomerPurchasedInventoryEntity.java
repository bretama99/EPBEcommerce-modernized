package com.api.epharmacy.io.entity;

import java.time.Instant;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import org.springframework.data.annotation.CreatedDate;

import com.api.epharmacy.model.audit.Audit;

@Entity(name="customer_purchased_inventory")
public class CustomerPurchasedInventoryEntity extends Audit {

	private static final long serialVersionUID = -5037377443545177244L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long customerPurchasedInventoryId;

	@Column(nullable = false)
	private String customerId;

	@Column(nullable = false)
	private long inventoryId;

	@Column(nullable = false)
	private double quantity;

	@Column(nullable = false)
	private double costPrice;

	@Column(nullable = false)
	private Instant purchasedDate;

	@Column(nullable = false)
	private long companyId;

	public long getCompanyId() {
		return companyId;
	}

	public void setCompanyId(long companyId) {
		this.companyId = companyId;
	}

	public long getCustomerPurchasedInventoryId() {
		return customerPurchasedInventoryId;
	}

	public void setCustomerPurchasedInventoryId(long customerPurchasedInventoryId) {
		this.customerPurchasedInventoryId = customerPurchasedInventoryId;
	}

	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	public long getInventoryId() {
		return inventoryId;
	}

	public void setInventoryId(long inventoryId) {
		this.inventoryId = inventoryId;
	}

	public double getQuantity() {
		return quantity;
	}

	public void setQuantity(double quantity) {
		this.quantity = quantity;
	}

	public double getCostPrice() {
		return costPrice;
	}

	public void setCostPrice(double costPrice) {
		this.costPrice = costPrice;
	}

	public Instant getPurchasedDate() {
		return purchasedDate;
	}

	public void setPurchasedDate(Instant purchasedDate) {
		this.purchasedDate = purchasedDate;
	}
	
}
