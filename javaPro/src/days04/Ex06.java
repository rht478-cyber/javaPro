package days04;




import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * @author oc
 * @date 2026. 11. 26. 오후 2:40:00
 * @subject 내일 문제
 * @content
 */

public class Ex06 {

	public static void main(String[] args) throws NumberFormatException, IOException {
		

		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int n;
		
		System.out.print("> 정수(n) 입력: ");
		n = Integer.parseInt(br.readLine());
		
	//	System.out.println(n);
		
		if (n % 2 == 0) {
			System.out.println("Even Numver");
			
		}
		
		if (n % 2 != 0) {
			System.out.println("Odd Numver");
			
		}
		
		System.out.println("end.");
	}

}
