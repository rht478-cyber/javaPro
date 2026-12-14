package days07;

import java.util.Arrays;
import com.utill.Graphic2D;



/**
 * @author kenik
 * @date 2026. 12. 1. 오후 4:38:05
 * @subject 로또 번호 출력
 * @content 1) 메서드 선언 -> 호출 수정
 */
public class Ex09 {

	public static void main(String[] args) {
		int [] lotto = new int[6];
		generateLottoNumbers(lotto);
		printLottoNumbers(lotto);
	} // main

	private static void generateLottoNumbers(int[] lotto) {
		boolean isDuplicate= false;
		int index = 0;
		int n;

		while (index <= 5) {
			do {
				isDuplicate = false;
				n = (int)(Math.random()*45)+1; 



			} while (isDuplicate);	

			lotto[index++] = n;

		} // while

	}

	/*
	// 중복이 된다면 true 리턴
	// 중복이 되지 않는다면 false 리턴
	public static boolean isDuplicateLottoNumber(int [] lotto, int n,int index){

	}
	 */

	private static void printLottoNumbers(int[] lotto) {
		Graphic2D.drawLine(23);
		System.out.printf("A 자 동 ");
		for (int i = 0; i < lotto.length; i++) {
			System.out.printf("%02d ", lotto[i]);
		}
		System.out.println();
		Graphic2D.drawLine(23);

	

				}

			
		
	}




