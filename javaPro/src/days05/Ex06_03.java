package days05;

/**
 * @author kenik
 * @date 2026. 11. 27. 오후 5:16:03
 * @subject 
 * @content
 */
public class Ex06_03 {

	public static void main(String[] args) {
		
		// 가로 구구단
		/*
		for (int i = 2; i <= 9; i++) {
			for (int j = 1; j <= 9; j++) {
				System.out.printf("%d*%d=%02d ", i, j, i*j);
			}
			System.out.println(); // 개행
		}
		*/
		
		// 세로 구구단
		for (int i = 1; i <= 9; i++) {
			for (int j = 2; j <= 9; j++) {
				System.out.printf("%d*%d=%02d ", j, i, i*j);
			}
			System.out.println(); // 개행
		}
		

	} // main

} // class











