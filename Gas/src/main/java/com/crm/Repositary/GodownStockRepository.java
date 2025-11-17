package com.crm.Repositary;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crm.Entity.GodownStock;

public interface GodownStockRepository extends JpaRepository<GodownStock,Integer> {
	 GodownStock findTopByOrderByIdDesc();
	
}
