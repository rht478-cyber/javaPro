package days03;

/**
 * @author kenik
 * @date 2026. 11. 25. 오전 10:44:58
 * @subject 
 * @content
 */
public class Ex05 {

	public static void main(String[] args) {
		
//		System.out.printf("%(10f\n", -100);
		
		// %[argument_index$][flags][width][.precision]conversion
		// %conversion
		//   %s
		//   %c
		//   %10d
		//   %o
		//   %x
		//   %10.2f
		
		// [4]
		double money = 14387345.9976;
		System.out.printf("money: %,.2f\n", money);
		
		/* [3]  정수     %d, %o, %x, %X
		int n = 10;
		System.out.printf("n: %d\n", n);
		System.out.printf("n: %#o\n", n);
		System.out.printf("n: %#x\n", n);
		System.out.printf("n: %#X\n", n);
		*/
		
		/* [2]
		int tot = 278;
		System.out.printf("총점: %d\n", tot);
		System.out.printf("총점: [%d]\n", tot);
		System.out.printf("총점: [%10d]\n", tot);
		System.out.printf("총점: [%010d]\n", tot);
		System.out.printf("총점: [%-10d]\n", tot);
		*/
		
		/* [1]
		double avg = 95.3673333;
		System.out.printf("평균: %f\n", avg);
		// 소수점을 2자리까지 출력      + 반올림
		System.out.printf("평균: %.2f\n", avg);
		*/

	} // main 끝

} // Ex05 클래스 끝
