package days12;

/**
 * @author kenik
 * @date 2026. 12. 8. 오후 2:32:45
 * @subject 가변 길이 매개변수 설명...
 * @content
 */
public class Ex07 {

	public static void main(String[] args) {
		Ex07 obj = new Ex07();

		System.out.println( obj.sum(1, 2) );
		System.out.println( obj.sum(1, 2, 3) );
		
		int [] x = {3,1,4,2,5,6,};
		System.out.println(obj.sum(x));

	} // main
	
	public int sum(int...m) {
		int result = 0;
		for (int i = 0; i < m.length; i++) {
			result += m[i];
		}
		return result;
	}

	/*
	public int sum(int a, int b) {
		return a + b;
	}

	public int sum(int a, int b, int c) {
		return a + b + c;
	}

	public int sum(int [] m) {
		int result = 0;
		for (int i = 0; i < m.length; i++) {
			result += m[i];
		}
		return result;
		
	} */
} // class
