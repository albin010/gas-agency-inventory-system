package com.crm.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.crm.Entity.AdminAccound;
import com.crm.Entity.AdminCustomerInfo;
import com.crm.Entity.CustomerInfo;
import com.crm.Entity.CylinderType;
import com.crm.Entity.GodownStock;
import com.crm.Service.CrmService;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class CrmController {
	@Autowired
	CrmService crmService;

//*************************************************************************************************
	@PostMapping("/AddAdmin")
	public AdminAccound AddAdmin(@RequestBody AdminAccound adminAccound) {
		return crmService.AddAdmin(adminAccound);
	}

	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody AdminAccound adminAccound) {
		AdminAccound validAdmin = crmService.Checkvalidity(adminAccound);

		if (validAdmin != null) {
			return ResponseEntity.ok(Map.of("status", "success", "message", "Login successful", "user", validAdmin));
		} else {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
					.body(Map.of("status", "error", "message", "Invalid email or password"));
		}
	}

//****************************************************************************************************
	@PostMapping("/cylindertype")
	public CylinderType CylinderType(@RequestBody CylinderType cylinderType) {
		return crmService.AddCylinderType(cylinderType);
	}

	@GetMapping("/getAllCylinderTypes")
	public List<CylinderType> getAllCylinderTypes() {
		return crmService.viewAllCylinderTypes();
	}

	@DeleteMapping("/cylindertype/{id}")
	public void deleteCylinderType(@PathVariable Integer id) {
		crmService.deleteCylinderTypeById(id);

	}

//****************************************************************************************************
	@PostMapping("/AddGodownStock")
	public GodownStock AddGodownStock(@RequestBody GodownStock godownStock) {
		return crmService.AddGodownStock(godownStock);
	}

	@GetMapping("/getAllGodownStock")
	public List<GodownStock> getAllGodownStock() {
		return crmService.ViewGodownStock();
	}

//***************************************************************************************************
	@PostMapping("/AddcustomerInfo")
	public CustomerInfo AddcustomerInfo(@RequestBody CustomerInfo customerInfo) {
		return crmService.AddCustomerInfo(customerInfo);
	}

	@GetMapping("/ViewcustomerInfo")
	public List<CustomerInfo> ViewcustomerInfo() {
		return crmService.ViewcustomerInfo();
	}

	@PostMapping("/customerLogin")
	public ResponseEntity<?> loginCustomer(@RequestBody Map<String, String> credentials) {
		String hotelName = credentials.get("hotelName");
		String password = credentials.get("password");

		CustomerInfo customer = crmService.loginCustomer(hotelName, password);
		if (customer != null) {
			return ResponseEntity.ok(Map.of("status", "success", "message", "Login successful", "customer", customer));
		} else {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
					.body(Map.of("status", "error", "message", "Invalid credentials"));
		}
	}

//***************************************************************************************************
	@PostMapping("/AddAdminCustomerInfo")
	public AdminCustomerInfo AddAdminCustomerInfo(@RequestBody AdminCustomerInfo adminCustomerInfo) {
		return crmService.AddCustomerInfo(adminCustomerInfo);
	}

	@GetMapping("/ViewAdminCustomerInfo")
	public List<AdminCustomerInfo> ViewAdminCustomerInfo() {
		return crmService.ViewAdminCustomerInfo();
	}

	@GetMapping("/ViewAdminCustomerInfo/{id}")
	public List<AdminCustomerInfo> ViewAdminCustomerInfoById(@PathVariable int id) {
		return crmService.ViewAdminCustomerInfoById(id);
	}

}
