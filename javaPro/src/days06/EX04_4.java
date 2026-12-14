package days06;

import java.util.Arrays;

public class EX04_4 {

	public static void main(String[] args) {
	//	자료형 [] 변수명 = new 자료형[배열크기];
		
		int [] scores = new int[5];
	
		
		for (int i = 0; i < scores.length; i++) {
			scores[i] = ( (int)(Math.random()*11) );
//			System.out.printf("scores[%d]=%d\n", i, scores[i]);
		}
		
		// scores 배열 출력 
		// 배열을 사용하기 쉽도록 기능을 구현한 물건(클래스): Arrays 클래스 
		System.out.println( Arrays.toString(scores));
		
		int max = scores[0];

		for (int i = 1; i < scores.length; i++) {
			max = Math.max(max, scores[i]);
			
		}
		System.out.println("제일 큰 수: "+max);
	}  

}


