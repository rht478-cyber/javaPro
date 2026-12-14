package days06;

import java.util.Scanner;

public class Ex02 {

	public static void main(String[] args) {

		int kor;

		Scanner scanner = new Scanner(System.in);

		// 0<= kor && kor <=100
		// !(0<= kor&& kor <= 100)
		
		boolean flag = false;
		
		do {
			if(flag == true) {
				System.out.println("0~100 정수만 입력해주세요");
		}
		flag = true;
			System.out.print("국어점수 입력(0~100) :");
			kor = scanner.nextInt();
		} while (0 > kor || kor > 100);
			
			
		
		
		System.out.printf("국어 점수: %d",kor);

		/*
		 * int n = 3;
		 * while (n>5) { // 참
		 *   //
		 *   //
		 * }
		 * 
		 * do {
		 *   // 실행문
		 * } While (n>5);
		 * 
		 * 
		 * 
		 */


	}



}


