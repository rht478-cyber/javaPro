package days03;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ex08 {

	public static void main(String[] args) throws IOException {
		String name;
		int kor, eng, mat, tot;
		double avg;
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		System.out.print("1. 이름 입력: ");
		name = br.readLine();
		
		System.out.print("2. 국어 점수 입력: ");
		kor = Integer.parseInt(br.readLine()); 
		
		System.out.print("3. 영어 점수 입력: ");
		eng = Integer.parseInt(br.readLine());
		
		System.out.print("4. 수학 점수 입력: ");
		mat = Integer.parseInt(br.readLine()); 
		
		tot = kor + eng + mat;
		
		avg = (double)tot / 3;
		
		System.out.printf("이름: %s, 국어: %d, 영어: %d, 수학: %d 총점: %d 평균: %.2f", 
				name, kor, eng, mat, tot, avg);

	}
	
}

