package days05;

import java.util.Scanner;

public class test2 {

	public static void main(String[] args) {


		int evenSum = 0; // 짝수만 담을 저금통
		int oddSum = 0;  // 홀수만 담을 저금통

		for (int i = 1; i <= 10; i++) {
			if (i % 2 == 0) {
				evenSum += i; // 짝수면 짝수 저금통에 누적
			} else {
				oddSum += i;  // 홀수면 홀수 저금통에 누적
			}
		}

		// 반복문이 다 끝난 뒤 최종 결과값만 출력!
		System.out.println("짝수의 합: " + evenSum); // 결과: 30
		System.out.println("홀수의 합: " + oddSum);  // 결과: 25
		
		

	}

}
