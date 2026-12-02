package Game;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class GameController {

	Scanner scan = new Scanner(System.in);
	
	// 랜덤 글자 뽑기를 위해 필요
	Random random = new Random();
	
	// 단어 목록
	String [] words = {"Apple","Banana","Dolphin","Java","Eclipse","Keyboard"};
	
	String [] hints = 
		{"빨갛고 달콤한 과일",
		 "원숭이가 좋아하는 노란 과일",
		 "바다에 사는 매우 영리한 포유동물",
		 "객체지향 프로그래밍 언어",
		 "자바 코딩할 때 쓰는 개발 도구",
		 "타자 칠 때 쓰는 입력 장치"};
	
	// 틀린 횟수에 따라 보여줄 고양이 얼굴
    // cat[0] ~ cat[6]까지 총 7개의 그림이 있음
	String[] cat = 
	{"/\\\\_/\\\\\n(●'◡'●) 기분 최고!",
	 "/\\\\_/\\\\\n(*＾-＾*) 괜찮아~",
	 "/\\\\_/\\\\\n( ⊙ｏ⊙ ) 어...?",		
	 "/\\\\_/\\\\\n( ⊙_◎ ) 위험해...",		
	 "/\\\\_/\\\\\n( ಠ﹏ಠ ) 으악!",		
	 "/\\\\_/\\\\\n( #`O′ ) 살려줘!",		
	 "/\\\\_/\\\\\n( x.x ) 게임오버"	
	};
	
	// 게임시작
	public void start() {
		System.out.println("╔═══════════════╗");
		System.out.println("║ H A N G M A N ║");
		System.out.println("╚═══════════════╝");

		// 단어 개수 중에서 랜덤으로 선택
		int num = random.nextInt(words.length);

		String answer = words[num].toLowerCase();
		String hint = hints[num];

		// 처음에는 모든 글자를 _로 표시
		// 글자 수만큼 "_"를 리스트에 담기
		int words_1 = answer.length();
		String answer_1[] = answer.split("");
		String bar = "_ ";
		List<String> chk_under = new ArrayList<>();
		for (int i = 0; i < answer_1.length; i++) {
			chk_under.add(bar);
		}

		int life = 7;
		int count = answer_1.length; // 아직 못 맞힌 칸 수
		boolean win = false; // 승리 여부
		List<String> used = new ArrayList<>(); // 이미 입력한 글자

		while (life > 0 && !win) {

			System.out.println(cat[7 - life]);
			System.out.print("목숨 : ");
			for (int i = 0; i < life - 1; i++) {
				System.out.print("❤︎ ");

			}
			for (int i = 0; i < (7 - life); i++) {
				System.out.print("♡ ");
			}
			System.out.println();
			System.out.println("힌트 : " + hint);

			for (String s : chk_under) {
				System.out.print(s + " ");
			}
			
			if (!chk_under.contains(bar)) {
				System.out.println();
				System.out.println("정답!!");
				win = true;
				return;
			}

			if (7 - life == 6) {
				break;
			}

			System.out.println();
			System.out.println("입력한 글자 : " + used);

			System.out.println("알파벳 입력 : ");
			String input = scan.next().toLowerCase();
			//used.add(input);

			if (input.length() != 1) {
				System.out.println("한 글자만 입력해주세요.");
				continue;
			}
			
			if (used.contains(input)) {
			    System.out.println("중복 입력 불가! 다른 값을 입력하세요.");
			    continue;
			}
			used.add(input);
			
			int c = 0;
			for (int i = 0; i < answer_1.length; i++) {
				if (answer_1[i].equals(input)) {
					chk_under.set(i, input);
					count--;
					c++;
				}
			}
			if (c == 0) {
				life--;
			}

			

		}

		System.out.println();
		System.out.println("게임오버");
		System.out.println("다시 시작하세요.!! ");

		scan.close();
	}

	
}
