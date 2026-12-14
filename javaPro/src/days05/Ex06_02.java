package days05;

/**
 * @author kenik
 * @date 2026. 11. 27. 오후 4:47:22
 * @subject [문제3] 2~9단 구구단 출력
 * @content
 */
public class Ex06_02 {

	public static void main(String[] args) {
		// Alt + Shift + A
		/*
		System.out.printf("%d*%d=%d\n", 2, 1, 2*1);
		System.out.printf("%d*%d=%d\n", 2, 2, 2*2);
		System.out.printf("%d*%d=%d\n", 2, 3, 2*3);
		System.out.printf("%d*%d=%d\n", 2, 4, 2*4);
		System.out.printf("%d*%d=%d\n", 2, 5, 2*5);
		System.out.printf("%d*%d=%d\n", 2, 6, 2*6);
		System.out.printf("%d*%d=%d\n", 2, 7, 2*7);
		System.out.printf("%d*%d=%d\n", 2, 8, 2*8);
		System.out.printf("%d*%d=%d\n", 2, 9, 2*9);
		
		for (int i = 1; i <= 9; i++) {
			System.out.println(i);
		}
		*/
		
		/*
		for (int i = 1; i <= 9; i++) {
			System.out.printf("%d*%d=%d\n", 2, i, 2*i);
		}
		
		for (int i = 1; i <= 9; i++) {
			System.out.printf("%d*%d=%d\n", 3, i, 3*i);
		}
		
		for (int i = 1; i <= 9; i++) {
			System.out.printf("%d*%d=%d\n", 4, i, 4*i);
		}
		
		for (int i = 1; i <= 9; i++) {
			System.out.printf("%d*%d=%d\n", 5, i, 5*i);
		}
		for (int i = 1; i <= 9; i++) {
			System.out.printf("%d*%d=%d\n", 6, i, 6*i);
		}
		for (int i = 1; i <= 9; i++) {
			System.out.printf("%d*%d=%d\n", 7, i, 7*i);
		}
		for (int i = 1; i <= 9; i++) {
			System.out.printf("%d*%d=%d\n", 8, i, 8*i);
		}
		for (int i = 1; i <= 9; i++) {
			System.out.printf("%d*%d=%d\n", 9, i, 9*i);
		}
		*/
		
		// d=2  i=1,2,3,4,5,6,7,8,9
		// d=3  i=1,2,3,4,5,6,7,8,9
		for (int d = 2; d <= 9; d++) {
			for (int i = 1; i <= 9; i++) {
				System.out.printf("%d*%d=%d\n", d, i, d*i);
			}
		}

	} // main

} // class







