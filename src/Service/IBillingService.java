package Service;

import java.util.List;

import Model.Billing;

	public interface IBillingService {
	    boolean generateBill(Billing billing);
	    List<Billing> getAllBills();
	    boolean deleteBill(int billId);
}
