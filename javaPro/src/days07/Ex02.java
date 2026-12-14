package days07;

import java.util.Scanner;

/**
 * @author kenik
 * @date 2026. 12. 1. 오전 10:17:13
 * @subject 
 * @content
 */
public class Ex02 {

	public static void main(String[] args) {
		int score;
		Scanner scanner = new Scanner(System.in);
		
		do {
			System.out.print("> 점수 입력: ");
			score = scanner.nextInt();                // 89			
		} while (!(score >= 0 && score <=100));
		
		/*
		// switch문 사용해서 수~가 출력
		switch ( score/10 ) {
		case 10: case 9: {  // 90 91 92 ~99
			 System.out.println("수"); 
			 break;
		}
		case 8: {  // 80 ~ 89 
			 System.out.println("우"); 
			 break;
		}
		case 7: {  // 70 ~ 79 
			System.out.println("미"); 
			break;
		}
		case 6: {  // 70 ~ 79 
			System.out.println("양"); 
			break;
		} 
		default:
		   System.out.println("가");	
		   break;
		}
		*/
		
		switch (score / 10) {
		    case 10, 9 -> System.out.println("수");
		    case 8     -> System.out.println("우");
		    case 7     -> System.out.println("미");
		    case 6     -> System.out.println("양");
		    default    -> System.out.println("가");
		}

	}

}
