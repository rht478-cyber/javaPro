package days10;

import java.util.Scanner;

/**
 * @author kenik
 * @date 2026. 12. 4. 오후 2:30:28
 * @subject 
 * @content
 */
public class Ex02 {

	public static void main(String[] args) {
		// 변수, 지역변수, 참조변수, 배열
		int [] m = new int[3];
		m[0] = 100;
		System.out.println( m[0] );
		
		
		// 변수, 지역변수, 참조변수, 객체
		Car myCar = new Car();
		// 객체명.필드명
		myCar.name = "K9";
		System.out.println( myCar.name );
		
		// 객체명.메서드명()
		myCar.dispCarInfo();
		
		
		

	}

}











