package com.crm.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "AdminCustomerInfo")
public class AdminCustomerInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "admincusinfo_id")
    private Integer admincusinfoId;

    @Column(name = "date")
    private String date;

    @Column(name = "admin_id")
    private Integer adminId;

    @Column(name = "customer_id")
    private Integer customerId;

    @Column(name = "type_id")
    private int type;

    @Column(name = "full")
    private int full;

    @Column(name = "empty_cylinders")
    private int empty;

    @Column(name = "balance")
    private int balance;
    
    @Column(name = "cylinder_amound")
    private int cylinder_amound;
    
    @Column(name = "total_amound")
    private int amound;

    @Column(name = "debit")
    private double debit;

    @Column(name = "credit")
    private double credit;

    // ✅ Full-argument constructor
    public AdminCustomerInfo(Integer admincusinfoId, String date, Integer adminId, Integer customerId,
                             int type, int full, int empty, int balance,int cylinder_amound,int amound, double debit, double credit) {
        this.admincusinfoId = admincusinfoId;
        this.date = date;
        this.adminId = adminId;
        this.customerId = customerId;
        this.type = type;
        this.full = full;
        this.empty = empty;
        this.balance = balance;
        this.amound=amound;
        this.debit = debit;
        this.credit = credit;
        this.cylinder_amound=cylinder_amound;
        
    }

    // ✅ Default constructor (required by JPA)
    public AdminCustomerInfo() {}

    // ✅ Getters and Setters
    public Integer getAdmincusinfoId() {
        return admincusinfoId;
    }

    public void setAdmincusinfoId(Integer admincusinfoId) {
        this.admincusinfoId = admincusinfoId;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public Integer getAdminId() {
        return adminId;
    }

    public void setAdminId(Integer adminId) {
        this.adminId = adminId;
    }

    public Integer getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Integer customerId) {
        this.customerId = customerId;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public int getFull() {
        return full;
    }

    public void setFull(int full) {
        this.full = full;
    }

    public int getEmpty() {
        return empty;
    }

    public void setEmpty(int empty) {
        this.empty = empty;
    }

    public int getBalance() {
        return balance;
    }

    public int getCylinder_amound() {
		return cylinder_amound;
	}

	public void setCylinder_amound(int cylinder_amound) {
		this.cylinder_amound = cylinder_amound;
	}

	public int getAmound() {
		return amound;
	}

	public void setAmound(int amound) {
		this.amound = amound;
	}

	public void setBalance(int balance) {
        this.balance = balance;
    }

    public double getDebit() {
        return debit;
    }

    public void setDebit(double debit) {
        this.debit = debit;
    }

    public double getCredit() {
        return credit;
    }

    public void setCredit(double credit) {
        this.credit = credit;
    }
}
