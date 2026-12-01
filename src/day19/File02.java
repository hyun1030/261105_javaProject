package day19;

import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class File02 {

	public static void main(String[] args) throws IOException {
		// FileWriter
		
		// 저장할 파일 객체, 저장할 파일 이름
		// 저장위치 : D :\AIWeb_261102_kgh\java_workspace\javaProject\src\day19\test.txt
		// ./src/day19/test.txt  : 상대경로 가능
		FileWriter fw = new FileWriter("test.txt");
		
		StringBuffer sb = new StringBuffer();
		
		sb.append(false);
		String sbString = sb.toString();
		
		for(int i=1; i<=10; i++) {
			String data = i + ". test data!! \n";	// 내가 작성할 데이터
			fw.write(data);
			fw.write("추가되는 데이터!! \n");
		}
		fw.close();
		
		
		FileWriter fw2 = new FileWriter("test.txt", true);
		// 추가모드 : 기존에 있던 파일에 데이터 추가하기 / 생성자 append => true
		
		for(int i=1; i<=10; i++) {
			String data = i + ". test data!! \n";	// 내가 작성할 데이터
			fw2.write(data);
		}
		
		fw2.close();
		
		// PrintWriter
		PrintWriter pw = new PrintWriter("writer.txt");
		for(int i=0; i<=10; i++) {
			String data = i + ". test data!! \n";	// 내가 작성할 데이터
			pw.write(data);
		}
		
		pw.close();
		
		// 추가모드가 없음	(생성자로 FileWriter 가져오기)
		PrintWriter pw2 = new PrintWriter(new FileWriter("writer.txt", true));
		
		for(int i=0; i<=10; i++) {
			String data = i + ". test data!! \n";	// 내가 작성할 데이터
			pw2.write(data);
		}
		
		pw2.close();
		
		// 바이트 기반 스트림
		FileOutputStream output = new FileOutputStream("out.txt");
		for(int i=1; i<=10; i++) {
			String data = i + ". test 바이트 기반 스트림!! \n";
			output.write(data.getBytes());
		}
		output.close();

	}

}
