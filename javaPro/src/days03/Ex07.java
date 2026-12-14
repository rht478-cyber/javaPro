package days03;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * @author oc
 * @date 2026. 11. 25. 오후 12:13:47
 * @subject 키보드로 부터 이름을 입력받아서 출력.
 * @content 표준입력장치
 */


public class Ex07 {

	public static void main(String[] args) 
			throws IOException {
		// TODO Auto-generated method stub
		BufferedReader br = new BufferedReader
				(new InputStreamReader(System.in));
		
		System.out.print("> 이름 입력: ");
		
		String name = br.readLine();
		System.out.println(name);
		
		
		
		}

}
