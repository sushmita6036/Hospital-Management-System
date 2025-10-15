package Service;

import dao.BillingDAO;
import Model.Billing;
import java.util.List;

public class BillingServiceImpl implements IBillingService {

    private BillingDAO billingDAO = new BillingDAO();

    @Override
    public boolean generateBill(Billing billing) {
        return billingDAO.generateBill(billing);
    }

    @Override
    public List<Billing> getAllBills() {
        return billingDAO.getAllBills();
    }

    @Override
    public boolean deleteBill(int billId) {
        return billingDAO.deleteBill(billId);
    }

	
}
