package com.crm.Service;

import java.util.List;
import com.crm.Entity.AdminAccound;
import com.crm.Entity.AdminCustomerInfo;
import com.crm.Entity.CustomerInfo;
import com.crm.Entity.CylinderType;
import com.crm.Entity.GodownStock;

public interface CrmService {
	AdminAccound Checkvalidity(AdminAccound adminAccound);
	CylinderType AddCylinderType(CylinderType cylinderType);
	List<CylinderType> viewAllCylinderTypes();
	void deleteCylinderTypeById(Integer Id);
	GodownStock AddGodownStock(GodownStock godownStock);
	List<GodownStock> ViewGodownStock();
	AdminAccound AddAdmin(AdminAccound adminAccound);
	CustomerInfo AddCustomerInfo(CustomerInfo customerInfo);
	AdminCustomerInfo AddCustomerInfo(AdminCustomerInfo adminCustomerInfo);
	List<CustomerInfo> ViewcustomerInfo();
	List<AdminCustomerInfo> ViewAdminCustomerInfo();
	List<AdminCustomerInfo> ViewAdminCustomerInfoById(int id);
	CustomerInfo loginCustomer(String hotelName, String password);	
	
	
}
