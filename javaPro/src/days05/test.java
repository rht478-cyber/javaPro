package days05;

import java.util.Scanner;

public class test {

	public static void main(String[] args) {

		int evenSum = 0; // 짝수 저금통
		int oddSum = 0;  // 홀수 저금통
		int i = 1;       // 1. 시작값을 바깥에 선언

		while (i <= 10) { // 2. 리밋 조건
			if (i % 2 == 0) {
				evenSum += i;
			} else {
				oddSum += i;
			}
			i++; // 3. 반드시 if-else 바깥 맨 아랫줄에서 증가!
		}

		System.out.println("짝수의 합: " + evenSum); // 결과: 30
		System.out.println("홀수의 합: " + oddSum);  // 결과: 25

		
		

	}

}
