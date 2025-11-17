package com.crm.Repositary;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crm.Entity.CustomerInfo;

public interface CustomerInfoRepository extends JpaRepository<CustomerInfo,Integer>{
	 CustomerInfo findByHotelNameAndPassword(String hotelName, String password);
}
