package days05;

import java.io.IOException;

/**
 * @author kenik
 * @date 2026. 11. 27. 오후 2:40:17
 * @subject   ASCII   
 * @content   [문제2]한줄에 10개씩 출력
 *            10라인씩 출력... 
 *            라인번호 ..
 *            0 ~ 9 개행
 *            10~19 개행
 *            20~29 개행
 */
public class Ex05_02 {

	public static void main(String[] args) throws IOException {
		int lineNumber = 1;
		
		for (int i = 0; i <= 255; i++) 
		{
			if( i % 10 == 0) System.out.printf("%d: ", lineNumber);
			System.out.printf("[%c]", i);
			if( i % 10 == 9) {
				System.out.println();
				// 라인번호가 10의 배수라면 멈춤
				if(lineNumber % 10 == 0) {
					System.out.print("> 엔터를 치면 진행합니다.");
					System.in.read();
					System.in.skip(System.in.available());
				}
				lineNumber++;
			}
		} // for
		
	} // main

} // class


/*
 * i 0 1 2 3 4 5 6 7 8 9 개행  System.out.println()
 * i 10               19 개행
 * i 20               29 개행
 * : 
 * */





