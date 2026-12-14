package days06;

/**
 * @author oc
 * @date 2026. 11. 30. 오전 9:03:58
 * @subject 제어문
 * @content
 */
public class Ex01 {

	public static void main(String[] args) {


		for (int i = 2; i <= 9; i++) {
			for (int j = 1; j <= 9; j++) {
				System.out.printf("%d*%d=%02d ", i, j, i*j);

			}
			System.out.println();
		}


	} // main

} // class
