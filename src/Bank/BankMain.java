package Bank;

import java.util.Scanner;

public class BankMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scan = new Scanner(System.in);
		
		BankController bc = new BankController();
		
		// 내계좌 지정하기
		bc.myname(scan);
		
		
		int menu = 0;
		do {
			System.out.println("선택");
			System.out.println("1. 입금 | 2. 출금 | 3. 송금 | 4. 내 계좌 보기 | 5. 종료");
			menu = scan.nextInt();
			
			switch(menu) {
			case 1: bc.DepositBank(scan); break;
			case 2: bc.WithdrawalBank(scan); break;
			case 3: bc.RemittanceBank(scan); break;
			case 4: bc.MyBank(); break;
			case 5: 
				System.out.println("종료");
				break;
			default :
				
			}
		} while(menu !=5);
		
		scan.close();

	}

}
