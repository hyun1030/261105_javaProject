package Bank;


import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BankController {

	private List<Customer> bankList = new ArrayList<>(); // 전체 고객 리스트
	private Customer mybank; // 내 계좌정보
	
	public BankController() {
		bankList.add(new Customer("우리은행", "1002", 200000, "김미선"));
		bankList.add(new Customer("우리은행", "1003", 200000, "김순희"));
		bankList.add(new Customer("우리은행", "1004", 200000, "이순신"));

		bankList.add(new Customer("신한은행", "2002", 50000, "흰둥이"));
		bankList.add(new Customer("신한은행", "2003", 100000, "짱아"));
		bankList.add(new Customer("신한은행", "2004", 6000, "짱구"));
	}

	public void myname(Scanner scan) {
		// 은행명, 고객명, 계좌번호, 금액
		
		System.out.println("내계좌 확인");
		
		System.out.println("은행명 입력");
		String name = scan.next();
		
		System.out.println("계좌번호 입력");
		String num = scan.next();
		
		System.out.println("금액 입력");
		int money = scan.nextInt();
		
		System.out.println("예금주 입력");
		String account = scan.next();
		// String cusName, int cusNum, String cusMoney, String cusAccount
		mybank = new Customer(name,num,money,account);
		System.out.println(mybank);
		System.out.println("계좌 확인 완료");
		
		
		
		
	}
	
	// 파일 설정
	


	// 입금
	public void DepositBank(Scanner scan) {
		// 대상 mybank

		System.out.println("입금 금액을 입력해주세요");
		int money = scan.nextInt(); // 입금 금액
		int amount = mybank.getCusMoney(); // 잔액

		
		if(money <=0) {
			System.out.println("입금 금액은 0원 이상이어야 합니다.");
			return;
		}
		amount = money + amount;
		System.out.println(money + "원 입금완료 되었습니다.");
		System.out.println("현재 잔액 : "+amount + "원");
		mybank.setCusMoney(amount);
		System.out.println(mybank);
		
	}
	
	// 출금
	public boolean WithdrawalBank(Scanner scan) {
		// 대상 my bank
		System.out.println("출금할 금액을 입력해주세요");
		int money = scan.nextInt(); // 출금 금액
		int amount = mybank.getCusMoney(); // 잔액
		
		if(money <=0) {
			System.out.println("출금 금액은 0원 이상이어야 합니다.");
			return false;
		}
		
		if(amount < money) {
			System.out.println("잔액이 부족합니다.");
			return false;
		}
		
		amount = amount - money;
		System.out.println(money + "원 출금완료 되었습니다.");
		System.out.println("현재 잔액 : " + amount + "원");
		mybank.setCusMoney(amount);
		System.out.println(mybank);
		
		return true;

	}

	// 송금 (내 계좌 -> 타 계좌)
	public void RemittanceBank(Scanner scan) {
		System.out.println("송금할 금액을 입력해주세요");
//		int money = scan.nextInt(); // 송금 금액
//		int amount = mybank.getCusMoney(); // 잔액
		
//		for(Customer tmp : bankList) {
//			if(tmp.getCusNum().equals(bankList)) {
//				System.out.println("보낼 금액 입력");
//				int m = scan.nextInt();
//				System.out.println(m);
//				return;
//				
//			} 
//		}
		int you = scan.nextInt();
		for(int i=0; i<bankList.size(); i++) {
			
//			if(you == bankList.get(i).getCusNum()) {
//				System.out.println("얼마 보낼래?");
//				int me = scan.nextInt();
//			} else 
//				System.out.println();
			
		}
		
		
		
	}

	// 내계좌보기
	public void MyBank() {
//		try {
//
//			PrintWriter pw = new PrintWriter(new FileWriter("woori.txt"));
//			pw.write("홍길동 1001 100000 \n");
//			pw.write("김미선 1002 200000 \n");
//			pw.write("이순신 1003 100000 \n");
//			pw.close();
//
//		} catch (IOException e) {
//			e.printStackTrace();
//		}

	}


}

