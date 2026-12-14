package days06;

public class EX03_03 {

	public static void main(String[] args) {
		// 10명의 국어점수를 저장할 배열 선언
		// 자료형 [] 변수명 = new 자료형 [배열크기];
		// 변수는 반드시 사용하기 전 초기화 해야한다.

		int[] kors = new int[10];

		// 배열은 초기화를 하지 않더라도 그 자료형의 초기값으로 초기화 되어져 있다.
		// String[] names = new String[10];
		// 즉 int 배열이기 때문에 int의 기본값인 0으로 초기화 되어져 있다.

		/*System.out.println( kors[0] );
		System.out.println( kors[1] );
		System.out.println( kors[2] );
		System.out.println( kors[3] );
		System.out.println( kors[4] );
		System.out.println( kors[5] );
		System.out.println( kors[6] );
		System.out.println( kors[7] );
		System.out.println( kors[8] );
		System.out.println( kors[9] );
		*/
		
		for (int i = 0; i < kors.length; i++) {
			System.out.printf("kors[%d]=%d\n", i, kors[i]);
		}







	}  

}


