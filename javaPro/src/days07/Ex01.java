package days07;

import java.util.Scanner;

/**
 * @author kenik
 * @date 2026. 12. 1. 오전 7:35:29
 * @subject 제어문 활용~
 * @content 점수를 입력받아서
 */
public class Ex01 {

	public static void main(String[] args) {
		int score;
		Scanner scanner = new Scanner(System.in);
		
		do {
			System.out.print("> 점수 입력: ");
			score = scanner.nextInt();                // 89			
		} while (!(score >= 0 && score <=100));
		
		
//		System.out.println( score );
		
		if ( score >= 90  ) {
			System.out.println("수");
		}else if (score >= 80 ) {
			System.out.println("우");
		}else if (score >= 70) {
			System.out.println("미");
		}else if (score >= 60 ) {
			System.out.println("양");
		}else {
			System.out.println("가");
		}
		
		
		
		 
	} // main

} // class











