package days07;

import java.util.Scanner;

/**
 * @author kenik
 * @date 2026. 12. 1. 오후 2:14:41
 * @subject 
 * @content
 */
public class Ex07 {

	public static void main(String[] args) {
		
		int n;
		Scanner scanner = new Scanner(System.in);
		
		do {
			System.out.print("> 정수(n) 입력: ");
			n = scanner.nextInt();                // 89			
		} while (!( n >= 1 ));
		
		
		int sum = 0;
		for (int i = 1; i <= n ; i++) {
			sum += i; // sum = sum + i;
		}
		
		System.out.printf("1~%d=%d\n", n, sum);
		

	} // main

} // class






 