package days07;

import java.util.Scanner;

/**
 * @author kenik
 * @date 2026. 12. 1. 오후 2:14:41
 * @subject 
 * @content
 */
public class Ex07_02 {

	public static void main(String[] args) {
		
		int n = getNumberGreaterThanOne();
		int result = sumToN(n);
		
		System.out.printf("1~%d=%d\n", n, result);
		

	} // main

	
	public static int sumToN(int n) {
		int sum = 0;
		for (int i = 1; i <= n ; i++) {
			sum += i; // sum = sum + i;
		}
		return sum;
	}
	
	public static int getNumberGreaterThanOne() {
		int n;
		Scanner scanner = new Scanner(System.in);
		
		do {
			System.out.print("> 정수(n) 입력: ");
			n = scanner.nextInt();                // 89			
		} while (!( n >= 1 ));
		
		return n;
	}
	
} // class






 