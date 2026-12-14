package days07;

/**
 * @author kenik
 * @date 2026. 12. 1. 오전 11:01:37
 * @subject 
 * @content
 */
public class Ex03_02 {

	public static void main(String[] args) {
		// *
		// **
		// ***
		// ****

		/*
		// i=1  j=1
		// i=2  j=1,2
		// i=3  j=1,2,3
		// i=4  j=1,2,3,4
		for (int i = 1; i <= 4 ; i++) { // 행 갯수 
			for (int j = 1; j <= i ; j++) { // 별(열) 갯수
				System.out.print("*");	
			}
			System.out.println();
		}

		 */



		// ****
		// ***
		// **
		// *
		
		// i=1  j=1,2,3,4
		// i=2  j=1,2,3
		// i=3  j=1,2
		// i=4  j=1 
		// j=5-i
		for (int i = 1; i <= 4 ; i++) { // 행 갯수 
			for (int j = 1; j <= 5-i ; j++) { // 별(열) 갯수
				System.out.print("*");	
			}
			System.out.println();
		}

	} // main

} // class









