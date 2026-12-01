package Bank;

public class Customer{
	// 은행이름, 계좌번호, 잔액, 예금주
	private String cusName; 	// 은행명
	private String cusNum; 		// 계좌번호
	private int cusMoney; 		// 잔액
	private String cusAccount; 	//예금주

	
	public Customer(String cusName, String cusNum, int cusMoney, String cusAccount) {
		this.cusName = cusName;
		this.cusNum = cusNum;
		this.cusMoney = cusMoney;
		this.cusAccount = cusAccount;
		
	}
	
//	public Customer(String cusNum) {
//		this.cusNum = cusNum;
//	}


	public String getCusName() {
		return cusName;
	}


	public void setCusName(String cusName) {
		this.cusName = cusName;
	}


	public String getCusNum() {
		return cusNum;
	}


	public void setCusNum(String cusNum) {
		this.cusNum = cusNum;
	}


	public int getCusMoney() {
		return cusMoney;
	}


	public void setCusMoney(int cusMoney) {
		this.cusMoney = cusMoney;
	}


	public String getCusAccount() {
		return cusAccount;
	}


	public void setCusAccount(String cusAccount) {
		this.cusAccount = cusAccount;
	}


	@Override
	public String toString() {
		return cusName + " | " + cusNum + " | " + cusMoney + " | " + cusAccount;
	}
	
	

	
}
