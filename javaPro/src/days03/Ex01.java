package days03;

/**
 * @author oc
 * @date 2026. 11. 25. 오전 9:02:02
 * @subject 자료형의 정의 : 바이트 숫자를 저장공간에 넣는 방법 범위
 * 데이터 타입 운영체제가 어느정도 메모리 정도만 데이터값을 가지고 저장할지
 * 바이트 숏츠 인트 롱
 *  1    2   4   8
 * 플롯  더블  
 *  4    8
 *               변수                                         상수
 *  int number = 2100; 계속 변경 가능한 값     final double = 3.14; Pi (변하지 않게 정해놓은 수)
 *
 * @content
 * 
 */

public class Ex01 {
	
		public static void main(String[] args) {
			
            
			
			
		}

	}

// 음수 표현 : 2의 보수법
// 0 양수 1 음수
// [부호비트][0][0][0][1][0][1][0]
//  byte b = -10;
// 1)절대치 [-10] > 10
// 2)2진수          0000 1010
// 3) 보수               +1
// 4)              1111 0110
//

// [복습문제] String name = "조래현";
	//	byte kor = 85, mat = 75, eng = 50;
	//	short tot = (short)(kor + mat + eng);
	//	double avg = (double)tot / 3;
	//	System.out.printf("이름: %s, 국어: %d, 수학: %d, 영어:%d, 총합:%d, 평균:%.2f",name,kor,mat,eng,tot,avg);