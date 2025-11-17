package com.crm.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.crm.Entity.AdminAccound;
import com.crm.Entity.AdminCustomerInfo;
import com.crm.Entity.CustomerInfo;
import com.crm.Entity.CylinderType;
import com.crm.Entity.GodownStock;
import com.crm.Repositary.AdminAccoundRepository;
import com.crm.Repositary.AdminCustomerInfoRepository;
import com.crm.Repositary.CustomerInfoRepository;
import com.crm.Repositary.CylinderTypeRepository;
import com.crm.Repositary.GodownStockRepository;

@Service
public class CrmServiceImpli implements CrmService {

	@Autowired
	CylinderTypeRepository cylinderTypeRepository;
	@Autowired
	GodownStockRepository godownStockRepository;
	@Autowired
	AdminAccoundRepository adminAccoundRepository;
	@Autowired
	CustomerInfoRepository customerInfoRepository;
	@Autowired
	AdminCustomerInfoRepository adminCustomerInfoRepository;

//***************************************************************************************************************
	@Override
	public AdminAccound AddAdmin(AdminAccound adminAccound) {
		return adminAccoundRepository.save(adminAccound);
	}

	@Override
	public AdminAccound Checkvalidity(AdminAccound adminAccound) {
		return adminAccoundRepository.findByAdminEmailAndAdminPassword(adminAccound.getAdminEmail(),
				adminAccound.getAdminPassword());
	}

	@Override
	public void deleteCylinderTypeById(Integer Id) {
		// TODO Auto-generated method stub
		cylinderTypeRepository.deleteById(Id);
		;
	}

//***************************************************************************************************************

	@Override
	public CylinderType AddCylinderType(CylinderType cylinderType) {

		return cylinderTypeRepository.save(cylinderType);
	}

	@Override
	public List<CylinderType> viewAllCylinderTypes() {
		// TODO Auto-generated method stub
		return cylinderTypeRepository.findAll();
	}

//***************************************************************************************************************
	@Override
	public GodownStock AddGodownStock(GodownStock godownStock) {

		// 1. Get the last saved stock entry (to know previous balance)
		GodownStock lastStock = godownStockRepository.findTopByOrderByIdDesc(); // gets latest entry

		int previousBalance = (lastStock != null) ? lastStock.getBalance() : 0;

		// 2. Calculate new balance
		int newBalance = previousBalance + godownStock.getFullCylinders() - godownStock.getEmptyCylinders();
		godownStock.setBalance(newBalance);

		// 3. Calculate total amount
		godownStock.setTotalAmount(godownStock.getAmountAdmin1() + godownStock.getAmountAdmin2());

		// 4. Save to database
		return godownStockRepository.save(godownStock);
	}

	@Override
	public List<GodownStock> ViewGodownStock() {

		return godownStockRepository.findAll();
	}

//*************************************************************************************************
	@Override
	public CustomerInfo AddCustomerInfo(CustomerInfo customerInfo) {
		return customerInfoRepository.save(customerInfo);
	}

	@Override
	public List<CustomerInfo> ViewcustomerInfo() {
		// TODO Auto-generated method stub
		return customerInfoRepository.findAll();
	}

	public CustomerInfo loginCustomer(String hotelName, String password) {
		return customerInfoRepository.findByHotelNameAndPassword(hotelName, password);
	}
//*************************************************************************************************

	@Override
	public AdminCustomerInfo AddCustomerInfo(AdminCustomerInfo adminCustomerInfo) {

		// 1️⃣ Fetch last record for the same customer (previous day’s data)
		AdminCustomerInfo lastRecord = adminCustomerInfoRepository
				.findTopByCustomerIdOrderByAdmincusinfoIdDesc(adminCustomerInfo.getCustomerId());

		int previousCredit = 0;
		int previousBalance = 0;

		if (lastRecord != null) {
			previousCredit = (int) lastRecord.getCredit();
			previousBalance = (int) lastRecord.getBalance();
		}

		// 2️⃣ Extract current entry values from frontend (React form)
		int full = adminCustomerInfo.getFull(); // new full cylinders given today
		int empty = adminCustomerInfo.getEmpty(); // empty cylinders returned today
		int cylinderAmount = adminCustomerInfo.getCylinder_amound(); // price per cylinder
		int amountPaid = (int) adminCustomerInfo.getDebit(); // amount paid today by customer

		// 3️⃣ Calculate today's total amount (rate * full)
		int totalAmount = full * cylinderAmount;

		// 4️⃣ Calculate balance (carry forward previous + full - empty)
		int newBalance = previousBalance + full - empty;

		// 5️⃣ Calculate credit (previous credit + today's total - today's paid amount)
		int newCredit = previousCredit + totalAmount - amountPaid;

		// 6️⃣ Set calculated fields back to entity
		adminCustomerInfo.setBalance(newBalance);
		adminCustomerInfo.setCylinder_amound(cylinderAmount);
		adminCustomerInfo.setAmound(totalAmount);
		adminCustomerInfo.setDebit(amountPaid);
		adminCustomerInfo.setCredit(newCredit);

		// 7️⃣ Save to database
		return adminCustomerInfoRepository.save(adminCustomerInfo);
	}

	@Override
	public List<AdminCustomerInfo> ViewAdminCustomerInfo() {
		// TODO Auto-generated method stub
		return adminCustomerInfoRepository.findAll();
	}

	@Override
	public List<AdminCustomerInfo> ViewAdminCustomerInfoById(int id) {
		return adminCustomerInfoRepository.findByCustomerIdOrderByAdmincusinfoIdDesc(id);
	}

}
