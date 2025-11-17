package com.crm.Repositary;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.crm.Entity.AdminAccound;

@Repository
public interface AdminAccoundRepository extends JpaRepository<AdminAccound, Integer> {

   
	AdminAccound findByAdminEmailAndAdminPassword(String adminEmail, String adminPassword);
}
