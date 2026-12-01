package Bank;

public class Customer {
	// 은행이름, 계좌번호, 잔액, 예금주
	private String cusName;
	private int cusNum;
	private int cusMoney;
	private String cusAccount; //예금주
	
	public Customer() {}
	
	public Customer(String cusName, int cusNum, int cusMoney, String cusAccount) {
		this.cusName = cusName;
		this.cusNum = cusNum;
		this.cusMoney = cusMoney;
		this.cusAccount = cusAccount;
		
	}

	public String getCusName() {
		return cusName;
	}

	public void setCusName(String cusName) {
		this.cusName = cusName;
	}

	public int getCusNum() {
		return cusNum;
	}

	public void setCusNum(int cusNum) {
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
		return "Customer [cusName=" + cusName + ", cusNum=" + cusNum + ", cusMoney=" + cusMoney + ", cusAccount="
				+ cusAccount + "]";
	}
	
	
	
	
}
