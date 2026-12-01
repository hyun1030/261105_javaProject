package wordPackage;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class WordController {
	private List<Word> wordBook = new ArrayList<>();
	// 기본단어 추가
	// 1. 단어 등록 | 2. 단어검색 | 3. 단어수정 | 4. 전체단어출력 | 5. 단어삭제 | 6. 파일로 내보내기 | 7. 종료
	public WordController() {
		
		List<String> list = new ArrayList<>(Arrays.asList("뜻1","뜻2","뜻3"));
		wordBook.add(new Word("강아지", list));
		
		List<String> list2 = new ArrayList<>(Arrays.asList("뜻1","뜻2","뜻3"));
		wordBook.add(new Word("고양이",list2));
		
		List<String> list3 = new ArrayList<>(Arrays.asList("뜻1","뜻2","뜻3"));
		wordBook.add(new Word("호랑이",list3));

	}
	
	// 1. 단어등록
	public void insertWord(Scanner scan) {
		System.out.println("단어를 입력해주세요 > ");
		
		//scan.nextLine();
		String name = scan.next();
		
		
		// 입력 받은 단어가 이미 있는 단어인지 확인
		if(wordBook.contains(new Word(name))) {
			System.out.println("이미 존재하는 단어입니다.");
			return;
		}
		scan.nextLine(); // 이전에 입력된 enter 값을 지우기
		
		List<String> list = new ArrayList<>();
		
		while(true) {
			System.out.println("뜻을 입력해주세요 > (종료 = 0번) ");	
			// 뜻에 띄어쓰기 포함
			String mean = scan.nextLine();
			//scan.nextLine();
			
			if(mean.equals("0")) {
				break;
			}
			list.add(mean);
		}
		wordBook.add(new Word(name,list));
		System.out.println("단어 등록 완료");
	}
	
	// 2. 단어검색
	public void searchWord(Scanner scan) {
		System.out.println("검색할 단어를 입력해주세요 >");
		String word2 = scan.nextLine();
		
		int wordIndex = wordBook.indexOf(new Word(word2));
		if(wordIndex == -1) {
			System.out.println("검색할 단어가 없습니다.");
			return;
		}
		wordBook.get(wordIndex).print();
	}
	
	// 4. 전체단어 출력
	public void printWordBook() {
		//오름차순정렬
		wordBook.sort(null); // 이미 클래스에서 구현 완료
		Collections.sort(wordBook); // 내부 구현에 따라 정렬
		
//		wordBook.sort(new Comparator<word>)() {
//
//			@Override
//			public int compare(word o1, word o2) {
//				// 단어만으로 정렬
//				return o1.getWord().compareTo(o2.getWord());
//			}
//			
//		};
		for(Word w : wordBook) {
			w.print();
		}
	}
	
	// 5. 단어삭제
	public void removeWord(Scanner scan) {
		System.out.println("삭제할 단어를 입력해주세요 > ");
		String word2 = scan.nextLine();
		
		int wordIndex = wordBook.indexOf(new Word(word2));
		if(wordIndex == -1) {
			System.out.println("삭제할 단어가 없습니다.");
			return;
		}
		wordBook.remove(wordIndex);
	}
	
	// 3. 단어수정
	public void modifyWord(Scanner scan) {
		System.out.println("수정할 단어를 입력해주세요 >");
		String word2 = scan.nextLine();
		
		int wordIndex = wordBook.indexOf(new Word(word2));
		if(wordIndex == -1) {
			System.out.println("없는 단어입니다.");
			return;
		}
		
		System.out.println(wordBook.get(wordIndex).getMean());
		
		System.out.println("수정할 뜻 번호");
		int no = scan.nextInt();
		System.out.println("수정할 내용 > ");
		String mean = scan.next();
		
		wordBook.get(wordIndex).getMean().set(no-1, mean);
		System.out.println(wordBook.get(wordIndex));
		
	}
	
	// 6. 파일 내보내기
	public void fileExport() throws IOException {
		// 파일로 출력
		// StringBuffer 객체사용 => 추가 기능 append()
		// String 확장버전
		// StringBuffer => String 객체로 변환하여 저장
		
		BufferedWriter bw = new BufferedWriter(new FileWriter("word.txt"));
		
		StringBuffer sb = new StringBuffer();
		sb.append("--단어장--\n");
		for(Word w : wordBook) {
			sb.append(w);
			sb.append("\n");
		}
		bw.write(sb.toString());
		System.out.println("파일 입력 완료");
		bw.close();
		
//		try {
//			BufferedWriter br = new BufferedWriter(new FileWriter("word.txt"));
//			
//			for(int i=0; i<wordBook.size(); i++) {
//				
//				br.write("단어"+wordBook.get(i)+ "\n");
//				
//			}
//				
//			br.close();
//			
//		} catch (FileNotFoundException e) {
//			e.printStackTrace();
//			
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
	}
	
	
}
