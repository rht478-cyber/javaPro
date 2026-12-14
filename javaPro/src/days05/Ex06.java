package days05;

/**
 * @author kenik
 * @date 2026. 11. 27. 오후 4:34:13
 * @subject 
 * @content
 */
public class Ex06 {

	public static void main(String[] args) {
		
		// i=2   j=1,2,3,4~9
		// i=3   j=1,2,3,4~9
		// :
		// i=9   j=1,2,3,4~9
		
		for (int i = 2; i <= 9; i++) {
			System.out.printf("i=%d\n", i);
			for (int j = 1; j <=9; j++) {
				System.out.printf("j=[%d]\n", j);
			}
		}
		

	} // main

} // class









