package days07;

import java.util.Arrays;

/**
 * @author kenik
 * @date 2026. 12. 1. 오전 11:19:22
 * @subject   확장for문 == foreach문 
 * @content
 */
public class Ex04 {

	public static void main(String[] args) {
		/*
		int [] m = new int[3];
		m[0] = 87;
		m[1] = 69;
		m[2] = 44;
		*/
		
//		int [] m = new int[] {87, 69, 44};
		int [] m = {87, 69, 44};
		
		// ArrayIndexOutOfBoundsException:
		//m[3] = 100;
		
		// 출력1
//		for (int i = 0; i < m.length; i++) {
//			System.out.printf("m[%d]=%d\n", i, m[i]);
//		}
		
		// 출력2: [87, 69, 44]
//		System.out.println(Arrays.toString(m));

		// 출력3: foreach문 == 확장for문 사용
		for (int x : m) {
			System.out.println(x);
		}
	}

}










