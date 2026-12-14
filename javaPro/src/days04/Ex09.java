package days04;




import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * @author oc
 * @date 2026. 11. 26. 오후 2:40:00
 * @subject [문제3] 1~10 까지의 합 구해서 출력 (While 사용)
 * @content  1+2+3+4+5+6+7+8+9+10 = 55
 */

public class Ex09 {

	public static void main(String[] args) {
		
		int sum = 0;
		int i = 1;
		
		while (i <= 10) {
			
			if (i % 2 == 1) {
				System.out.printf("%d+", i);
				sum += i;
				
			}
			
			
			i++;
			
		
			
		}
		System.out.printf("=%d", sum);
	}// main 메서드 닫는 괄호

}








