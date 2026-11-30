package day18;


import java.util.Arrays;


public class Stream03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {5,4,1,2,6,8,5,9,6,5,8,7,4,5,7,1,2};
		
		// 스트림으로 구성하여 중복제거하고, 정렬하며, 짝수만 출력
		Arrays.stream(arr)
		.distinct()
		.sorted()
		.filter(n -> n%2 == 0)
		.forEach(n -> System.out.println(n + " "));
		System.out.println(Arrays.toString(arr));
		

		
		// 스트림으로 구성하여 중복제거하고, 정렬하여, 홀수만 배열로 리턴
		System.out.println();
		int[] arr2 = Arrays.stream(arr)
		        .distinct()
		        .filter(n -> n % 2 == 1)
		        .toArray();
		System.out.println(Arrays.toString(arr2));
		


	}

}
