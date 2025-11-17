package com.crm.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "CustomerInfo")
public class CustomerInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Customer_id")
    private Integer id;

    @Column(name = "admin_id")
    private Integer adminId;

    @Column(name = "Customer_HotelName")
    private String hotelName;

    @Column(name = "Customer_Phone")
    private String phone;

    @Column(name = "Customer_password")
    private String password;

    // ✅ Default constructor (required by JPA)
    public CustomerInfo() {}

    // ✅ All-args constructor
    public CustomerInfo(Integer adminId, String hotelName, String phone, String password) {
        this.adminId = adminId;
        this.hotelName = hotelName;
        this.phone = phone;
        this.password = password;
    }

    // ✅ Getters and Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getAdminId() {
        return adminId;
    }

    public void setAdminId(Integer adminId) {
        this.adminId = adminId;
    }

    public String getHotelName() {
        return hotelName;
    }

    public void setHotelName(String hotelName) {
        this.hotelName = hotelName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
