package Model;

public class Billing {

	private int billId;
	private int patientId;
	private int AppId;
	private double totalAmount;
	private String payment_status;
	

	// Getters and Setters
	public int getBillId() { return billId; }
	public void setBillId(int billId) { this.billId = billId; }

	public int getPatientId() { return patientId; }
	public void setPatientId(int patientId) { this.patientId = patientId; }

	

	public double getTotalAmount() { return totalAmount; }
	public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
	
	public int getAppId() {return AppId;}
	public void setAppId(int appId) {this.AppId = appId;}
	
	
	public String getPayment_status() {return payment_status;}
	
	public void setPayment_status(String payment_status) {this.payment_status = payment_status;
	}
	
	
	public Billing(int billId, int patientId, int appId, double totalAmount, String payment_status) {
		super();
		this.billId = billId;
		this.patientId = patientId;
		this.AppId = appId;
		this.totalAmount = totalAmount;
		this.payment_status = payment_status;
	}
	 
	}



