package com.crm.Repositary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crm.Entity.AdminCustomerInfo;

public interface AdminCustomerInfoRepository extends JpaRepository<AdminCustomerInfo,Integer>{
	AdminCustomerInfo findTopByCustomerIdOrderByAdmincusinfoIdDesc(int customerId);
	 List<AdminCustomerInfo> findByCustomerIdOrderByAdmincusinfoIdDesc(int customerId);
	
}
