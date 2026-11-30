package day18;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.IntStream;

public class StreamEx01 {

	public static void main(String[] args) {
		// class 생성 Student (이름, 점수)
		
		// List<Student> list
		// 10명의 학생 추가
		List<Student> student = new ArrayList<>();
		
		student.add(new Student("kim",78));
		student.add(new Student("lee",96));
		student.add(new Student("park",52));
		student.add(new Student("choi",85));
		student.add(new Student("lim",77));
		student.add(new Student("hong",66));
		student.add(new Student("ji",41));
		student.add(new Student("jo",55));
		student.add(new Student("cha",81));
		student.add(new Student("kwon",91));
		
		// stream 구성해서 출력 => forEach()
		student.stream().forEach(n -> System.out.println(n));
		
		// 모든 학생의 점수 합계 sum() int로 변환
		// n : Student (name, score)
		int sum = 
		student.stream()
		.map(n -> n.getScore())
		.mapToInt(n -> n.intValue())
		.sum();
		System.out.println("점수 합계 : "+sum);
		
//		student.stream().forEach(n -> {
//			String name = n.getName();
//			int score =n.getScore();
//			System.out.println(name + " : " + score);
//		});
		
		// 모든 학생의 인원수 count()
		long count = student.stream().count();
		
		// 점수가 80점 이상인 학생 수 filter() count()
		long count2 = student.stream().filter(n -> n.getScore() >=80).count();
		System.out.println(count2 + "명");
	
		
		// 이름 순으로 정렬하여 출력
		student.stream().sorted(new Comparator<Student>() {

			@Override
			public int compare(Student o1, Student o2) {
				// TODO Auto-generated method stub
				return o1.getName().compareTo(o2.getName());
			}
		}).forEach(n -> System.out.println(n));
		
		System.out.println("--------------------");
		// 클래스에서 직접 구현 implement => Comparable()
		student.stream().sorted().forEach(n->System.out.println(n));

	}

}
class Student implements Comparable<Student>{
	private String name;
	private int score;
	
	public Student() {}

	public Student(String name) {
		this.name = name;
	}
	
	public Student(String name, int score) {
		this.name = name;
		this.score = score;
	}
	
	@Override
	public int compareTo(Student o) {
		// 점수기준 내림차순
		return o.getScore() - this.score;
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getScore() {
		return score;
	}
	public void setScore(int score) {
		this.score = score;
	}
	@Override
	public String toString() {
		return name + " : " + score;
	}

	
	
	
	
}
