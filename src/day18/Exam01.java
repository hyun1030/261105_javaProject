package day18;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Exam01 {

	public static void main(String[] args) {
		// 여행비용 구하기
		// Customer 클래스 생성
		// 이름, 나이, 비용
		/* 
		 * 여행비용은 15세 이상은 100만원, 15세 미만은 80만원 계산
		 * 5명 가족이 패키지 여행을 떠난다고 가정했을 경우
		 * 1. 비용을 계산 => 총 여행 비용 => 출력
		 * 2. 고객 명단 => 이름순으로 정렬 => 출력 (이름,나이,금액)
		 * 3. 20살 이상인 성인 명단 출력 => 나이순으로 정렬 => 출력
		 * 
		 * 예)
		 * 이름: 신형만 나이: 40 비용: 100
		 * 이름: 봉미선 나이: 35 비용: 100
		 * 이름: 짱구 나이: 5 비용: 80
		 * 이름: 짱아 나이: 3 비용: 80
		 * 이름: 흰둥이 나이: 8 비용: 80
		 * 
		 * 총 여행경비 : 000
		 * 
		 * */
		
		List<Customer> customer = new ArrayList<>();
		customer.add(new Customer("신형만",40,100));
		customer.add(new Customer("봉미선",35,100));
		customer.add(new Customer("짱구",18,100));
		customer.add(new Customer("짱아",3,80));
		customer.add(new Customer("흰둥이",8,80));
		
		//1. 비용을 계산 => 총 여행 비용 => 출력
		//stream 객체는 customer -> int 형 변환
		int sum = customer
				.stream().map(n -> n.getMoney())
				.mapToInt(n -> n.intValue())
				.sum();
		System.out.println("총 여행 비용 : "+sum);
		System.out.println("------");
		
		//2. 고객 명단 => 이름순으로 정렬 => 출력 (이름,나이,금액)
		customer.stream().sorted(new Comparator<Customer>() {

			@Override
			public int compare(Customer o1, Customer o2) {
				// TODO Auto-generated method stub
				return o1.getName().compareTo(o2.getName());
			}

		}).forEach(n->System.out.println(n));
		System.out.println("------");
		
		
		
		//20살 이상인 성인 명단 출력 => 나이순으로 정렬 => 출력
		long count = customer.stream().filter(n ->n.getAge() >=20).count();
		System.out.println(count+"명");
		
		//customer.stream().sorted().forEach(n -> System.out.println(n));
		customer.stream().filter(n -> n.getAge() >=20)
		.sorted(new Comparator<Customer>() {

			@Override
			public int compare(Customer o1, Customer o2) {
				// TODO Auto-generated method stub
				return o2.getAge()-o1.getAge();
			}
			
		}).forEach(n -> System.out.println(n));
		
		
		

	}

}
class Customer {
	private String name;
	private int age;
	private int money;
	
	public Customer() {}
	public Customer(String name) {
		this.name = name;
	}
	
	public Customer(String name, int age) {
		this.name = name;
		this.age = age;
		clacMoney();
	}
	public void clacMoney() {
		this.money = age >=15 ? 100 : 80;
	}
	
	public Customer(String name, int age, int money) {
		this.name = name;
		this.age = age;
		this.money = money;
	}
	
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public int getMoney() {
		return money;
	}
	public void setMoney(int money) {
		this.money = money;
	}
	@Override
	public String toString() {
		return "이름: " + name + " 나이: " + age + " 비용: " + money;
	}
	
}
