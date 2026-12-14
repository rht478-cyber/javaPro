package days09;

/**
 * @author oc
 * @date 2026. 12. 3. 오전 9:36:25
 * @subject  재귀 메서드를 활용한 1~n까지의 합 구하기
 * @content
 */
public class Ex01_02 {
	public static void main(String[] args) {
		// 주석을 풀고, 메서드 이름을 recursiveSum으로 변경해서 호출!
		System.out.println( recursiveSum(5) ); // 출력: 15
	}

	// 1부터 n까지의 합을 계산해 반환하는 재귀 메서드
	public static int recursiveSum(int n) {
		if ( n == 1 ) {
			return 1;
		} else {
			return n + recursiveSum(n - 1);
		}
	}
}
