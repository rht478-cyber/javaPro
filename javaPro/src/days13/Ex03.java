package days13;

/**
 * @author kenik
 * @date 2026. 12. 9. 오전 10:30:50
 * @subject   final 키워드 설명 
 * @content   
 */
public class Ex03 {
	
	// 필드 
	// The blank final field PI may not have been initialized
	// public static final double PI;
	public final double PI;	
	
	Ex03(){
		PI = 3.141592653589793;
	}
	

	public static void main(String[] args) {
		
		// 변수와 [상수(const)]
		final double PI = 3.141592653589793;
		
		// 리터럴
		// 100
		// 'A'
		// true
		
		//int maxValue;		
		//Integer.MAX_VALUE
		
		
		test(100);

	} // main


	private static void test(final int i) {
		
		//i = 200;
		
		System.out.println( i );
		
	}

} // class






