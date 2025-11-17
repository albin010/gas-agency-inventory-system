package com.crm.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "GodownStock")
public class GodownStock {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "GodownStock_id")
	private Integer id;
	@Column(name = "GodownStock_date")
	private String date;
	@Column(name = "GodownStock_cylinderType")
	private String cylinderType; // e.g., "19KG" or "5KG"
	@Column(name = "GodownStock_fullCylinders")
	private int fullCylinders;
	@Column(name = "GodownStock_emptyCylinders")
	private int emptyCylinders;
	@Column(name = "GodownStock_balance")
	private int balance;
	@Column(name = "GodownStock_amountAdmin1")
	private double amountAdmin1;
	@Column(name = "GodownStock_amountAdmin2")
	private double amountAdmin2;
	@Column(name = "GodownStock_totalAmount")
	private double totalAmount;

	public GodownStock() {
	}

	public GodownStock(String date, String cylinderType, int fullCylinders, int emptyCylinders, int balance,
			double amountAdmin1, double amountAdmin2, double totalAmount) {
		this.date = date;
		this.cylinderType = cylinderType;
		this.fullCylinders = fullCylinders;
		this.emptyCylinders = emptyCylinders;
		this.balance = balance;
		this.amountAdmin1 = amountAdmin1;
		this.amountAdmin2 = amountAdmin2;
		this.totalAmount = totalAmount;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getCylinderType() {
		return cylinderType;
	}

	public void setCylinderType(String cylinderType) {
		this.cylinderType = cylinderType;
	}

	public int getFullCylinders() {
		return fullCylinders;
	}

	public void setFullCylinders(int fullCylinders) {
		this.fullCylinders = fullCylinders;
	}

	public int getEmptyCylinders() {
		return emptyCylinders;
	}

	public void setEmptyCylinders(int emptyCylinders) {
		this.emptyCylinders = emptyCylinders;
	}

	public int getBalance() {
		return balance;
	}

	public void setBalance(int balance) {
		this.balance = balance;
	}

	public double getAmountAdmin1() {
		return amountAdmin1;
	}

	public void setAmountAdmin1(double amountAdmin1) {
		this.amountAdmin1 = amountAdmin1;
	}

	public double getAmountAdmin2() {
		return amountAdmin2;
	}

	public void setAmountAdmin2(double amountAdmin2) {
		this.amountAdmin2 = amountAdmin2;
	}

	public double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}
}
