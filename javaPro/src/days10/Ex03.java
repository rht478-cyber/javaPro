package days10;

/**
 * @author kenik
 * @date 2026. 12. 4. 오후 3:27:09
 * @subject 
 * @content
 */
public class Ex03 {
	
	// 필드

	
	// 메서드
	public	static void main(String[] args) {
		// 객체명.메서드명()     호출해서 사용해야 된다.
		Ex03 ex = new Ex03();
		int result = ex.sum(10, 20);
		System.out.println( result );
	}

	int sum(int a, int b) {
		//     수식
		return a + b;
	}
}
