package days04;




import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * @author oc
 * @date 2026. 11. 26. 오후 2:40:00
 * @subject [문제2] 정수를 입력받아서 홀수/짝수 출력하는 코딩
 * @content 
 */

public class Ex07 {

	public static void main(String[] args) throws NumberFormatException, IOException {
		

		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int n;
		System.out.print("> 정수(n) 입력: ");
		n = Integer.parseInt(br.readLine());
		
		switch (n%2) {
		case 0:
			System.out.println("Even Number");
			break;
		case 1:
			System.out.println("Odd Number");
			break;	
		case -1:
			System.out.println("Odd Number");
			break;
		
		}
		
	}

}
