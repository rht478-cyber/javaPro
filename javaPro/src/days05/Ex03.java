package days05;



/**
 * @author oc
 * @date 2026. 11. 27. 오전 11:19:04
 * @subject break 문 설명: 중단하고 제어문을 빠져나가세요..
 * @content continue 문 설명
 */

public class Ex03 {

	public static void main(String[] args) {

		/*
		int sum = 0;
		for (int i = 1; i <= 10; i++) {
			if (i >= 5) {
				break;
			}
			System.out.printf("%d+", i);
			sum += i;
		}
		*/

		int sum = 0; // 1. 주석 바깥에 sum 변수 새로 선언!

		for (int i = 1; i <= 10; i++) {
			if (i%2==0) continue; 
			
			System.out.printf("%d+", i);
			sum += i;
		} // for문 닫기

		System.out.printf("=%d", sum); // 2. 최종 결과는 for문 바깥에서 한 번만 출력!
	}

}

